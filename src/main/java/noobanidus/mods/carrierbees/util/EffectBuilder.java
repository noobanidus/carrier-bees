package noobanidus.mods.carrierbees.util;

import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

public class EffectBuilder {
  private Holder<MobEffect> effect;
  private int duration;
  private int amplifier;

  public EffectBuilder(Holder<MobEffect> effect, int duration, int amplifier) {
    this.effect = effect;
    this.duration = duration;
    this.amplifier = amplifier;
  }

  public MobEffectInstance build() {
    return new MobEffectInstance(effect, duration, amplifier);
  }

  public CompoundTag asTag() {
    CompoundTag tag = new CompoundTag();
    tag.putInt("d", duration);
    tag.putInt("a", amplifier);
    tag.putString("n", effect.unwrapKey().orElseThrow().location().toString());
    return tag;
  }
}
