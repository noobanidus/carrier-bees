package noobanidus.mods.carrierbees.init;

import com.tterrag.registrate.util.entry.RegistryEntry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import static noobanidus.mods.carrierbees.CarrierBees.REGISTRATE;

public class ModParticles {
  public static final RegistryEntry<SimpleParticleType> DRIPPING_BOOGER = REGISTRATE.simple("dripping_booger", ParticleType.class, () -> new SimpleParticleType(false));
  public static final RegistryEntry<SimpleParticleType> FALLING_BOOGER = REGISTRATE.simple("falling_booger", ParticleType.class, () -> new SimpleParticleType(false));
  public static final RegistryEntry<SimpleParticleType> LANDING_BOOGER = REGISTRATE.simple("landing_booger", ParticleType.class, () -> new SimpleParticleType(false));

  public static void load() {
  }
}
