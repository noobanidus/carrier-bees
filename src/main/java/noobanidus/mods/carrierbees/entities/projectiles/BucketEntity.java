package noobanidus.mods.carrierbees.entities.projectiles;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import noobanidus.mods.carrierbees.entities.DrabbleBeeEntity;
import noobanidus.mods.carrierbees.init.ModEntities;

import javax.annotation.Nullable;

public class BucketEntity extends AbstractHurtingProjectile implements ItemSupplier {
  private static final ItemStack BUCKET = new ItemStack(Items.WATER_BUCKET);

  public BucketEntity(EntityType<? extends BucketEntity> type, Level world) {
    super(type, world);
  }

  public BucketEntity(LivingEntity parent, Vec3 movement, Level world) {
    super(ModEntities.BUCKET_PROJECTILE.get(), parent, movement, world);
  }

  @Override
  public void tick() {
    if (!level().isClientSide && level().getBlockState(blockPosition()).is(Blocks.FIRE)) {
      removeFire(blockPosition());
      this.discard();
      return;
    }

    super.tick();

    Vec3 movement = getDeltaMovement();
    for (int i = 0; i < 8; i++) {
      level().addParticle(ParticleTypes.SPLASH, getX() + random.nextDouble() - 0.5, getY() + random.nextDouble() - 0.5, getZ() + random.nextDouble() - 0.5, movement.x, movement.y, movement.z);
    }

    if (!level().isClientSide && this.tickCount > 30 * 20) {
      this.discard();
    }
  }

  @Override
  public ItemStack getItem() {
    return BUCKET;
  }

  @Override
  protected ParticleOptions getTrailParticle() {
    return ParticleTypes.SPLASH;
  }

  @Override
  protected boolean shouldBurn() {
    return false;
  }

  @Override
  public void igniteForTicks(int ticks) {
  }

  @Nullable
  private BlockPos firePosition(BlockPos pos) {
    for (BlockPos possible : BlockPos.betweenClosed(pos.getX() - 2, pos.getY() - 2, pos.getZ() - 2, pos.getX() + 2, pos.getY() + 2, pos.getZ() + 2)) {
      if (DrabbleBeeEntity.isExtinguishable(level(), possible)) {
        return possible.immutable();
      }
    }
    return null;
  }

  private void removeFire(BlockPos pos) {
    level().removeBlock(pos, false);
    level().playSound(null, pos, SoundEvents.GENERIC_EXTINGUISH_FIRE, SoundSource.NEUTRAL, 1, 1);
  }

  @Override
  protected void onHit(HitResult ray) {
    super.onHit(ray);
    if (!level().isClientSide) {
      if (ray instanceof BlockHitResult blockRay) {
        BlockPos firePos = this.firePosition(blockRay.getBlockPos());
        if (firePos != null) {
          removeFire(firePos);
        }
      }
      this.discard();
    }
  }

  @Override
  public void handleEntityEvent(byte id) {
    if (id == 3) {
      for (int i = 0; i < 8; ++i) {
        this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, getItem()), false, this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
      }
    } else {
      super.handleEntityEvent(id);
    }
  }
}
