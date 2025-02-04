package noobanidus.mods.carrierbees.entities.projectiles;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraftforge.fml.network.NetworkHooks;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.IAppleBee;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.world.BeeExplosion;

@OnlyIn(
    value = Dist.CLIENT,
    _interface = ItemSupplier.class
)
public class BombEntity extends AbstractHurtingProjectile implements IEntityAdditionalSpawnData, ItemSupplier {
  public static ItemStack BOMB = new ItemStack(Items.TNT);

  public BombEntity(EntityType<? extends BombEntity> type, Level world) {
    super(type, world);
  }

  public BombEntity(LivingEntity parent, double accelX, double accelY, double accelZ, Level world) {
    super(ModEntities.BOMB_PROJECTILE.get(), parent, accelX, accelY, accelZ, world);
  }

  @Override
  protected ParticleOptions getTrailParticle() {
    return new ItemParticleOption(ParticleTypes.ITEM, getItem());
  }

  @Override
  public void tick() {
    super.tick();

    if (!level.isClientSide && this.tickCount > 30 * 20) {
      this.remove();
    }
  }

  @Override
  public ItemStack getItem() {
    return BOMB;
  }

  @Override
  protected boolean shouldBurn() {
    return false;
  }

  @Override
  protected void onHit(HitResult ray) {
    super.onHit(ray);
    if (!level.isClientSide) {
      if (ray instanceof EntityHitResult) {
        EntityHitResult eray = (EntityHitResult) ray;
        Entity entity = eray.getEntity();
        if (entity != this && entity != this.getOwner() && !(entity instanceof IAppleBee) && !(entity instanceof Bee) && !(entity instanceof ItemEntity)) {
          entity.hurt(DamageSource.GENERIC, ConfigManager.getExplosionDamage());
        }
      }
    }
    BeeExplosion.createExplosion(this.level, this, this.getX(), this.getY(0.0625D), this.getZ());
    if (!level.isClientSide) {
      this.remove();
    }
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
