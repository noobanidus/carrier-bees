package noobanidus.mods.carrierbees.effects;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import noobanidus.mods.carrierbees.config.ConfigManager;

public class DrumbleEffect extends SimpleEffect {
  public DrumbleEffect() {
    super(MobEffectCategory.HARMFUL, 0x9c0000);
  }

  @Override
  public boolean shouldApplyEffectTickThisTick(int p_295329_, int p_295167_) {
    return true;
  }

  @Override
  public boolean applyEffectTick(LivingEntity entity, int amplifier) {
    if (entity.getRandom().nextInt(8) == 0) {
      entity.level()
          .addParticle(ParticleTypes.END_ROD, entity.getRandomX(1.0), entity.getRandomY() + 0.5, entity.getRandomZ(1.0), 0, 0, 0);
    }
    if (!entity.level().isClientSide && entity.getRandom().nextInt(ConfigManager.getDrumbleChance()) == 0) {
      if (entity.getEffect(MobEffects.MOVEMENT_SLOWDOWN) == null) {
        entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 15, 10, false, false, true));
      }
    }
    return true;
  }
}
