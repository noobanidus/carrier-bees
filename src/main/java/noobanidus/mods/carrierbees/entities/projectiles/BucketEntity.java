package noobanidus.mods.carrierbees.entities.projectiles;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraftforge.fml.network.NetworkHooks;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.init.ModParticles;

import javax.annotation.Nullable;

@OnlyIn(
    value = Dist.CLIENT,
    _interface = ItemSupplier.class
)
public class BucketEntity extends AbstractHurtingProjectile implements IEntityAdditionalSpawnData, ItemSupplier {
  private static ItemStack BUCKET = new ItemStack(Items.WATER_BUCKET);

  public BucketEntity(EntityType<? extends AbstractHurtingProjectile> type, LivingEntity parent, double aX, double aY, double aZ, Level world) {
    super(type, parent, aX, aY, aZ, world);
  }

  public BucketEntity(EntityType<? extends BucketEntity> type, Level world) {
    super(type, world);
  }

  @Override
  public void tick() {
    if (!level.isClientSide && level.getBlockState(blockPosition()).getBlock() == Blocks.FIRE) {
      removeFire(level, blockPosition());
      this.remove();
    }

    super.tick();

    for (int i = 0; i < 8; i++) {
      level.addParticle(ParticleTypes.SPLASH, getX() + level.random.nextDouble() - 0.5, getY() + level.random.nextFloat() - 0.5, getZ() + level.random.nextDouble() - 0.5, xPower, yPower, zPower);
    }

    if (!level.isClientSide && this.tickCount > 30 * 20) {
      this.remove();
    }
  }

  public BucketEntity(LivingEntity parent, double accelX, double accelY, double accelZ, Level world) {
    this(ModEntities.BUCKET_PROJECTILE.get(), parent, accelX, accelY, accelZ, world);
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

  @Nullable
  private BlockPos firePosition(Level world, BlockPos pos) {
    for (BlockPos possible : BlockPos.betweenClosed(pos.getX() - 2, pos.getY() - 2, pos.getZ() - 2, pos.getX() + 2, pos.getY() + 2, pos.getZ() + 2)) {
      if (world.getBlockState(possible).getBlock() == Blocks.FIRE) {
        if (!world.getBlockState(possible.below()).isFireSource(world, possible.below(), Direction.UP)) {
          return possible.immutable();
        }
      }
    }
    return null;
  }

  private void removeFire(Level world, BlockPos firePos) {
    world.removeBlock(firePos, false);
    world.playSound(null, firePos, SoundEvents.GENERIC_EXTINGUISH_FIRE, SoundSource.NEUTRAL, 1, 1);
    for (int i = 0; i < 5; i++) {
      world.addParticle(ParticleTypes.SPLASH, firePos.getX() + 0.5 + world.random.nextFloat() - 0.5, firePos.getY() + 0.5 + world.random.nextFloat() - 0.5, firePos.getZ() + 0.5 + world.random.nextFloat() - 0.5, 0, 0, 0);
    }
  }

  @Override
  protected void onHit(HitResult ray) {
    super.onHit(ray);
    if (!level.isClientSide()) {
      if (ray.getType() == HitResult.Type.BLOCK) {
        BlockHitResult blockTrace = (BlockHitResult) ray;
        BlockPos firePos = this.firePosition(level, blockTrace.getBlockPos());
        if (firePos != null) {
          removeFire(level, firePos);
        }
      }
    }
    if (!level.isClientSide) {
      this.remove();
    }
  }

  @Override
  public void setSecondsOnFire(int seconds) {
  }

  @Override
  public Packet<?> getAddEntityPacket() {
    return NetworkHooks.getEntitySpawningPacket(this);
  }

  @Override
  public void writeSpawnData(FriendlyByteBuf buffer) {
    buffer.writeDouble(xPower);
    buffer.writeDouble(yPower);
    buffer.writeDouble(zPower);
  }

  @Override
  public void readSpawnData(FriendlyByteBuf additionalData) {
    xPower = additionalData.readDouble();
    yPower = additionalData.readDouble();
    zPower = additionalData.readDouble();
  }

  @OnlyIn(Dist.CLIENT)
  @Override
  public void handleEntityEvent(byte id) {
    if (id == 3) {
      for (int i = 0; i < 8; ++i) {
        this.level.addParticle(new ItemParticleOption(ParticleTypes.ITEM, getItem()), false, this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
      }
    } else {
      super.handleEntityEvent(id);
    }
  }
}
