package noobanidus.mods.carrierbees.gen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import noobanidus.mods.carrierbees.CarrierBees;

import java.util.concurrent.CompletableFuture;

public class CarrierBeesBlockTagProvider extends BlockTagsProvider {
  public CarrierBeesBlockTagProvider(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_, @org.jetbrains.annotations.Nullable ExistingFileHelper existingFileHelper) {
    super(p_275343_, p_275729_, CarrierBees.MODID, existingFileHelper);
  }

  @Override
  protected void addTags(HolderLookup.Provider provider) {
  }

  @Override
  public String getName() {
    return "Carrier Bees Block Tags";
  }
}
