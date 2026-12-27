package noobanidus.mods.carrierbees.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;


import noobanidus.mods.carrierbees.entities.IAdvancedBee;

public class CarrierBeeFlightSound<T extends Animal & IAdvancedBee> extends CarrierBeeSound<T> {
  public CarrierBeeFlightSound(T p_i226059_1_, RandomSource random) {
    super(p_i226059_1_, SoundEvents.BEE_LOOP, SoundSource.NEUTRAL, random);
  }

  protected AbstractTickableSoundInstance getNextSound() {
    return new CarrierBeeAngrySound<>(this.bee, this.random);
  }

  protected boolean shouldSwitchSound() {
    return this.bee.isAngry();
  }
}