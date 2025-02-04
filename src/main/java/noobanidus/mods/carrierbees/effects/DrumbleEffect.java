package noobanidus.mods.carrierbees.effects;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffects;

import java.util.Random;

public class DrumbleEffect extends MobEffect implements IBeeEffect {
  private static final Random rand = new Random();

  public DrumbleEffect() {
    super(MobEffectCategory.HARMFUL, 0x9c0000);
  }

  @Override
  public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
    return true;
  }

  @Override
  public void applyEffectTick(LivingEntity entity, int amplifier) {
    if (rand.nextInt(8) == 0) {
      entity.level.addParticle(ParticleTypes.END_ROD, entity.getRandomX(1.0), entity.getRandomY() + 0.5, entity.getRandomZ(1.0), 0, 0, 0);
    }
    if (!entity.level.isClientSide && rand.nextInt(30) == 0) {
      if (entity.getEffect(MobEffects.MOVEMENT_SLOWDOWN) == null) {
        entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 15, 10, false, false, true));
      }
    }
  }
}
