package noobanidus.mods.carrierbees.entities;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.world.entity.ai.util.RandomPos;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.tags.Tag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.util.Constants;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.ai.CachedPathHolder;
import noobanidus.mods.carrierbees.entities.ai.SmartBee;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.UUID;

import net.minecraft.world.entity.ai.goal.Goal.Flag;

import net.minecraft.world.entity.AgableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;

@SuppressWarnings("NullableProblems")
public abstract class AppleBeeEntity extends Animal implements FlyingAnimal, IAppleBee {
  private static final EntityDataAccessor<Integer> anger = SynchedEntityData.defineId(AppleBeeEntity.class, EntityDataSerializers.INT);
  private static final EntityDataAccessor<Byte> multipleByteTracker = SynchedEntityData.defineId(AppleBeeEntity.class, EntityDataSerializers.BYTE);
  private UUID targetPlayer;
  private float currentPitch;
  private float lastPitch;
  private int timeSinceSting;
  private int underWaterTicks;
  private float attackDamage = -1;
  protected boolean shouldSting = true;

  public AppleBeeEntity(EntityType<? extends Animal> type, Level world) {
    super(type, world);
    this.lookControl = new BeeLookController(this);
    this.moveControl = new FlyingMoveControl(this, 20, true);
    this.setPathfindingMalus(BlockPathTypes.WATER, -1.0F);
    this.setPathfindingMalus(BlockPathTypes.COCOA, -1.0F);
    this.setPathfindingMalus(BlockPathTypes.FENCE, -1.0F);
  }

  @Override
  protected void registerGoals() {
    if (shouldSting) {
      this.goalSelector.addGoal(0, new AppleBeeEntity.StingGoal(this, 1.4D, true));
    }
    this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.25D));
    this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
    this.goalSelector.addGoal(8, new AppleBeeEntity.WanderGoal());
    this.goalSelector.addGoal(9, new FloatGoal(this));
    this.targetSelector.addGoal(1, (new AppleBeeEntity.AngerGoal(this)).setAlertOthers(BombleBeeEntity.class, CarrierBeeEntity.class, FumbleBeeEntity.class));
    this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, (pos) -> Math.abs(pos.getY() - this.getY()) <= 4.0D));
  }

  @Override
  protected void defineSynchedData() {
    super.defineSynchedData();
    this.entityData.define(multipleByteTracker, (byte) 0);
    this.entityData.define(anger, 0);
  }

  @Override
  @SuppressWarnings("deprecation")
  public float getWalkTargetValue(BlockPos pos, LevelReader world) {
    return world.getBlockState(pos).isAir() ? 10.0F : 0.0F;
  }

  @Override
  public void makeStuckInBlock(BlockState state, Vec3 motionMultiplierIn) {
    if (!state.is(Blocks.COBWEB)) {
      super.makeStuckInBlock(state, motionMultiplierIn);
    }
  }

  @Override
  public void tick() {
    super.tick();
    this.updateBodyPitch();
  }

  @OnlyIn(Dist.CLIENT)
  public float getBodyPitch(float partialTicks) {
    return Mth.lerp(partialTicks, this.lastPitch, this.currentPitch);
  }

  private void updateBodyPitch() {
    this.lastPitch = this.currentPitch;
    if (this.isNearTarget()) {
      this.currentPitch = Math.min(1.0F, this.currentPitch + 0.2F);
    } else {
      this.currentPitch = Math.max(0.0F, this.currentPitch - 0.24F);
    }

  }

  @Override
  public void setLastHurtByMob(@Nullable LivingEntity target) {
    super.setLastHurtByMob(target);
    if (target != null) {
      this.targetPlayer = target.getUUID();
    }
  }

  @Override
  protected void customServerAiStep() {
    boolean flag = this.hasStung();
    if (this.isInWaterOrBubble()) {
      ++this.underWaterTicks;
    } else {
      this.underWaterTicks = 0;
    }

    if (this.underWaterTicks > 20) {
      this.hurt(DamageSource.DROWN, 1.0F);
    }

    if (flag) {
      ++this.timeSinceSting;
      if (ConfigManager.getStingKills() && this.timeSinceSting % 5 == 0 && this.random.nextInt(Mth.clamp(1200 - this.timeSinceSting, 1, 1200)) == 0) {
        this.hurt(DamageSource.GENERIC, this.getHealth());
      }
    }

    if (this.isAngry()) {
      int i = this.getAnger();
      this.setAnger(i - 1);
      LivingEntity livingentity = this.getTarget();
      if (ConfigManager.getAlwaysAngry() || (i == 0 && livingentity != null)) {
        this.setBeeAttacker(livingentity);
      }
    }
  }

  @Override
  public void aiStep() {
    super.aiStep();
    if (!this.level.isClientSide) {
      boolean nearby = this.isAngry() && !this.hasStung() && this.getTarget() != null && this.getTarget().distanceToSqr(this) < 4.0D;
      this.setNearTarget(nearby);
    }
    if (this.getY() < 1) {
      this.hurt(DamageSource.OUT_OF_WORLD, Float.MAX_VALUE);
    }
  }

  public boolean hasStung() {
    return this.getBeeFlag(4);
  }

  private void setHasStung(boolean p_226449_1_) {
    this.setBeeFlag(4, p_226449_1_);
  }

  private boolean isNearTarget() {
    return this.getBeeFlag(2);
  }

  private void setNearTarget(boolean nearby) {
    this.setBeeFlag(2, nearby);
  }

  private void setBeeFlag(int value, boolean flag) {
    if (flag) {
      this.entityData.set(multipleByteTracker, (byte) (this.entityData.get(multipleByteTracker) | value));
    } else {
      this.entityData.set(multipleByteTracker, (byte) (this.entityData.get(multipleByteTracker) & ~value));
    }
  }

  private boolean getBeeFlag(int value) {
    return (this.entityData.get(multipleByteTracker) & value) != 0;
  }

  // TODO
  public static AttributeSupplier.Builder createAttributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 16.0D).add(Attributes.FLYING_SPEED, 0.6).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.ATTACK_DAMAGE, 4.0D).add(Attributes.FOLLOW_RANGE, 128.0D);
  }

  @Override
  protected PathNavigation createNavigation(Level world) {
    FlyingPathNavigation navigator = new FlyingPathNavigation(this, world) {
      @Override
      @SuppressWarnings("deprecation")
      public boolean isStableDestination(BlockPos pos) {
        return !this.level.getBlockState(pos.below()).isAir();
      }
    };
    navigator.setCanOpenDoors(false);
    navigator.setCanFloat(false);
    navigator.setCanPassDoors(true);
    return navigator;
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return false;
  }

  @Override
  protected void playStepSound(BlockPos pPos, BlockState pBlock) {
  }

  @Override
  protected SoundEvent getAmbientSound() {
    return null;
  }

  @Override
  protected SoundEvent getHurtSound(DamageSource pDamageSource) {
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

  @Override
  protected float getStandingEyeHeight(Pose pose, EntityDimensions size) {
    return this.isBaby() ? size.height * 0.5F : size.height * 0.5F;
  }

  @Override
  public boolean causeFallDamage(float p_225503_1_, float p_225503_2_) {
    return false;
  }

  @Override
  protected void checkFallDamage(double distance, boolean flag, BlockState pos1, BlockPos pos2) {
  }

  @Override
  protected boolean makeFlySound() {
    return true;
  }

  @Override
  public void readAdditionalSaveData(CompoundTag tag) {
    super.readAdditionalSaveData(tag);
    this.setHasStung(tag.getBoolean("HasStung"));
    String hurtBy = tag.getString("HurtBy");
    if (!hurtBy.isEmpty()) {
      this.targetPlayer = UUID.fromString(hurtBy);
      Player player = this.level.getPlayerByUUID(this.targetPlayer);
      this.setLastHurtByMob(player);
      if (player != null) {
        this.lastHurtByPlayer = player;
        this.lastHurtByPlayerTime = this.getLastHurtByMobTimestamp();
      }
    }
    if (tag.contains("attackDamage", Constants.NBT.TAG_INT)) {
      attackDamage = (float) tag.getInt("attackDamage");
    } else if (tag.contains("attackDamage", Constants.NBT.TAG_FLOAT)) {
      attackDamage = tag.getFloat("attackDamage");
    }
    this.setAnger(tag.getInt("Anger"));
  }

  @Override
  public void addAdditionalSaveData(CompoundTag tag) {
    super.addAdditionalSaveData(tag);
    tag.putBoolean("HasStung", this.hasStung());
    if (this.targetPlayer != null) {
      tag.putString("HurtBy", this.targetPlayer.toString());
    } else {
      tag.putString("HurtBy", "");
    }
    tag.putFloat("attackDamage", attackDamage);
    tag.putInt("Anger", this.getAnger());
  }

  private boolean setBeeAttacker(Entity attacker) {
    this.setAnger(400 + this.random.nextInt(400));
    if (attacker instanceof LivingEntity) {
      this.setLastHurtByMob((LivingEntity) attacker);
    }

    return true;
  }

  @Override
  public boolean hurt(DamageSource source, float amount) {
    if (this.isInvulnerableTo(source)) {
      return false;
    } else {
      Entity attacker = source.getEntity();
      if (attacker instanceof IAppleBee || attacker instanceof Bee) {
        return false;
      }
      if (!this.level.isClientSide && attacker instanceof Player && !((Player) attacker).isCreative() && this.canSee(attacker) && !this.isNoAi()) {
        this.setBeeAttacker(attacker);
      }

      return super.hurt(source, amount);
    }
  }

  @Override
  public boolean doHurtTarget(Entity pEntity) {
    this.setHasStung(true);
    this.playSound(SoundEvents.BEE_STING, 1.0F, 1.0F);
    return super.doHurtTarget(pEntity);
  }

  @Override
  public MobType getMobType() {
    return MobType.ARTHROPOD;
  }

  // TODO
  @Override
  protected void jumpInLiquid(Tag<Fluid> fluid) {
    this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.01D, 0.0D));
  }

  @Override
  public boolean safeIsAngry() {
    return isAngry();
  }

  public boolean isAngry() {
    return ConfigManager.getAlwaysAngry() || this.getAnger() > 0;
  }

  private int getAnger() {
    if (ConfigManager.getAlwaysAngry()) {
      return 9999;
    }
    return this.entityData.get(anger);
  }

  private void setAnger(int angerTime) {
    if (!ConfigManager.getAlwaysAngry()) {
      this.entityData.set(anger, angerTime);
    }
  }

  @Nullable
  @Override
  public AgableMob getBreedOffspring(ServerLevel serverWorld, AgableMob ageableEntity) {
    return null;
  }

  class StingGoal extends MeleeAttackGoal {
    StingGoal(PathfinderMob entity, double speed, boolean longMemory) {
      super(entity, speed, longMemory);
    }

    @Override
    public boolean canUse() {
      return super.canUse() && AppleBeeEntity.this.isAngry() && !AppleBeeEntity.this.hasStung();
    }

    @Override
    public boolean canContinueToUse() {
      return super.canContinueToUse() && AppleBeeEntity.this.isAngry() && !AppleBeeEntity.this.hasStung();
    }

    @Override
    public void tick() {
      LivingEntity livingentity = this.mob.getTarget();
      if (livingentity != null) {
        super.tick();
      }
    }
  }

  public boolean noSnipe() {
    if (!ConfigManager.getSniperMode()) {
      return this.getTarget() != null && this.distanceToSqr(this.getTarget()) < 400 && this.canSee(this.getTarget());
    }
    return false;
  }

  class BeeLookController extends LookControl {
    BeeLookController(Mob entity) {
      super(entity);
    }

    @Override
    protected boolean resetXRotOnTick() {
      return true;
    }

    @Override
    public void setLookAt(Entity pEntity, float pDeltaYaw, float pDeltaPitch) {
      if (pEntity != null) {
        super.setLookAt(pEntity, pDeltaYaw, pDeltaPitch);
      }
    }
  }

  class WanderGoal extends Goal {
    private CachedPathHolder cachedPathHolder;

    WanderGoal() {
      this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
/*      if (noSnipe()) {
        return false;
      }*/

      return AppleBeeEntity.this.navigation.isDone() && AppleBeeEntity.this.random.nextInt(10) == 0;
    }

    @Override
    public boolean canContinueToUse() {
/*      if (noSnipe()) {
        return false;
      }*/

      return AppleBeeEntity.this.navigation.isInProgress();
    }

    @Override
    public void start() {
      if (ConfigManager.getImprovedAI()) {
        cachedPathHolder = SmartBee.smartBee(AppleBeeEntity.this, cachedPathHolder);
      } else {
        Vec3 pos = this.getRandomLocation();
        if (pos != null) {
          AppleBeeEntity.this.navigation.moveTo(AppleBeeEntity.this.navigation.createPath(new BlockPos(pos), 1), 1.0D);
        }
      }
    }

    @Nullable
    private Vec3 getRandomLocation() {
      Vec3 lookVec = AppleBeeEntity.this.getViewVector(0.0F);

      Vec3 target = RandomPos.getAboveLandPos(AppleBeeEntity.this, 8, 7, lookVec, (float) (Math.PI / 2), 2, 1);
      return target != null ? target : RandomPos.getAirPos(AppleBeeEntity.this, 8, 4, -2, lookVec, Math.PI / 2);
    }
  }

  class AngerGoal extends HurtByTargetGoal {
    AngerGoal(AppleBeeEntity bee) {
      super(bee);
    }

    @Override
    protected boolean canAttack(@Nullable LivingEntity potentialTarget, TargetingConditions targetPredicate) {
      if (!super.canAttack(potentialTarget, targetPredicate)) {
        return false;
      }

      return potentialTarget != null && this.mob.canSee(potentialTarget) && !(potentialTarget instanceof IAppleBee) && !(potentialTarget instanceof Bee) && this.mob instanceof IAppleBee;
    }

    @Override
    protected void alertOther(Mob bee, LivingEntity target) {
      if (bee instanceof AppleBeeEntity) {
        ((AppleBeeEntity) bee).setBeeAttacker(target);
      }
    }
  }

  @Override
  public boolean isBeehemoth() {
    return false;
  }
}
