package noobanidus.mods.carrierbees.mixins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import noobanidus.mods.carrierbees.client.sound.*;
import noobanidus.mods.carrierbees.entities.AdvancedBee;
import noobanidus.mods.carrierbees.entities.DrabbleBeeEntity;
import noobanidus.mods.carrierbees.entities.GenericBeeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class MixinClientWorld {
  @Inject(method = "addEntity", at = @At(value = "TAIL"))
  private void beeHandleSpawnMob(Entity entityToSpawn, CallbackInfo ci) {
    if (entityToSpawn instanceof AdvancedBee bee) {
      RandomSource random = SoundInstance.createUnseededRandom();
      CarrierBeeSound<?> beeSound;
      if (bee instanceof GenericBeeEntity) {
        beeSound = bee.isAngry() ? new GenericBeeAngrySound<>(bee, random) : new GenericBeeFlightSound<>(bee, random);
      } else {
        beeSound = bee.isAngry() ? new CarrierBeeAngrySound<>(bee, random) : new CarrierBeeFlightSound<>(bee, random);
      }
      Minecraft.getInstance().getSoundManager().queueTickingSound(beeSound);
    } else if (entityToSpawn instanceof DrabbleBeeEntity bee) {
      Minecraft.getInstance().getSoundManager().queueTickingSound(new CarrierBeeFlightSound<>(bee, SoundInstance.createUnseededRandom()));
    }
  }
}
