package noobanidus.mods.carrierbees.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.animal.Animal;
import noobanidus.mods.carrierbees.entities.IAdvancedBee;
import noobanidus.mods.carrierbees.init.ModSounds;

public class GenericBeeAngrySound<T extends Animal & IAdvancedBee> extends CarrierBeeSound<T> {
  public GenericBeeAngrySound(T p_i226058_1_, RandomSource random) {
    super(p_i226058_1_, ModSounds.GENERIC_BEE_LOOP_AGGRESSIVE.get(), SoundSource.NEUTRAL, random);
    this.delay = 0;
  }

  protected AbstractTickableSoundInstance getNextSound() {
    return new CarrierBeeFlightSound<>(this.bee, this.random);
  }

  protected boolean shouldSwitchSound() {
    return !this.bee.isAngry();
  }
}
