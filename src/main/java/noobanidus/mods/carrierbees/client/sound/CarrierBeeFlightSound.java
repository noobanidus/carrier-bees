package noobanidus.mods.carrierbees.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import noobanidus.mods.carrierbees.entities.IAppleBee;

@OnlyIn(Dist.CLIENT)
public class CarrierBeeFlightSound<T extends Animal & IAppleBee> extends CarrierBeeSound<T> {
  public CarrierBeeFlightSound(T p_i226059_1_) {
    super(p_i226059_1_, SoundEvents.BEE_LOOP, SoundSource.NEUTRAL);
  }

  protected AbstractTickableSoundInstance getNextSound() {
    return new CarrierBeeAngrySound<>(this.beeInstance);
  }

  protected boolean shouldSwitchSound() {
    return this.beeInstance.safeIsAngry();
  }
}