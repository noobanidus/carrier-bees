/*
package noobanidus.mods.carrierbees.mixins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import noobanidus.mods.carrierbees.client.sound.*;
import noobanidus.mods.carrierbees.entities.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class MixinClientWorld {
  @Inject(method = "addEntity", at = @At(value = "RETURN"))
  private void beeHandleSpawnMob(Entity entityToSpawn, CallbackInfo ci) {
    if (entityToSpawn instanceof IAdvancedBee) {
      CarrierBeeSound<?> beeSound = null;
      if (entityToSpawn instanceof AdvancedBee bee) {
        if (entityToSpawn instanceof GenericBeeEntity) {
            beeSound = new GenericBeeAngrySound<>(bee);
          } else {
            beeSound = new GenericBeeFlightSound<>(bee);
          }
        } else {
          if (((IAdvancedBee) entityToSpawn).safeIsAngry()) {
            beeSound = new CarrierBeeAngrySound<>((AppleBeeEntity) entityToSpawn);
          } else {
            beeSound = new CarrierBeeFlightSound<>((AppleBeeEntity) entityToSpawn);
          }
        }
      } else if (entityToSpawn instanceof DrabbleBeeEntity) {
        beeSound = new CarrierBeeFlightSound<>((DrabbleBeeEntity) entityToSpawn);
      }
      if (beeSound != null) {
        Minecraft.getInstance().getSoundManager().queueTickingSound(beeSound);
      }
    }
  }
}
*/
