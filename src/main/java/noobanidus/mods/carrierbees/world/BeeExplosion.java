package noobanidus.mods.carrierbees.world;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.EventHooks;

import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.IAdvancedBee;
import noobanidus.mods.carrierbees.entities.projectiles.BombEntity;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;

public class BeeExplosion extends Explosion {
  private final Level world;
  private final double x;
  private final double y;
  private final double z;
  private final Entity exploder;

  public static BeeExplosion createExplosion(Level world, Entity entity, double x, double y, double z) {
    final BeeExplosion explosion = new BeeExplosion(world, entity, null, null, x, y, z, 4f, false, BlockInteraction.KEEP);
    if (EventHooks.onExplosionStart(world, explosion)) return explosion;

    explosion.explode();
    explosion.finalizeExplosion(true);
    return explosion;
  }

  private BeeExplosion(Level world, @Nullable Entity exploder, @Nullable DamageSource source, @Nullable ExplosionDamageCalculator context, double x, double y, double z, float size, boolean causesFire, Explosion.BlockInteraction mode) {
    super(world, exploder, source, context, x, y, z, size, causesFire, mode, ParticleTypes.EXPLOSION, ParticleTypes.EXPLOSION_EMITTER, SoundEvents.GENERIC_EXPLODE);
    this.world = world;
    this.exploder = exploder;
    this.x = x;
    this.y = y;
    this.z = z;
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
    EventHooks.onExplosionDetonate(this.world, this, list, f3);

    DamageSource source = this.world.damageSources().explosion(this);
    for (Entity entity : list) {
      if (entity.ignoreExplosion(this) || entity instanceof BombEntity || entity instanceof IAdvancedBee || entity instanceof Bee) {
        continue;
      }
      if (entity instanceof LivingEntity) {
        entity.hurt(source, ConfigManager.getExplosionDamage());
      }
    }
  }


  @Override
  public void finalizeExplosion(boolean ignored) {
    if (this.world.isClientSide) {
      this.world.playLocalSound(this.x, this.y, this.z, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 4.0F, (1.0F + (this.world.random.nextFloat() - this.world.random.nextFloat()) * 0.2F) * 0.7F, false);
    }

    if (!(ConfigManager.getExplosionSize() < 2.0F)) {
      this.world.addParticle(ParticleTypes.EXPLOSION_EMITTER, this.x, this.y, this.z, 1.0D, 0.0D, 0.0D);
    } else {
      this.world.addParticle(ParticleTypes.EXPLOSION, this.x, this.y, this.z, 1.0D, 0.0D, 0.0D);
    }
  }

  @Override
  public void clearToBlow() {
  }

  @Override
  public List<BlockPos> getToBlow() {
    return Collections.emptyList();
  }
}
