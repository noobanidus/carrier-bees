package noobanidus.mods.carrierbees.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;


import noobanidus.mods.carrierbees.entities.IAdvancedBee;

public class CarrierBeeAngrySound<T extends Animal & IAdvancedBee> extends CarrierBeeSound<T> {
  public CarrierBeeAngrySound(T p_i226058_1_, RandomSource random) {
    super(p_i226058_1_, SoundEvents.BEE_LOOP_AGGRESSIVE, SoundSource.NEUTRAL, random);
    this.delay = 0;
  }

  protected AbstractTickableSoundInstance getNextSound() {
    return new CarrierBeeFlightSound<>(this.bee, this.random);
  }

  protected boolean shouldSwitchSound() {
    return !this.bee.isAngry();
  }
}
