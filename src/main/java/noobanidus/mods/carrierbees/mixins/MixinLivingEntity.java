package noobanidus.mods.carrierbees.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import noobanidus.mods.carrierbees.effects.SimpleEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public class MixinLivingEntity {
  @WrapOperation(method="tickEffects", at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;level()Lnet/minecraft/world/level/Level;"))
  private Level carrierbees$injectClientCancel (LivingEntity instance, Operation<Level> original, @Local(name="mobeffectinstance") MobEffectInstance mobeffectinstance) {
    Level level = original.call(instance);

    if (level.isClientSide() && mobeffectinstance.getEffect().value() instanceof SimpleEffect simple) {
      simple.onEffectExpire(instance, mobeffectinstance.getAmplifier());
    }

    return level;
  }
}
