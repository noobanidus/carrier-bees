package noobanidus.mods.carrierbees.client.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.animal.Animal;
import noobanidus.mods.carrierbees.entities.IAdvancedBee;

public abstract class CarrierBeeSound<T extends Animal & IAdvancedBee> extends AbstractTickableSoundInstance {
  protected final T bee;
  private boolean hasSwitchedSound = false;

  public CarrierBeeSound(T bee, SoundEvent sound, SoundSource source, RandomSource random) {
    super(sound, source, random);
    this.bee = bee;
    this.x = bee.getX();
    this.y = bee.getY();
    this.z = bee.getZ();
    this.looping = true;
    this.delay = 0;
    this.volume = 0.0f;
  }

  @Override
  public void tick() {
    Minecraft mc = Minecraft.getInstance();
    if (this.shouldSwitchSound() && !isStopped()) {
      mc.getSoundManager().queueTickingSound(this.getNextSound());
      this.hasSwitchedSound = true;
    }

    if (!this.bee.isRemoved() && !this.hasSwitchedSound) {
      this.x = this.bee.getX();
      this.y = this.bee.getY();
      this.z = this.bee.getZ();
      float dist = (float) this.bee.getDeltaMovement().horizontalDistance();
      if (dist >= 0.005f) {
        this.pitch = Mth.lerp(Mth.clamp(dist, this.getMinPitch(), this.getMaxPitch()), this.getMinPitch(), this.getMaxPitch());
        this.volume = Mth.lerp(Mth.clamp(dist, 0.0F, 0.5F), 0.0F, 1.2F);
      } else {
        this.pitch = 0.0F;
        this.volume = 0.0F;
      }
    } else {
      this.stop();
    }
  }

  private float getMinPitch() {
    return this.bee.isBaby() ? 1.1F : 0.7F;
  }

  private float getMaxPitch() {
    return this.bee.isBaby() ? 1.5F : 1.1F;
  }

  public boolean canStartSilent() {
    return true;
  }

  public boolean canPlaySound() {
    return !this.bee.isSilent();
  }

  protected abstract AbstractTickableSoundInstance getNextSound();

  protected abstract boolean shouldSwitchSound();
}
