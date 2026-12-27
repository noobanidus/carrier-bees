package noobanidus.mods.carrierbees.init;


import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import noobanidus.mods.carrierbees.CarrierBees;

public class ModSounds {
  private static final DeferredRegister<SoundEvent> REGISTER = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, CarrierBees.MODID);

  public static final DeferredHolder<SoundEvent, SoundEvent> SPLOOSH = REGISTER.register("honey_projectile.sploosh", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("honey_projectile.sploosh")));
  public static final DeferredHolder<SoundEvent, SoundEvent> CRUMBLE = REGISTER.register("crumbled_item", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("crumbled_item")));
  public static final DeferredHolder<SoundEvent, SoundEvent> GENERIC_BEE_DIES = REGISTER.register("entity.genericbee.dies", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("entity.genericbee.dies")));
  public static final DeferredHolder<SoundEvent, SoundEvent> GENERIC_BEE_HURT = REGISTER.register("entity.genericbee.hurt", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("entity.genericbee.hurt")));
  public static final DeferredHolder<SoundEvent, SoundEvent> GENERIC_BEE_AMBIENT = REGISTER.register("entity.genericbee.ambient", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("entity.genericbee.ambient")));
  public static final DeferredHolder<SoundEvent, SoundEvent> GENERIC_BEE_LOOP = REGISTER.register("entity.genericbee.loop", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("entity.genericbee.loop")));
  public static final DeferredHolder<SoundEvent, SoundEvent> GENERIC_BEE_LOOP_AGGRESSIVE = REGISTER.register("entity.genericbee.loop_aggressive", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("entity.genericbee.loop_aggressive")));
  public static final DeferredHolder<SoundEvent, SoundEvent> BOOGER_BEE_HURT = REGISTER.register("entity.boogerbee.hurt", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("entity.boogerbee.hurt")));
  public static final DeferredHolder<SoundEvent, SoundEvent> BOOGER_BEE_AMBIENT = REGISTER.register("entity.boogerbee.ambient", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("entity.boogerbee.ambient")));
  public static final DeferredHolder<SoundEvent, SoundEvent> BOOGER_BEE_DIES = REGISTER.register("entity.boogerbee.dies", () -> SoundEvent.createVariableRangeEvent(CarrierBees.rl("entity.boogerbee.dies")));

  public static void register (IEventBus bus) {
    REGISTER.register(bus);
  }
}
