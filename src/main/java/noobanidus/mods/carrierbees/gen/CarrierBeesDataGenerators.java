package noobanidus.mods.carrierbees.gen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import noobanidus.mods.carrierbees.CarrierBees;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = CarrierBees.MODID, bus = EventBusSubscriber.Bus.MOD)
public class CarrierBeesDataGenerators {
  @SubscribeEvent
  public static void gatherData(GatherDataEvent event) {
    DataGenerator generator = event.getGenerator();
    PackOutput output = event.getGenerator().getPackOutput();
    CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();
    ExistingFileHelper helper = event.getExistingFileHelper();

    BlockTagsProvider blocks = new BlockTagsProvider(output, provider, CarrierBees.MODID, helper) {
      @Override
      protected void addTags(HolderLookup.Provider provider) {
      }
    };
    generator.addProvider(event.includeServer(), blocks);

    generator.addProvider(event.includeServer(), new CarrierBeesItemTagProvider(output, provider, blocks.contentsGetter(), helper));
    generator.addProvider(event.includeServer(), new CarrierBeesMobEffectTagProvider(output, provider, helper));
    generator.addProvider(event.includeServer(), new CarrierBeesEntityTagsProvider(output, provider, helper));
    generator.addProvider(event.includeServer(), new CarrierBeesDamageTypeTagProvider(output, provider, helper));
    generator.addProvider(event.includeServer(), new LootTableProvider(output, Set.of(), List.of(new LootTableProvider.SubProviderEntry(CarrierBeesEntityLootProvider::new, LootContextParamSets.ENTITY)), provider));
    generator.addProvider(event.includeClient(), new CarrierBeesLanguageProvider(output));
    generator.addProvider(event.includeClient(), new CarrierBeesItemModelProvider(output, helper));
    generator.addProvider(event.includeClient(), new CarrierBeesParticleProvider(output, helper));
  }
}
