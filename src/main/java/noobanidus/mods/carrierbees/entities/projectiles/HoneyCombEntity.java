package noobanidus.mods.carrierbees.entities.projectiles;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraftforge.fml.network.NetworkHooks;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.AppleBeeEntity;
import noobanidus.mods.carrierbees.entities.IAppleBee;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.init.ModSounds;

import javax.annotation.Nullable;
import java.util.List;
import java.util.stream.Collectors;

@OnlyIn(
    value = Dist.CLIENT,
    _interface = ItemSupplier.class
)
public class HoneyCombEntity extends AbstractHurtingProjectile implements IEntityAdditionalSpawnData, ItemSupplier {
  private static ItemStack HONEY_COMB = new ItemStack(Items.HONEYCOMB);

  @Nullable
  public MobEffectInstance getInstance() {
    return new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 2, ConfigManager.getHoneycombSlow());
  }

  @Override
  public void tick() {
    super.tick();

    if (!level.isClientSide && this.tickCount > 30 * 20) {
      this.remove();
    }
  }

  public HoneyCombEntity(EntityType<? extends AbstractHurtingProjectile> type, LivingEntity parent, double aX, double aY, double aZ, Level world) {
    super(type, parent, aX, aY, aZ, world);
  }

  public HoneyCombEntity(EntityType<? extends HoneyCombEntity> type, Level world) {
    super(type, world);
  }

  public HoneyCombEntity(LivingEntity parent, double accelX, double accelY, double accelZ, Level world) {
    this(ModEntities.HONEY_COMB_PROJECTILE.get(), parent, accelX, accelY, accelZ, world);
  }

  @Override
  public ItemStack getItem() {
    return HONEY_COMB;
  }

  @Override
  protected ParticleOptions getTrailParticle() {
    return ParticleTypes.FALLING_HONEY;
  }

  @Override
  protected boolean shouldBurn() {
    return false;
  }

  @Override
  protected void onHit(HitResult ray) {
    super.onHit(ray);
    if (!level.isClientSide()) {
      if (ray.getType() == HitResult.Type.ENTITY) {
        EntityHitResult ray2 = (EntityHitResult) ray;
        Entity entity = ray2.getEntity();
        Entity shootingEntity = this.getOwner();
        if ((entity != this || entity != shootingEntity) && entity instanceof LivingEntity && !(entity instanceof IAppleBee) && !(entity instanceof Bee)) {
          LivingEntity living = (LivingEntity) ray2.getEntity();
          MobEffectInstance instance = getInstance();
          if (instance != null) {
            living.addEffect(instance);
          }
          DamageSource source;
          if (shootingEntity instanceof LivingEntity) {
            source = DamageSource.mobAttack((LivingEntity) shootingEntity).setMagic();
          } else {
            source = DamageSource.MAGIC;
          }
          float damage = ConfigManager.getHoneycombDamage(shootingEntity);
          if (damage > 0) {
            living.hurt(source, damage);
          }
          double val = ConfigManager.getHoneycombSize();
          List<LivingEntity> list = this.level.getEntities(living, this.getBoundingBox().inflate(val, val, val)).stream().filter(o -> o instanceof LivingEntity).map(o -> (LivingEntity) o).collect(Collectors.toList());
          level.addParticle(ParticleTypes.FALLING_HONEY, living.getX(), living.getY(), living.getZ(), 0, 0, 0);
          level.playSound(null, this.blockPosition(), ModSounds.SPLOOSH.get(), SoundSource.HOSTILE, 1f, 0.5f);
          for (LivingEntity l : list) {
            if (l == shootingEntity || l instanceof IAppleBee || l instanceof Bee) {
              continue;
            }
            if (instance != null) {
              l.addEffect(instance);
            }
            if (damage > 0) {
              l.hurt(source, damage);
            }
            level.addParticle(ParticleTypes.FALLING_HONEY, l.getX(), l.getY(), l.getZ(), 0, 0, 0);
          }
        }
      }
    }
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
