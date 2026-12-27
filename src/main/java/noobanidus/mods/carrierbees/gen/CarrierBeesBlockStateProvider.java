package noobanidus.mods.carrierbees.gen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.init.ModBlocks;

public class CarrierBeesBlockStateProvider extends BlockStateProvider {
  public CarrierBeesBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
    super(output, CarrierBees.MODID, exFileHelper);
  }

  @Override
  protected void registerStatesAndModels() {
    getVariantBuilder(ModBlocks.CRAWL.get()).forAllStates(o -> new ConfiguredModel[]{new ConfiguredModel(models().getExistingFile(mcLoc("block/barrier")))});
  }

  @Override
  public String getName() {
    return "Carrier Bees Block State provider";
  }
}
