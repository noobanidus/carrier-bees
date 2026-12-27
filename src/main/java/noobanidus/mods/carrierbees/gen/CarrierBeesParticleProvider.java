package noobanidus.mods.carrierbees.gen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.ParticleDescriptionProvider;
import noobanidus.mods.carrierbees.init.ModParticles;

public class CarrierBeesParticleProvider extends ParticleDescriptionProvider {
  /**
   * Creates an instance of the data provider.
   *
   * @param output     the expected root directory the data generator outputs to
   * @param fileHelper the helper used to validate a texture's existence
   */
  protected CarrierBeesParticleProvider(PackOutput output, ExistingFileHelper fileHelper) {
    super(output, fileHelper);
  }

  @Override
  protected void addDescriptions() {
    this.sprite(ModParticles.DRIPPING_BOOGER.get(), ResourceLocation.withDefaultNamespace("drip_hang"));
    this.sprite(ModParticles.FALLING_BOOGER.get(), ResourceLocation.withDefaultNamespace("drip_fall"));
    this.sprite(ModParticles.LANDING_BOOGER.get(), ResourceLocation.withDefaultNamespace("drip_land"));
  }

  @Override
  public String getName() {
    return "Carrier Bees Particle Provider";
  }
}
