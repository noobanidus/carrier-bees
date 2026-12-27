package noobanidus.mods.carrierbees.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class GenericEffect extends MobEffect implements IBeeEffect {
  public GenericEffect() {
    super(MobEffectCategory.HARMFUL, 0x160a82);
  }

  @Override
  public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
    return true;
  }
}
