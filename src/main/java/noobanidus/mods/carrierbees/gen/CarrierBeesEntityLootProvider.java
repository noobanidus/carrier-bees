package noobanidus.mods.carrierbees.gen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.registries.DeferredHolder;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.init.ModItems;

import java.util.stream.Stream;

public class CarrierBeesEntityLootProvider extends EntityLootSubProvider {
  public CarrierBeesEntityLootProvider(HolderLookup.Provider registries) {
    super(FeatureFlags.REGISTRY.allFlags(), registries);
  }

  @Override
  public void generate() {
    dropComb(ModEntities.CARRIER_BEE.get(), Items.HONEYCOMB);
    dropComb(ModEntities.BOMBLE_BEE.get(), ModItems.BOMBYCOMB.get());
    dropComb(ModEntities.FUMBLE_BEE.get(), ModItems.FUMBLECOMB.get());
    dropComb(ModEntities.STUMBLE_BEE.get(), ModItems.STUMBLECOMB.get());
    dropComb(ModEntities.CRUMBLE_BEE.get(), ModItems.CRUMBLECOMB.get());
    dropComb(ModEntities.DRUMBLE_BEE.get(), ModItems.DRUMBLECOMB.get());
    dropComb(ModEntities.TUMBLE_BEE.get(), ModItems.TUMBLECOMB.get());
    dropComb(ModEntities.THIMBLE_BEE.get(), ModItems.THIMBLECOMB.get());
    dropComb(ModEntities.JUMBLE_BEE.get(), ModItems.JUMBLECOMB.get());
    dropComb(ModEntities.GENERIC_BEE.get(), ModItems.GENERICCOMB.get());
    dropComb(ModEntities.BOOGER_BEE.get(), ModItems.BOOGERCOMB.get());
    add(ModEntities.DRABBLE_BEE.get(), LootTable.lootTable());
  }

  private void dropComb(EntityType<?> bee, ItemLike comb) {
    add(bee, LootTable.lootTable().withPool(LootPool.lootPool()
        .setRolls(ConstantValue.exactly(1))
        .add(LootItem.lootTableItem(comb)
            .apply(SetItemCountFunction.setCount(UniformGenerator.between(0, 1)))
            .apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.registries, UniformGenerator.between(0, 3))))));
  }

  @Override
  protected Stream<EntityType<?>> getKnownEntityTypes() {
    return ModEntities.getEntries().stream().map(DeferredHolder::value);
  }
}
