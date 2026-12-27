package noobanidus.mods.carrierbees.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.ai.util.AirAndWaterRandomPos;
import net.minecraft.world.entity.ai.util.HoverRandomPos;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.ai.CachedPathHolder;
import noobanidus.mods.carrierbees.entities.ai.SmartBee;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.UUID;

@SuppressWarnings({"NullableProblems", "deprecation", "SameParameterValue", "resource"})
public abstract class AdvancedBee extends Animal implements FlyingAnimal, IAdvancedBee {
  public static final int TICKS_PER_FLAP = Mth.ceil(1.4959966F);
  private static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(AdvancedBee.class, EntityDataSerializers.BYTE);
  private static final EntityDataAccessor<Integer> DATA_ANGER = SynchedEntityData.defineId(AdvancedBee.class, EntityDataSerializers.INT);
  private float rollAmount;
  private float rollAmountO;
  private int underWaterTicks;
  private int timeSinceSting;
  private UUID targetPlayer;
  protected boolean shouldSting = true;

  public AdvancedBee(EntityType<? extends AdvancedBee> entityType, Level level) {
    super(entityType, level);
    this.moveControl = new FlyingMoveControl(this, 20, true);
    this.lookControl = new LookControl(this);
    this.setPathfindingMalus(PathType.DANGER_FIRE, -1.0F);
    this.setPathfindingMalus(PathType.WATER, -1.0F);
    this.setPathfindingMalus(PathType.WATER_BORDER, 16.0F);
    this.setPathfindingMalus(PathType.COCOA, -1.0F);
    this.setPathfindingMalus(PathType.FENCE, -1.0F);
  }

  public static AttributeSupplier.Builder createAttributes() {
    return Mob.createMobAttributes()
        .add(Attributes.MAX_HEALTH, 16.0)
        .add(Attributes.FLYING_SPEED, 0.6F)
        .add(Attributes.MOVEMENT_SPEED, 0.3F)
        .add(Attributes.ATTACK_DAMAGE, 4.0)
        .add(Attributes.FOLLOW_RANGE, 128.0);
  }

  @Override
  protected void defineSynchedData(SynchedEntityData.Builder builder) {
    super.defineSynchedData(builder);
    builder.define(DATA_FLAGS_ID, (byte) 0);
    builder.define(DATA_ANGER, 0);
  }

  @Override
  public float getWalkTargetValue(BlockPos pos, LevelReader level) {
    return level.getBlockState(pos).isAir() ? 10.0F : 0.0F;
  }

  @Override
  public void makeStuckInBlock(BlockState state, Vec3 motionMultiplier) {
    if (!state.is(Blocks.COBWEB)) {
      super.makeStuckInBlock(state, motionMultiplier);
    }
  }

  @Override
  protected void registerGoals() {
    if (shouldSting) {
      this.goalSelector.addGoal(0, new StingGoal(this, 1.4D, true));
    }
    this.goalSelector.addGoal(8, new AdvancedBee.BeeWanderGoal());
    this.goalSelector.addGoal(9, new FloatGoal(this));
    this.targetSelector.addGoal(1, new AngerGoal(this).setAlertOthers());
    this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, (pos) -> Math.abs(pos.getY() - this.getY()) <= 4.0D));
  }

  // TODO: Doe sthis need to become "last hurt by player"?
  @Override
  public void setLastHurtByMob(@org.jetbrains.annotations.Nullable LivingEntity target) {
    super.setLastHurtByMob(target);
    if (target != null) {
      this.targetPlayer = target.getUUID();
    }
  }

  @Override
  public boolean doHurtTarget(Entity entity) {
    this.setHasStung(true);
    DamageSource damagesource = this.damageSources().sting(this);
    boolean flag = entity.hurt(damagesource, (float) ((int) this.getAttributeValue(Attributes.ATTACK_DAMAGE)));
    if (flag) {
      if (this.level() instanceof ServerLevel serverlevel) {
        EnchantmentHelper.doPostAttackEffects(serverlevel, entity, damagesource);
      }

      if (entity instanceof LivingEntity livingentity) {
        livingentity.setStingerCount(livingentity.getStingerCount() + 1);
        int i = 0;
        if (this.level().getDifficulty() == Difficulty.NORMAL) {
          i = 10;
        } else if (this.level().getDifficulty() == Difficulty.HARD) {
          i = 18;
        }

        if (i > 0) {
          livingentity.addEffect(new MobEffectInstance(MobEffects.POISON, i * 20, 0), this);
        }
      }

      this.playSound(SoundEvents.BEE_STING, 1.0F, 1.0F);
    }

    return flag;
  }

  @Override
  public void tick() {
    super.tick();
    this.updateRollAmount();
  }

  public float getRollAmount(float partialTick) {
    return Mth.lerp(partialTick, this.rollAmountO, this.rollAmount);
  }

  private void updateRollAmount() {
    this.rollAmountO = this.rollAmount;
    if (this.isRolling()) {
      this.rollAmount = Math.min(1.0F, this.rollAmount + 0.2F);
    } else {
      this.rollAmount = Math.max(0.0F, this.rollAmount - 0.24F);
    }
  }

  @Override
  protected void customServerAiStep() {
    if (this.isInWaterOrBubble()) {
      this.underWaterTicks++;
    } else {
      this.underWaterTicks = 0;
    }

    if (this.underWaterTicks > 20) {
      this.hurt(this.damageSources().drown(), 1.0F);
    }

    if (this.hasStung()) {
      this.timeSinceSting++;
      if (ConfigManager.getStingKills() && this.timeSinceSting % 5 == 0 && this.random.nextInt(Mth.clamp(1200 - this.timeSinceSting, 1, 1200)) == 0) {
        this.hurt(this.damageSources().generic(), this.getHealth());
      }
    }

    if (this.isAngry()) {
      this.setAnger(this.getAnger() - 1);
      LivingEntity target = this.getTarget();
      if (ConfigManager.getAlwaysAngry() && target != null) {
        this.setBeeAttacker(target);
      }
    }
  }

  @Override
  public void aiStep() {
    super.aiStep();
    if (!this.level().isClientSide) {
      boolean flag = this.isAngry() && !this.hasStung() && this.getTarget() != null && this.getTarget()
          .distanceToSqr(this) < 4.0;
      this.setRolling(flag);
    }
    if (this.getY() < 1) {
      this.hurt(this.damageSources().fellOutOfWorld(), Float.MAX_VALUE);
    }
  }

  private boolean isRolling() {
    return this.getFlag(2);
  }

  private void setRolling(boolean isRolling) {
    this.setFlag(2, isRolling);
  }

  public boolean hasStung() {
    return this.getFlag(4);
  }

  private void setHasStung(boolean hasStung) {
    this.setFlag(4, hasStung);
  }

  private void setFlag(int flagId, boolean value) {
    if (value) {
      this.entityData.set(DATA_FLAGS_ID, (byte) (this.entityData.get(DATA_FLAGS_ID) | flagId));
    } else {
      this.entityData.set(DATA_FLAGS_ID, (byte) (this.entityData.get(DATA_FLAGS_ID) & ~flagId));
    }
  }

  private boolean getFlag(int flagId) {
    return (this.entityData.get(DATA_FLAGS_ID) & flagId) != 0;
  }

  @Override
  protected PathNavigation createNavigation(Level p_level) {
    FlyingPathNavigation flyingpathnavigation = new FlyingPathNavigation(this, p_level) {
      @Override
      public boolean isStableDestination(BlockPos p_27947_) {
        return !this.level.getBlockState(p_27947_.below()).isAir();
      }

      @Override
      public void tick() {
        super.tick();
      }
    };
    flyingpathnavigation.setCanOpenDoors(false);
    flyingpathnavigation.setCanFloat(false);
    flyingpathnavigation.setCanPassDoors(true);
    return flyingpathnavigation;
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return false;
  }

  @Override
  protected void playStepSound(BlockPos pos, BlockState block) {
  }

  @Override
  protected SoundEvent getAmbientSound() {
    return null;
  }

  @Override
  protected SoundEvent getHurtSound(DamageSource damageSource) {
    return SoundEvents.BEE_HURT;
  }

  @Override
  protected SoundEvent getDeathSound() {
    return SoundEvents.BEE_DEATH;
  }

  @Override
  protected float getSoundVolume() {
    return 0.4F;
  }

  @Nullable
  public Bee getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
    return null;
  }

  @Override
  protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {
  }

  @Override
  public boolean isFlapping() {
    return this.isFlying() && this.tickCount % TICKS_PER_FLAP == 0;
  }

  @Override
  public boolean isFlying() {
    return !this.onGround();
  }

  @Override
  public boolean hurt(DamageSource source, float amount) {
    if (this.isInvulnerableTo(source)) {
      return false;
    } else {
      Entity attacker = source.getEntity();
      if (attacker instanceof IAdvancedBee || attacker instanceof Bee) {
        return false;
      }
      if (!this.level().isClientSide() && !this.isNoAi() && attacker instanceof Player player && !player.isCreative() && this.hasLineOfSight(player)) {
        this.setBeeAttacker(player);
        this.setLastHurtByPlayer(player);
      }
      return super.hurt(source, amount);
    }
  }

  @Override
  @Deprecated // FORGE: use jumpInFluid instead
  protected void jumpInLiquid(TagKey<Fluid> fluidTag) {
    this.jumpInLiquidInternal();
  }

  private void jumpInLiquidInternal() {
    this.setDeltaMovement(this.getDeltaMovement().add(0.0, 0.01, 0.0));
  }

  @Override
  public void jumpInFluid(net.neoforged.neoforge.fluids.FluidType type) {
    this.jumpInLiquidInternal();
  }

  @Override
  public Vec3 getLeashOffset() {
    return new Vec3(0.0, 0.5F * this.getEyeHeight(), this.getBbWidth() * 0.2F);
  }

  public boolean noSnipe() {
    if (!ConfigManager.getSniperMode()) {
      return this.getTarget() != null && this.distanceToSqr(this.getTarget()) < 400 && this.hasLineOfSight(this.getTarget());
    }
    return false;
  }

  boolean closerThan(BlockPos pos, int distance) {
    return pos.closerThan(this.blockPosition(), distance);
  }


  @Override
  public void readAdditionalSaveData(CompoundTag compound) {
    super.readAdditionalSaveData(compound);
    this.setHasStung(compound.getBoolean("HasStung"));
    this.setAnger(compound.getInt("Anger"));
    if (compound.hasUUID("targetPlayer")) {
      this.targetPlayer = compound.getUUID("targetPlayer");
      Player player = this.level().getPlayerByUUID(this.targetPlayer);
      if (player != null) {
        setLastHurtByMob(player);
        setLastHurtByPlayer(player);
      }
    }
  }

  @Override
  public void addAdditionalSaveData(CompoundTag compound) {
    super.addAdditionalSaveData(compound);
    compound.putBoolean("HasStung", this.hasStung());
    compound.putInt("Anger", this.getAnger());
    if (this.targetPlayer != null) {
      compound.putUUID("targetPlayer", this.targetPlayer);
    }
  }

  @Override
  public boolean isAngry() {
    return ConfigManager.getAlwaysAngry() || this.getAnger() > 0;
  }

  private int getAnger() {
    if (ConfigManager.getAlwaysAngry()) {
      return 9999;
    }
    return this.entityData.get(DATA_ANGER);
  }

  private void setAnger(int anger) {
    if (!ConfigManager.getAlwaysAngry()) {
      this.entityData.set(DATA_ANGER, anger);
    }
  }

  private void setBeeAttacker(LivingEntity attacker) {
    this.setAnger(400 + this.random.nextInt(400));
    this.setLastHurtByMob(attacker);
  }

  static class StingGoal extends MeleeAttackGoal {
    private final AdvancedBee bee;

    StingGoal(AdvancedBee bee, double speed, boolean longMemory) {
      super(bee, speed, longMemory);
      this.bee = bee;
    }

    @Override
    public boolean canUse() {
      return super.canUse() && this.bee.isAngry() && !this.bee.hasStung();
    }

    @Override
    public boolean canContinueToUse() {
      return super.canContinueToUse() && this.bee.isAngry() && !this.bee.hasStung();
    }
  }

  static class AngerGoal extends HurtByTargetGoal {
    AngerGoal(AdvancedBee mob) {
      super(mob);
    }

    @Override
    protected boolean canAttack(@org.jetbrains.annotations.Nullable LivingEntity potentialTarget, TargetingConditions targetPredicate) {
      if (!super.canAttack(potentialTarget, targetPredicate)) {
        return false;
      }

      if (potentialTarget instanceof IAdvancedBee || potentialTarget instanceof Bee) {
        return false;
      }

      return potentialTarget != null && this.mob.hasLineOfSight(potentialTarget);
    }

    @Override
    protected void alertOther(Mob mob, LivingEntity target) {
      if (mob instanceof AdvancedBee advancedBee) {
        advancedBee.setBeeAttacker(target);
      }
    }

    @Override
    public boolean canContinueToUse() {
      if (this.mob.getTarget() != null) {
        return super.canContinueToUse();
      } else {
        this.targetMob = null;
        return false;
      }
    }
  }

  public class BeeWanderGoal extends Goal {
    private CachedPathHolder cachedPathHolder;

    BeeWanderGoal() {
      this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
      return AdvancedBee.this.navigation.isDone() && AdvancedBee.this.random.nextInt(10) == 0;
    }

    @Override
    public boolean canContinueToUse() {
      return AdvancedBee.this.navigation.isInProgress();
    }

    @Override
    public void start() {
      if (ConfigManager.getImprovedAI()) {
        cachedPathHolder = SmartBee.smartBee(AdvancedBee.this, cachedPathHolder);
      } else {
        Vec3 vec3 = this.findPos();
        if (vec3 != null) {
          AdvancedBee.this.navigation.moveTo(AdvancedBee.this.navigation.createPath(BlockPos.containing(vec3), 1), 1.0);
        }
      }
    }

    @Nullable
    private Vec3 findPos() {
      Vec3 vec3 = AdvancedBee.this.getViewVector(0.0F);

      Vec3 vec32 = HoverRandomPos.getPos(AdvancedBee.this, 8, 7, vec3.x, vec3.z, (float) (Math.PI / 2), 3, 1);
      return vec32 != null ? vec32 : AirAndWaterRandomPos.getPos(AdvancedBee.this, 8, 4, -2, vec3.x, vec3.z, (float) (Math.PI / 2));
    }
  }
}
