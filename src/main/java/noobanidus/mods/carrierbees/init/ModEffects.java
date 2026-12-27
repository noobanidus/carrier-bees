package noobanidus.mods.carrierbees.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.effects.*;

public class ModEffects {
  private static final DeferredRegister<MobEffect> REGISTER = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, CarrierBees.MODID);

  public static final DeferredHolder<MobEffect, FumbleEffect> FUMBLE = REGISTER.register("fumble", FumbleEffect::new);
  public static final DeferredHolder<MobEffect, InstantExplosiveEffect> EXPLOSIVE = REGISTER.register("explosive", InstantExplosiveEffect::new);
  public static final DeferredHolder<MobEffect, StumbleEffect> STUMBLE = REGISTER.register("stumble", StumbleEffect::new);
  public static final DeferredHolder<MobEffect, CrumbleEffect> CRUMBLE = REGISTER.register("crumble", CrumbleEffect::new);
  public static final DeferredHolder<MobEffect, DrumbleEffect> DRUMBLE = REGISTER.register("drumble", DrumbleEffect::new);
  public static final DeferredHolder<MobEffect, TumbleEffect> TUMBLE = REGISTER.register("tumble", TumbleEffect::new);
  public static final DeferredHolder<MobEffect, ThimbleEffect> THIMBLE = REGISTER.register("thimble", ThimbleEffect::new);
  public static final DeferredHolder<MobEffect, JumbleEffect> JUMBLE = REGISTER.register("jumble", JumbleEffect::new);
  public static final DeferredHolder<MobEffect, GenericEffect> GENERIC = REGISTER.register("generic", GenericEffect::new);

  public static void register (IEventBus bus) {
    REGISTER.register(bus);
  }
}
