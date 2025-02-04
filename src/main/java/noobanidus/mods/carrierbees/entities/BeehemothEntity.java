package noobanidus.mods.carrierbees.entities;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.AgableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.entities.ai.BeehemothAIRide;
import noobanidus.mods.carrierbees.init.ModItems;
import noobanidus.mods.carrierbees.init.ModSounds;

import javax.annotation.Nullable;
import java.util.EnumSet;

import net.minecraft.world.entity.ai.control.MoveControl.Operation;

import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;

public class BeehemothEntity extends TamableAnimal implements FlyingAnimal, IAppleBee {
  private static final EntityDataAccessor<Boolean> SADDLED = SynchedEntityData.defineId(BeehemothEntity.class, EntityDataSerializers.BOOLEAN);
  private static final EntityDataAccessor<Boolean> QUEEN = SynchedEntityData.defineId(BeehemothEntity.class, EntityDataSerializers.BOOLEAN);

  private boolean stopWandering = false;
  private boolean hasItemTarget = false;

  public float offset1, offset2, offset3, offset4, offset5, offset6;

  public BeehemothEntity(EntityType<? extends BeehemothEntity> type, Level world) {
    super(type, world);
    this.moveControl = new MoveHelperController(this);
    this.offset1 = (this.random.nextFloat() - 0.5f);
    this.offset2 = (this.random.nextFloat() - 0.5f);
    this.offset3 = (this.random.nextFloat() - 0.5f);
    this.offset4 = (this.random.nextFloat() - 0.5f);
    this.offset5 = (this.random.nextFloat() - 0.5f);
    this.offset6 = (this.random.nextFloat() - 0.5f);
  }

  private static TranslatableComponent QUEEN_NAME = new TranslatableComponent("entity.carrierbees.beehemoth_queen");

  @Override
  protected Component getTypeName() {
    if (isQueen()) {
      return QUEEN_NAME;
    }
    return super.getTypeName();
  }

  @Override
  protected void defineSynchedData() {
    super.defineSynchedData();
    this.entityData.define(SADDLED, false);
    this.entityData.define(QUEEN, false);
  }

  public boolean isQueen() {
    return this.entityData.get(QUEEN);
  }

  public boolean isSaddled() {
    return this.entityData.get(SADDLED);
  }

  public void setSaddled(boolean saddled) {
    this.entityData.set(SADDLED, saddled);
  }

  public void setQueen(boolean queen) {
    this.entityData.set(QUEEN, queen);
  }

  @Override
  public void addAdditionalSaveData(CompoundTag tag) {
    super.addAdditionalSaveData(tag);
    tag.putBoolean("saddled", isSaddled());
    tag.putBoolean("queen", isQueen());
  }

  @Override
  public void readAdditionalSaveData(CompoundTag tag) {
    super.readAdditionalSaveData(tag);
    setSaddled(tag.getBoolean("saddled"));
    setQueen(tag.contains("queen") && tag.getBoolean("queen"));
  }

  @Override
  protected boolean isMovementNoisy() {
    return false;
  }

  @Override
  public boolean hurt(DamageSource source, float amount) {
    if (source == DamageSource.OUT_OF_WORLD || source.getEntity() instanceof Player) {
      return super.hurt(source, amount);
    }

    return false;
  }

  public static AttributeSupplier.Builder createAttributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 42.0D).add(Attributes.FLYING_SPEED, 0.6).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.ATTACK_DAMAGE, 4.0D).add(Attributes.FOLLOW_RANGE, 128.0D);
  }

  @Override
  protected void registerGoals() {
    this.goalSelector.addGoal(0, new BeehemothAIRide(this, 3.2D));
    this.goalSelector.addGoal(3, new TemptGoal(this, 3.2d, Ingredient.of(Items.SUGAR), false));
    this.goalSelector.addGoal(4, new RandomFlyGoal(this));
    this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 10));
    this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    this.goalSelector.addGoal(9, new FloatGoal(this));
  }

  @Override
  protected PathNavigation createNavigation(Level pLevel) {
    return new DirectPathNavigator(this, pLevel);
  }

  @Nullable
  @Override
  public Entity getControllingPassenger() {
    for (Entity p : this.getPassengers()) {
      return p;
    }
    return null;
  }

  public InteractionResult mobInteract(Player player, InteractionHand hand) {
    ItemStack stack = player.getItemInHand(hand);
    Item item = stack.getItem();
    if (this.level.isClientSide) {
      if (this.isTame() && this.isOwnedBy(player)) {
        return InteractionResult.SUCCESS;
      } else {
        return !(this.getHealth() < this.getMaxHealth()) && this.isTame() ? InteractionResult.PASS : InteractionResult.SUCCESS;
      }
    } else {
      if (this.isTame()) {
        if (this.isOwnedBy(player)) {
          if (item == ModItems.ROYAL_JELLY.get() && !isQueen()) {
            this.usePlayerItem(player, stack);
            setQueen(true);
            CarrierBees.QUEEN_PREDICATE.trigger((ServerPlayer) player, null);
            return InteractionResult.CONSUME;
          }

          if (item == Items.SUGAR && this.getHealth() < this.getMaxHealth()) {
            this.usePlayerItem(player, stack);
            this.heal(10);
            return InteractionResult.CONSUME;
          }

          if (item == Items.SADDLE && !isSaddled()) {
            this.usePlayerItem(player, stack);
            this.setSaddled(true);
            CarrierBees.STEED_PREDICATE.trigger((ServerPlayer) player, null);
            return InteractionResult.CONSUME;
          }

          if (stack.isEmpty() && isSaddled() && player.isShiftKeyDown()) {
            setSaddled(false);
            ItemStack saddle = new ItemStack(Items.SADDLE);
            if (player.addItem(saddle)) {
              ItemEntity entity = new ItemEntity(player.level, player.getX(), player.getY(), player.getZ(), saddle);
              player.level.addFreshEntity(entity);
            }
          }

          if (stack.isEmpty() && !this.isVehicle() && !player.isSecondaryUseActive()) {
            if (!this.level.isClientSide) {
              player.startRiding(this);
            }

            return InteractionResult.sidedSuccess(this.level.isClientSide);
          }
        }
      } else if (item == Items.SUGAR) {
        this.usePlayerItem(player, stack);
        if (this.random.nextInt(3) == 0 && !net.minecraftforge.event.ForgeEventFactory.onAnimalTame(this, player)) {
          this.tame(player);
          this.setOrderedToSit(true);
          this.level.broadcastEntityEvent(this, (byte) 7);
        } else {
          this.level.broadcastEntityEvent(this, (byte) 6);
        }

        this.setPersistenceRequired();
        return InteractionResult.CONSUME;
      }

      InteractionResult actionresulttype1 = super.mobInteract(player, hand);
      if (actionresulttype1.consumesAction()) {
        this.setPersistenceRequired();
      }

      return actionresulttype1;
    }
  }

  public void positionRider(Entity passenger) {
    if (this.hasPassenger(passenger)) {
      float radius = -0.25F;
      float angle = (0.01745329251F * this.yBodyRot);
      double extraX = radius * Mth.sin((float) (Math.PI + angle));
      double extraZ = radius * Mth.cos(angle);
      passenger.setPos(this.getX() + extraX, this.getY() + this.getPassengersRidingOffset() + passenger.getMyRidingOffset(), this.getZ() + extraZ);
    }
  }

  public double getPassengersRidingOffset() {
    float f = Math.min(0.25F, this.animationSpeed);
    float f1 = this.animationPosition;
    return (double) this.getBbHeight() - 0.2D + (double) (0.12F * Mth.cos(f1 * 0.7F) * 0.7F * f);
  }

  public boolean isNoGravity() {
    return true;
  }

  @Override
  protected void checkFallDamage(double pY, boolean pOnGround, BlockState pState, BlockPos pPos) {
  }

  @Override
  public boolean causeFallDamage(float p_225503_1_, float p_225503_2_) {
    return false;
  }

  @Override
  protected void playBlockFallSound() {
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
    return ModSounds.BEEHEMOTH_HURT.get();
  }

  @Override
  protected SoundEvent getDeathSound() {
    return ModSounds.BEEHEMOTH_DEATH.get();
  }

  public void tick() {
    super.tick();
    stopWandering = isLeashed();
  }

  private BlockPos getGroundPosition(BlockPos radialPos) {
    while (radialPos.getY() > 1 && level.isEmptyBlock(radialPos)) {
      radialPos = radialPos.below();
    }
    if (radialPos.getY() <= 1) {
      return new BlockPos(radialPos.getX(), level.getSeaLevel(), radialPos.getZ());
    }
    return radialPos;
  }

  @Nullable
  @Override
  public AgableMob getBreedOffspring(ServerLevel serverWorld, AgableMob ageableEntity) {
    return null;
  }

  @Override
  public boolean safeIsAngry() {
    return false;
  }

  @Override
  public boolean isBeehemoth() {
    return true;
  }

  @Override
  public void setLeashedTo(Entity pEntity, boolean pSendAttachNotification) {
    super.setLeashedTo(pEntity, pSendAttachNotification);
    stopWandering = true;
  }

  static class MoveHelperController extends MoveControl {
    private final BeehemothEntity parentEntity;

    public MoveHelperController(BeehemothEntity sunbird) {
      super(sunbird);
      this.parentEntity = sunbird;
    }

    public void tick() {
      if (this.operation == Operation.STRAFE) {
        Vec3 vector3d = new Vec3(this.wantedX - parentEntity.getX(), this.wantedY - parentEntity.getY(), this.wantedZ - parentEntity.getZ());
        double d0 = vector3d.length();
        parentEntity.setDeltaMovement(parentEntity.getDeltaMovement().add(0, vector3d.scale(this.speedModifier * 0.05D / d0).y(), 0));
        float f = (float) this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
        float f1 = (float) this.speedModifier * f;
        this.strafeForwards = 1.0F;
        this.strafeRight = 0.0F;

        this.mob.setSpeed(f1);
        this.mob.setZza(this.strafeForwards);
        this.mob.setXxa(this.strafeRight);
        this.operation = MoveControl.Operation.WAIT;
      } else if (this.operation == MoveControl.Operation.MOVE_TO) {
        Vec3 vector3d = new Vec3(this.wantedX - parentEntity.getX(), this.wantedY - parentEntity.getY(), this.wantedZ - parentEntity.getZ());
        double d0 = vector3d.length();
        if (d0 < parentEntity.getBoundingBox().getSize()) {
          this.operation = MoveControl.Operation.WAIT;
          parentEntity.setDeltaMovement(parentEntity.getDeltaMovement().scale(0.5D));
        } else {
          double localSpeed = this.speedModifier;
          if (parentEntity.isVehicle()) {
            localSpeed *= 1.5D;
          }
          parentEntity.setDeltaMovement(parentEntity.getDeltaMovement().add(vector3d.scale(localSpeed * 0.005D / d0)));
          if (parentEntity.getTarget() == null) {
            Vec3 vector3d1 = parentEntity.getDeltaMovement();
            parentEntity.yRot = -((float) Mth.atan2(vector3d1.x, vector3d1.z)) * (180F / (float) Math.PI);
            parentEntity.yBodyRot = parentEntity.yRot;
          } else {
            double d2 = parentEntity.getTarget().getX() - parentEntity.getX();
            double d1 = parentEntity.getTarget().getZ() - parentEntity.getZ();
            parentEntity.yRot = -((float) Mth.atan2(d2, d1)) * (180F / (float) Math.PI);
            parentEntity.yBodyRot = parentEntity.yRot;
          }
        }

      }
    }
  }

  public boolean isTargetBlocked(Vec3 target) {
    Vec3 Vector3d = new Vec3(this.getX(), this.getEyeY(), this.getZ());
    return this.level.clip(new ClipContext(Vector3d, target, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getType() != HitResult.Type.MISS;
  }

  public class DirectPathNavigator extends GroundPathNavigation {

    private Mob mob;

    public DirectPathNavigator(Mob mob, Level world) {
      super(mob, world);
      this.mob = mob;
    }

    public void tick() {
      ++this.tick;
    }

    public boolean moveTo(double x, double y, double z, double speedIn) {
      mob.getMoveControl().setWantedPosition(x, y, z, speedIn);
      return true;
    }

    public boolean moveTo(Entity entityIn, double speedIn) {
      mob.getMoveControl().setWantedPosition(entityIn.getX(), entityIn.getY(), entityIn.getZ(), speedIn);
      return true;
    }
  }


  static class RandomFlyGoal extends Goal {
    private final BeehemothEntity parentEntity;
    private BlockPos target = null;

    public RandomFlyGoal(BeehemothEntity mosquito) {
      this.parentEntity = mosquito;
      this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    public boolean canUse() {
      MoveControl movementcontroller = this.parentEntity.getMoveControl();
      if (parentEntity.stopWandering || parentEntity.hasItemTarget) {
        return false;
      }
      if (!movementcontroller.hasWanted() || target == null) {
        target = getBlockInViewBeehemoth();
        if (target != null) {
          this.parentEntity.getMoveControl().setWantedPosition(target.getX() + 0.5D, target.getY() + 0.5D, target.getZ() + 0.5D, 1.0D);
        }
        return true;
      }
      return false;
    }

    public boolean canContinueToUse() {
      return target != null && !parentEntity.stopWandering && !parentEntity.hasItemTarget && parentEntity.distanceToSqr(Vec3.atCenterOf(target)) > 2.4D && parentEntity.getMoveControl().hasWanted() && !parentEntity.horizontalCollision;
    }

    public void stop() {
      target = null;
    }

    public void tick() {
      if (target == null) {
        target = getBlockInViewBeehemoth();
      }
      if (target != null) {
        this.parentEntity.getMoveControl().setWantedPosition(target.getX() + 0.5D, target.getY() + 0.5D, target.getZ() + 0.5D, 1.0D);
        if (parentEntity.distanceToSqr(Vec3.atCenterOf(target)) < 2.5F) {
          target = null;
        }
      }
    }

    public BlockPos getBlockInViewBeehemoth() {
      float radius = 1 + parentEntity.getRandom().nextInt(5);
      float neg = parentEntity.getRandom().nextBoolean() ? 1 : -1;
      float renderYawOffset = parentEntity.yBodyRot;
      float angle = (0.01745329251F * renderYawOffset) + 3.15F + (parentEntity.getRandom().nextFloat() * neg);
      double extraX = radius * Mth.sin((float) (Math.PI + angle));
      double extraZ = radius * Mth.cos(angle);
      BlockPos radialPos = new BlockPos(parentEntity.getX() + extraX, parentEntity.getY() + 2, parentEntity.getZ() + extraZ);
      BlockPos ground = parentEntity.getGroundPosition(radialPos);
      BlockPos newPos = ground.above(1 + parentEntity.getRandom().nextInt(6));
      if (!parentEntity.isTargetBlocked(Vec3.atCenterOf(newPos)) && parentEntity.distanceToSqr(Vec3.atCenterOf(newPos)) > 6) {
        return newPos;
      }
      return null;
    }
  }
}
