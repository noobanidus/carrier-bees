package noobanidus.mods.carrierbees.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import noobanidus.mods.carrierbees.entities.IAppleBee;

@OnlyIn(Dist.CLIENT)
public class CarrierBeeAngrySound<T extends Animal & IAppleBee> extends CarrierBeeSound<T> {
  public CarrierBeeAngrySound(T p_i226058_1_) {
    super(p_i226058_1_, SoundEvents.BEE_LOOP_AGGRESSIVE, SoundSource.NEUTRAL);
    this.delay = 0;
  }

  protected AbstractTickableSoundInstance getNextSound() {
    return new CarrierBeeFlightSound<>(this.beeInstance);
  }

  protected boolean shouldSwitchSound() {
    return !this.beeInstance.safeIsAngry();
  }
}
