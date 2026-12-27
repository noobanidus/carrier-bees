package noobanidus.mods.carrierbees.gen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import noobanidus.mods.carrierbees.CarrierBees;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CarrierBeesEntityTagsProvider extends EntityTypeTagsProvider {
  public CarrierBeesEntityTagsProvider(PackOutput p_256095_, CompletableFuture<HolderLookup.Provider> p_256572_, @Nullable ExistingFileHelper existingFileHelper) {
    super(p_256095_, p_256572_, CarrierBees.MODID, existingFileHelper);
  }

  @Override
  protected void addTags(HolderLookup.Provider p_255894_) {
  }

  @Override
  public String getName() {
    return "Carrier Bees entity type tags";
  }
}
