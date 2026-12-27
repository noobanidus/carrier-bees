package noobanidus.mods.carrierbees.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.AirAndWaterRandomPos;
import net.minecraft.world.entity.ai.util.HoverRandomPos;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.ai.CachedPathHolder;
import noobanidus.mods.carrierbees.entities.ai.SmartBee;
import noobanidus.mods.carrierbees.entities.projectiles.BucketEntity;

import javax.annotation.Nullable;
import java.util.EnumSet;

@SuppressWarnings({"NullableProblems", "deprecation"})
public class DrabbleBeeEntity extends Animal implements FlyingAnimal, IAdvancedBee {
  public static final AABB FIRE_SEARCH = new AABB(-10, -10, -10, 11, 11, 11);
  private static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(DrabbleBeeEntity.class, EntityDataSerializers.BYTE);
  private float rollAmount;
  private float rollAmountO;
  private BlockPos fireTarget = null;
  private int ttl = -1;

  public DrabbleBeeEntity(EntityType<? extends DrabbleBeeEntity> type, Level level) {
    super(type, level);
    this.moveControl = new FlyingMoveControl(this, 20, true);
    this.lookControl = new LookControl(this);
    this.setPathfindingMalus(PathType.WATER, -1.0F);
    this.setPathfindingMalus(PathType.WATER_BORDER, 16.0F);
    this.setPathfindingMalus(PathType.COCOA, -1.0F);
    this.setPathfindingMalus(PathType.FENCE, -1.0F);
  }

  public static AttributeSupplier.Builder createAttributes() {
    return Mob.createMobAttributes()
        .add(Attributes.MAX_HEALTH, 10.0D)
        .add(Attributes.FLYING_SPEED, 0.6F)
        .add(Attributes.MOVEMENT_SPEED, 0.3F)
        .add(Attributes.ATTACK_DAMAGE, 2.0D)
        .add(Attributes.FOLLOW_RANGE, 48.0D);
  }

  public static boolean isExtinguishable(LevelReader level, BlockPos pos) {
    return level.getBlockState(pos).is(Blocks.FIRE) && !level.getBlockState(pos.below()).isFireSource(level, pos.below(), Direction.UP);
  }

  public void setTTL(int ttl) {
    this.ttl = ttl;
  }

  @Override
  protected void defineSynchedData(SynchedEntityData.Builder builder) {
    super.defineSynchedData(builder);
    builder.define(DATA_FLAGS_ID, (byte) 0);
  }

  @Override
  public float getWalkTargetValue(BlockPos pos, LevelReader level) {
    return level.getBlockState(pos).isAir() ? 10.0F : 0.0F;
  }

  @Override
  protected void registerGoals() {
    this.goalSelector.addGoal(1, new FireFightingGoal(this));
    this.goalSelector.addGoal(8, new WanderGoal());
    this.goalSelector.addGoal(9, new FloatGoal(this));
    this.targetSelector.addGoal(0, new TargetFireGoal(this));
  }

  @Override
  public void addAdditionalSaveData(CompoundTag compound) {
    super.addAdditionalSaveData(compound);
    compound.putInt("ttl", this.ttl);
  }

  @Override
  public void readAdditionalSaveData(CompoundTag compound) {
    super.readAdditionalSaveData(compound);
    if (compound.contains("ttl", Tag.TAG_INT)) {
      this.setTTL(compound.getInt("ttl"));
    }
  }

  @Override
  public boolean doHurtTarget(Entity entity) {
    return false;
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
  }

  @Override
  public void aiStep() {
    super.aiStep();
    if (!this.level().isClientSide) {
      if (this.ttl != -1 && this.ttl-- <= 0) {
        this.discard();
        return;
      }
      this.setRolling(this.getTarget() != null && this.getTarget().distanceToSqr(this) < 4.0D);
    }
  }

  private boolean isRolling() {
    return (this.entityData.get(DATA_FLAGS_ID) & 2) != 0;
  }

  private void setRolling(boolean isRolling) {
    byte flags = this.entityData.get(DATA_FLAGS_ID);
    this.entityData.set(DATA_FLAGS_ID, (byte) (isRolling ? flags | 2 : flags & ~2));
  }

  @Override
  protected PathNavigation createNavigation(Level level) {
    FlyingPathNavigation navigation = new FlyingPathNavigation(this, level) {
      @Override
      public boolean isStableDestination(BlockPos pos) {
        return !this.level.getBlockState(pos.below()).isAir();
      }
    };
    navigation.setCanOpenDoors(false);
    navigation.setCanFloat(false);
    navigation.setCanPassDoors(true);
    return navigation;
  }

  @Override
  public boolean isFood(ItemStack stack) {
    return stack.is(ItemTags.FLOWERS);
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
  @Override
  public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
    return null;
  }

  @Override
  protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {
  }

  @Override
  public boolean isFlapping() {
    return this.isFlying() && this.tickCount % AdvancedBee.TICKS_PER_FLAP == 0;
  }

  @Override
  public boolean isFlying() {
    return !this.onGround();
  }

  @Override
  public boolean hurt(DamageSource source, float amount) {
    if (source.is(DamageTypeTags.IS_FIRE)) {
      return false;
    }
    return super.hurt(source, amount);
  }

  @Override
  @Deprecated
  protected void jumpInLiquid(TagKey<Fluid> fluidTag) {
    this.jumpInLiquidInternal();
  }

  private void jumpInLiquidInternal() {
    this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.01D, 0.0D));
  }

  @Override
  public void jumpInFluid(net.neoforged.neoforge.fluids.FluidType type) {
    this.jumpInLiquidInternal();
  }

  @Override
  public Vec3 getLeashOffset() {
    return new Vec3(0.0D, 0.5F * this.getEyeHeight(), this.getBbWidth() * 0.2F);
  }

  @Override
  public boolean isAngry() {
    return false;
  }

  class WanderGoal extends Goal {
    private CachedPathHolder cachedPathHolder;

    WanderGoal() {
      this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
      return DrabbleBeeEntity.this.navigation.isDone() && DrabbleBeeEntity.this.random.nextInt(10) == 0;
    }

    @Override
    public boolean canContinueToUse() {
      return DrabbleBeeEntity.this.navigation.isInProgress();
    }

    @Override
    public void start() {
      if (ConfigManager.getImprovedAI()) {
        cachedPathHolder = SmartBee.smartBee(DrabbleBeeEntity.this, cachedPathHolder);
      } else {
        Vec3 pos = this.findPos();
        if (pos != null) {
          DrabbleBeeEntity.this.navigation.moveTo(DrabbleBeeEntity.this.navigation.createPath(BlockPos.containing(pos), 1), 1.0D);
        }
      }
    }

    @Nullable
    private Vec3 findPos() {
      Vec3 view = DrabbleBeeEntity.this.getViewVector(0.0F);
      Vec3 pos = HoverRandomPos.getPos(DrabbleBeeEntity.this, 8, 7, view.x, view.z, (float) (Math.PI / 2), 3, 1);
      return pos != null ? pos : AirAndWaterRandomPos.getPos(DrabbleBeeEntity.this, 8, 4, -2, view.x, view.z, (float) (Math.PI / 2));
    }
  }

  static class TargetFireGoal extends Goal {
    private final DrabbleBeeEntity entity;
    private int searchDelay;

    TargetFireGoal(DrabbleBeeEntity entity) {
      this.entity = entity;
      this.searchDelay = this.adjustedTickDelay(40);
    }

    @Override
    public boolean canUse() {
      return this.entity.fireTarget == null;
    }

    @Override
    public void tick() {
      if (this.searchDelay-- > 0) {
        return;
      }
      this.searchDelay = this.adjustedTickDelay(20);
      Level level = this.entity.level();
      AABB box = FIRE_SEARCH.move(this.entity.blockPosition());
      for (BlockPos spot : BlockPos.betweenClosed((int) box.minX, (int) box.minY, (int) box.minZ, (int) box.maxX, (int) box.maxY, (int) box.maxZ)) {
        if (isExtinguishable(level, spot)) {
          this.entity.fireTarget = spot.immutable();
          return;
        }
      }
    }

    @Override
    public void stop() {
      this.entity.fireTarget = null;
    }
  }

  static class FireFightingGoal extends Goal {
    private final DrabbleBeeEntity entity;

    FireFightingGoal(DrabbleBeeEntity entity) {
      this.entity = entity;
    }

    @Override
    public boolean canUse() {
      return this.entity.fireTarget != null;
    }

    @Override
    public void tick() {
      BlockPos pos = this.entity.fireTarget;
      Level level = this.entity.level();
      if (pos != null && isExtinguishable(level, pos)) {
        double x = pos.getX() + 0.5D - this.entity.getX();
        double y = pos.getY() - (0.5D + this.entity.getY(0.5D));
        double z = pos.getZ() + 0.5D - this.entity.getZ();
        BucketEntity bucket = new BucketEntity(this.entity, new Vec3(x, y, z), level);
        bucket.setPos(this.entity.getX(), this.entity.getY(0.5D) + 0.5D, bucket.getZ());
        level.addFreshEntity(bucket);
      }
    }

    @Override
    public void stop() {
      this.entity.fireTarget = null;
    }
  }
}
