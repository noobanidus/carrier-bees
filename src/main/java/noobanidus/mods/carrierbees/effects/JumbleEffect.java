package noobanidus.mods.carrierbees.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class JumbleEffect extends MobEffect implements IBeeEffect {
  public JumbleEffect() {
    super(MobEffectCategory.HARMFUL, 0xff00de);
  }

  @Override
  public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
    return true;
  }
}
