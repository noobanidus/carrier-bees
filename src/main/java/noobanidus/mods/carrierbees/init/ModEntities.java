package noobanidus.mods.carrierbees.init;

import com.tterrag.registrate.util.LazySpawnEggItem;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.loot.*;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.resources.ResourceLocation;
import noobanidus.mods.carrierbees.entities.*;
import noobanidus.mods.carrierbees.entities.projectiles.*;

import java.util.Arrays;
import java.util.List;

import static noobanidus.mods.carrierbees.CarrierBees.REGISTRATE;

import net.minecraft.world.level.storage.loot.ConstantIntValue;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.RandomValueBounds;
import net.minecraft.world.level.storage.loot.entries.LootItem;

public class ModEntities {
  public static RegistryEntry<EntityType<CarrierBeeEntity>> CARRIER_BEE = REGISTRATE.entity("carrier_bee", CarrierBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(0.9F, 0.8F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(Items.HONEYCOMB)
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<FumbleBeeEntity>> FUMBLE_BEE = REGISTRATE.entity("fumble_bee", FumbleBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(0.9F, 0.8F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.FUMBLECOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<BombleBeeEntity>> BOMBLE_BEE = REGISTRATE.entity("bomble_bee", BombleBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(1.0F, 0.9F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.BOMBYCOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<StumbleBeeEntity>> STUMBLE_BEE = REGISTRATE.entity("stumble_bee", StumbleBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(0.9F, 0.8F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.STUMBLECOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<CrumbleBeeEntity>> CRUMBLE_BEE = REGISTRATE.entity("crumble_bee", CrumbleBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(1.3F, 1.2F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.CRUMBLECOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<DrumbleBeeEntity>> DRUMBLE_BEE = REGISTRATE.entity("drumble_bee", DrumbleBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(2.F, 2F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.DRUMBLECOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<TumbleBeeEntity>> TUMBLE_BEE = REGISTRATE.entity("tumble_bee", TumbleBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(0.8F, 0.7F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.TUMBLECOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<ThimbleBeeEntity>> THIMBLE_BEE = REGISTRATE.entity("thimble_bee", ThimbleBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(0.45F, 0.35F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.THIMBLECOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<JumbleBeeEntity>> JUMBLE_BEE = REGISTRATE.entity("jumble_bee", JumbleBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(0.8F, 0.7F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.JUMBLECOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<GenericBeeEntity>> GENERIC_BEE = REGISTRATE.entity("generic_bee", GenericBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(0.8F, 0.7F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.GENERICCOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<BoogerBeeEntity>> BOOGER_BEE = REGISTRATE.entity("booger_bee", BoogerBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(0.45F, 0.35F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()
              .withPool(LootPool.lootPool()
                  .add(LootItem.lootTableItem(ModItems.BOOGERCOMB.get())
                      .apply(SetItemCountFunction.setCount(RandomValueBounds.between(0, 1)))
                      .apply(LootingEnchantFunction.lootingMultiplier(RandomValueBounds.between(0, 3)))
                  )
                  .setRolls(ConstantIntValue.exactly(1))
              )
          )
      )
      .register();

  public static RegistryEntry<EntityType<BeehemothEntity>> BEEHEMOTH = REGISTRATE.entity("beehemoth", BeehemothEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(1.2f, 1.2f))
      .loot((p, e) -> p.add(e, LootTable.lootTable()))
      .register();

  public static RegistryEntry<EntityType<DrabbleBeeEntity>> DRABBLE_BEE = REGISTRATE.entity("drabble_bee", DrabbleBeeEntity::new, MobCategory.CREATURE)
      .properties(o -> o.sized(0.8F, 0.7F))
      .loot((p, e) -> p.add(e, LootTable.lootTable()))
      .register();

  public static List<ResourceLocation> SUMMONABLES = Arrays.asList(CARRIER_BEE.getId(), FUMBLE_BEE.getId(), BOMBLE_BEE.getId(), STUMBLE_BEE.getId(), CRUMBLE_BEE.getId(), DRUMBLE_BEE.getId(), TUMBLE_BEE.getId(), THIMBLE_BEE.getId(), JUMBLE_BEE.getId());

  public static RegistryEntry<LazySpawnEggItem<CarrierBeeEntity>> CARRIER_BEE_EGG = REGISTRATE.item("carrier_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(CARRIER_BEE, 0xedc343, 0x43241b, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<BombleBeeEntity>> BOMBLE_BEE_EGG = REGISTRATE.item("bomble_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(BOMBLE_BEE, 0xedc343, 0xf94d38, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<FumbleBeeEntity>> FUMBLE_BEE_EGG = REGISTRATE.item("fumble_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(FUMBLE_BEE, 0xedc343, 0x6eae08, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<StumbleBeeEntity>> STUMBLE_BEE_EGG = REGISTRATE.item("stumble_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(STUMBLE_BEE, 0xd01adb, 0xcf97b5, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<CrumbleBeeEntity>> CRUMBLE_BEE_EGG = REGISTRATE.item("crumble_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(CRUMBLE_BEE, 0xeecf98, 0xa0814a, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<DrumbleBeeEntity>> DRUMBLE_BEE_EGG = REGISTRATE.item("drumble_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(DRUMBLE_BEE, 0xd8d2c0, 0x640000, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<TumbleBeeEntity>> TUMBLE_BEE_EGG = REGISTRATE.item("tumble_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(TUMBLE_BEE, 0xb974c2, 0x212373, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<ThimbleBeeEntity>> THIMBLE_BEE_EGG = REGISTRATE.item("thimble_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(THIMBLE_BEE, 0x2f363f, 0xd7d8d0, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<JumbleBeeEntity>> JUMBLE_BEE_EGG = REGISTRATE.item("jumble_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(JUMBLE_BEE, 0xff00de, 0x510042, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<GenericBeeEntity>> GENERIC_BEE_EGG = REGISTRATE.item("generic_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(GENERIC_BEE, 0xc8ff00, 0x160a82, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<BoogerBeeEntity>> BOOGER_BEE_EGG = REGISTRATE.item("booger_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(BOOGER_BEE, 0xc7b086, 0xe5b660, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<BeehemothEntity>> BEEHEMOTH_EGG = REGISTRATE.item("beehemoth_spawn_egg", (b) -> new LazySpawnEggItem<>(BEEHEMOTH, 0xed8a82, 0xe336a7, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<LazySpawnEggItem<DrabbleBeeEntity>> DRABBLE_BEE_EGG = REGISTRATE.item("drabble_bee_spawn_egg", (b) -> new LazySpawnEggItem<>(DRABBLE_BEE, 0x4bc1d1, 0xe33e14, b)).model((ctx, prov) -> prov.withExistingParent(ctx.getName(), new ResourceLocation("item/template_spawn_egg"))).register();

  public static RegistryEntry<EntityType<HoneyCombEntity>> HONEY_COMB_PROJECTILE = REGISTRATE.<HoneyCombEntity>entity("honey_comb_projectile", HoneyCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<BombEntity>> BOMB_PROJECTILE = REGISTRATE.<BombEntity>entity("bomb_projectile", BombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<FumbleCombEntity>> FUMBLE_COMB_PROJECTILE = REGISTRATE.<FumbleCombEntity>entity("fumble_comb_entity", FumbleCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<StumbleCombEntity>> STUMBLE_COMB_PROJECTILE = REGISTRATE.<StumbleCombEntity>entity("stumble_comb_entity", StumbleCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<CrumbleCombEntity>> CRUMBLE_COMB_PROJECTILE = REGISTRATE.<CrumbleCombEntity>entity("crumble_comb_entity", CrumbleCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<DrumbleCombEntity>> DRUMBLE_COMB_PROJECTILE = REGISTRATE.<DrumbleCombEntity>entity("drumble_comb_entity", DrumbleCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<TumbleCombEntity>> TUMBLE_COMB_PROJECTILE = REGISTRATE.<TumbleCombEntity>entity("tumble_comb_entity", TumbleCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<ThimbleCombEntity>> THIMBLE_COMB_PROJECTILE = REGISTRATE.<ThimbleCombEntity>entity("thimble_comb_entity", ThimbleCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<JumbleCombEntity>> JUMBLE_COMB_PROJECTILE = REGISTRATE.<JumbleCombEntity>entity("jumble_comb_entity", JumbleCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<GenericCombEntity>> GENERIC_COMB_PROJECTILE = REGISTRATE.<GenericCombEntity>entity("generic_comb_entity", GenericCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<BucketEntity>> BUCKET_PROJECTILE = REGISTRATE.<BucketEntity>entity("bucket_entity", BucketEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static RegistryEntry<EntityType<BoogerCombEntity>> BOOGER_COMB_PROJECTILE = REGISTRATE.<BoogerCombEntity>entity("booger_comb_entity", BoogerCombEntity::new, MobCategory.MISC)
      .properties(o -> o.sized(1.0f, 1.0f).noSummon())
      .register();

  public static void load() {
  }
}
