package noobanidus.mods.carrierbees.gen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import noobanidus.mods.carrierbees.CarrierBees;

import java.util.concurrent.CompletableFuture;

public class CarrierBeesDamageTypeTagProvider extends DamageTypeTagsProvider {
  public CarrierBeesDamageTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, ExistingFileHelper helper) {
    super(output, provider, CarrierBees.MODID, helper);
  }

  @Override
  protected void addTags(HolderLookup.Provider provider) {
  }

  @Override
  public String getName() {
    return "Carrier Bees Damage Type Tags";
  }
}
