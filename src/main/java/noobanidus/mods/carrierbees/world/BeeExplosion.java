package noobanidus.mods.carrierbees.world;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.ForgeEventFactory;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.AppleBeeEntity;
import noobanidus.mods.carrierbees.entities.IAppleBee;
import noobanidus.mods.carrierbees.entities.projectiles.BombEntity;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;

import net.minecraft.world.level.Explosion.BlockInteraction;

public class BeeExplosion extends Explosion {
  private final Level world;
  private final double x;
  private final double y;
  private final double z;
  private final Entity exploder;
  private DamageSource damageSource;
  private final Vec3 position;

  public static BeeExplosion createExplosion(Level world, Entity entity, double x, double y, double z) {
    final BeeExplosion explosion = new BeeExplosion(world, entity, null, null, x, y, z, 4f, false, BlockInteraction.BREAK);
    if (net.minecraftforge.event.ForgeEventFactory.onExplosionStart(world, explosion)) return explosion;

    explosion.explode();
    explosion.finalizeExplosion(true);
    return explosion;
  }

  private BeeExplosion(Level world, @Nullable Entity exploder, @Nullable DamageSource source, @Nullable ExplosionDamageCalculator context, double x, double y, double z, float size, boolean causesFire, Explosion.BlockInteraction mode) {
    super(world, exploder, source, context, x, y, z, size, causesFire, mode);
    this.world = world;
    this.exploder = exploder;
    this.x = x;
    this.y = y;
    this.z = z;
    this.damageSource = DamageSource.explosion(this);
    this.position = new Vec3(this.x, this.y, this.z);
  }

  @Override
  public void explode() {
    float f3 = ConfigManager.getExplosionSize() * 2f;
    int k1 = Mth.floor(this.x - (double) f3 - 1.0D);
    int l1 = Mth.floor(this.x + (double) f3 + 1.0D);
    int i2 = Mth.floor(this.y - (double) f3 - 1.0D);
    int i1 = Mth.floor(this.y + (double) f3 + 1.0D);
    int j2 = Mth.floor(this.z - (double) f3 - 1.0D);
    int j1 = Mth.floor(this.z + (double) f3 + 1.0D);
    List<Entity> list = this.world.getEntities(this.exploder, new AABB((double) k1, (double) i2, (double) j2, (double) l1, (double) i1, (double) j1));
    ForgeEventFactory.onExplosionDetonate(this.world, this, list, f3);

    for (Entity entity : list) {
      if (entity.ignoreExplosion() || entity instanceof BombEntity || entity instanceof IAppleBee || entity instanceof Bee) {
        continue;
      }
      if (entity instanceof LivingEntity) {
        entity.hurt(this.getDamageSource(), ConfigManager.getExplosionDamage());
      }
    }
  }


  @Override
  public void finalizeExplosion(boolean ignored) {
    if (this.world.isClientSide) {
      this.world.playLocalSound(this.x, this.y, this.z, SoundEvents.GENERIC_EXPLODE, SoundSource.BLOCKS, 4.0F, (1.0F + (this.world.random.nextFloat() - this.world.random.nextFloat()) * 0.2F) * 0.7F, false);
    }

    if (!(ConfigManager.getExplosionSize() < 2.0F)) {
      this.world.addParticle(ParticleTypes.EXPLOSION_EMITTER, this.x, this.y, this.z, 1.0D, 0.0D, 0.0D);
    } else {
      this.world.addParticle(ParticleTypes.EXPLOSION, this.x, this.y, this.z, 1.0D, 0.0D, 0.0D);
    }
  }

  @Override
  public DamageSource getDamageSource() {
    return this.damageSource;
  }

  @Override
  @Nullable
  public LivingEntity getSourceMob() {
    if (this.exploder == null) {
      return null;
    } else if (this.exploder instanceof PrimedTnt) {
      return ((PrimedTnt) this.exploder).getOwner();
    } else if (this.exploder instanceof LivingEntity) {
      return (LivingEntity) this.exploder;
    } else {
      Entity e = ((AbstractHurtingProjectile) this.exploder).getOwner();
      if (e instanceof LivingEntity) {
        return (LivingEntity) e;
      }
      return null;
    }
  }

  @Override
  public void clearToBlow() {
  }

  @Override
  public List<BlockPos> getToBlow() {
    return Collections.emptyList();
  }

  @Override
  public Vec3 getPosition() {
    return this.position;
  }
}
