package noobanidus.mods.carrierbees.gen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.CarrierBeesTags;

import java.util.concurrent.CompletableFuture;

public class CarrierBeesItemTagProvider extends ItemTagsProvider {
  public CarrierBeesItemTagProvider(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_, CompletableFuture<TagLookup<Block>> p_275322_, @org.jetbrains.annotations.Nullable ExistingFileHelper existingFileHelper) {
    super(p_275343_, p_275729_, p_275322_, CarrierBees.MODID, existingFileHelper);
  }

  @Override
  protected void addTags(HolderLookup.Provider provider) {
    tag(CarrierBeesTags.Items.CRUMBLE_BLACKLIST);
    tag(CarrierBeesTags.Items.FUMBLE_BLACKLIST);
  }

  @Override
  public String getName() {
    return "Carrier Bees Item Tags";
  }
}
