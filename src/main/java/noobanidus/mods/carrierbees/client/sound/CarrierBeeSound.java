package noobanidus.mods.carrierbees.client.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import noobanidus.mods.carrierbees.entities.IAppleBee;

public abstract class CarrierBeeSound<T extends Animal & IAppleBee> extends AbstractTickableSoundInstance {
  protected final T beeInstance;
  private boolean hasSwitchedSound = false;

  public CarrierBeeSound(T bee, SoundEvent p_i46532_1_, SoundSource p_i46532_2_) {
    super(p_i46532_1_, p_i46532_2_);
    this.beeInstance = bee;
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

    if (!this.beeInstance.removed && !this.hasSwitchedSound) {
      this.x = this.beeInstance.getX();
      this.y = this.beeInstance.getY();
      this.z = this.beeInstance.getZ();
      float dist = Mth.sqrt(Entity.getHorizontalDistanceSqr(this.beeInstance.getDeltaMovement()));
      if (this.beeInstance.isBeehemoth()) {
        dist *= 100;
      }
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
    if (this.beeInstance.isBeehemoth()) {
      return this.beeInstance.isBaby() ? 0.4F : 0.2F;
    } else {
      return this.beeInstance.isBaby() ? 1.1F : 0.7F;
    }
  }

  private float getMaxPitch() {
    if (this.beeInstance.isBeehemoth()) {
      return this.beeInstance.isBaby() ? 0.6F : 0.4F;
    } else {
      return this.beeInstance.isBaby() ? 1.5F : 1.1F;
    }
  }

  public boolean canStartSilent() {
    return true;
  }

  public boolean canPlaySound() {
    return !this.beeInstance.isSilent();
  }

  protected abstract AbstractTickableSoundInstance getNextSound();

  protected abstract boolean shouldSwitchSound();
}
