package noobanidus.mods.carrierbees.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.animal.Animal;
import noobanidus.mods.carrierbees.entities.IAdvancedBee;
import noobanidus.mods.carrierbees.init.ModSounds;

public class GenericBeeFlightSound<T extends Animal & IAdvancedBee> extends CarrierBeeSound<T> {
  public GenericBeeFlightSound(T p_i226059_1_, RandomSource random) {
    super(p_i226059_1_, ModSounds.GENERIC_BEE_LOOP.get(), SoundSource.NEUTRAL, random);
  }

  protected AbstractTickableSoundInstance getNextSound() {
    return new CarrierBeeAngrySound<>(this.bee, this.random);
  }

  protected boolean shouldSwitchSound() {
    return this.bee.isAngry();
  }
}