package noobanidus.mods.carrierbees.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class TumbleEffect extends MobEffect implements IBeeEffect {
  public TumbleEffect() {
    super(MobEffectCategory.HARMFUL, 0x532eca);
  }

  @Override
  public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
    return true;
  }
}
