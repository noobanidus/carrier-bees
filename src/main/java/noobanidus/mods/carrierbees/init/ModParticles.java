package noobanidus.mods.carrierbees.init;


import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import noobanidus.mods.carrierbees.CarrierBees;

public class ModParticles {
  private static final DeferredRegister<ParticleType<?>> REGISTER = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, CarrierBees.MODID);

  public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DRIPPING_BOOGER = REGISTER.register("dripping_booger", () -> new SimpleParticleType(false));
  public static final DeferredHolder<ParticleType<?>, SimpleParticleType> FALLING_BOOGER = REGISTER.register("falling_booger", () -> new SimpleParticleType(false));
  public static final DeferredHolder<ParticleType<?>, SimpleParticleType> LANDING_BOOGER = REGISTER.register("landing_booger", () -> new SimpleParticleType(false));

  public static void register(IEventBus bus) {
    REGISTER.register(bus);
  }
}
