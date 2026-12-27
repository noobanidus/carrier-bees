package noobanidus.mods.carrierbees.init;


import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import noobanidus.mods.carrierbees.CarrierBees;

import java.util.Collection;


public class ModItems {
  private static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(CarrierBees.MODID);

  public static final DeferredHolder<Item, Item> FUMBLECOMB = REGISTER.register("fumblecomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.FUMBLE, 20 * 10), 1.0f).fast().nutrition(3).saturationModifier(1.5f).build()).rarity(Rarity.UNCOMMON)));

/*  public static RegistryEntry<Item> FUMBLECOMB = REGISTRATE.item("fumblecomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.FUMBLE.get(), 20 * 10), 1.0f)
          .fast().nutrition(3).saturationMod(1.5f).build()).rarity(Rarity.UNCOMMON))
      .register();*/

  // Bombycomb
  public static final DeferredHolder<Item, Item> BOMBYCOMB = REGISTER.register("bombycomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.EXPLOSIVE, 1), 1.0f).fast().nutrition(8).saturationModifier(0.9f).build()).rarity(Rarity.EPIC)));

/*  public static RegistryEntry<Item> BOMBYCOMB = REGISTRATE.item("bombycomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.EXPLOSIVE.get(), 1), 1.0f)
          .fast().nutrition(8).saturationMod(0.9f).build()).rarity(Rarity.EPIC))
      .register();*/

  // Stumblecomb
  public static final DeferredHolder<Item, Item> STUMBLECOMB = REGISTER.register("stumblecomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.STUMBLE, 20 * 10), 1.0f).fast().nutrition(3).saturationModifier(1.5f).build()).rarity(Rarity.UNCOMMON)));

/*  public static RegistryEntry<Item> STUMBLECOMB = REGISTRATE.item("stumblecomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.STUMBLE.get(), 20 * 10), 1.0f)
          .fast().nutrition(3).saturationMod(1.5f).build()).rarity(Rarity.UNCOMMON))
      .register();*/

  // Crumblecomb
  public static final DeferredHolder<Item, Item> CRUMBLECOMB = REGISTER.register("crumblecomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.CRUMBLE, 20 * 10), 1.0f).fast().nutrition(3).saturationModifier(1.5f).build()).rarity(Rarity.UNCOMMON)));

/*  public static RegistryEntry<Item> CRUMBLECOMB = REGISTRATE.item("crumblecomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.CRUMBLE.get(), 20 * 10), 1.0f)
          .fast().nutrition(3).saturationMod(1.5f).build()).rarity(Rarity.UNCOMMON))
      .register();*/

  // Drumblecomb
  public static final DeferredHolder<Item, Item> DRUMBLECOMB = REGISTER.register("drumblecomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.DRUMBLE, 20 * 10), 1.0f).fast().nutrition(3).saturationModifier(1.5f).build()).rarity(Rarity.UNCOMMON)));

/*  public static RegistryEntry<Item> DRUMBLECOMB = REGISTRATE.item("drumblecomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.DRUMBLE.get(), 20 * 10), 1.0f)
          .fast().nutrition(3).saturationMod(1.5f).build()).rarity(Rarity.UNCOMMON))
      .register();*/

  // Tumblecomb
  public static final DeferredHolder<Item, Item> TUMBLECOMB = REGISTER.register("tumblecomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.TUMBLE, 20 * 10), 1.0f).fast().nutrition(18).saturationModifier(1.5f).build()).rarity(Rarity.UNCOMMON)));

/*  public static RegistryEntry<Item> TUMBLECOMB = REGISTRATE.item("tumblecomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.TUMBLE.get(), 20 * 10), 1.0f)
          .fast().nutrition(18).saturationMod(1.5f).build()).rarity(Rarity.UNCOMMON))
      .register();*/

  // Thimblecomb
  public static final DeferredHolder<Item, Item> THIMBLECOMB = REGISTER.register("thimblecomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.THIMBLE, 20 * 10), 1.0f).fast().nutrition(3).saturationModifier(1.5f).build()).rarity(Rarity.UNCOMMON)));

/*  public static RegistryEntry<Item> THIMBLECOMB = REGISTRATE.item("thimblecomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.THIMBLE.get(), 20 * 10), 1.0f)
          .fast().nutrition(3).saturationMod(1.5f).build()).rarity(Rarity.UNCOMMON))
      .register();*/

  // Jumblecomb
  public static final DeferredHolder<Item, Item> JUMBLECOMB = REGISTER.register("jumblecomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.JUMBLE, 20 * 10), 1.0f).fast().nutrition(3).saturationModifier(1.5f).build()).rarity(Rarity.UNCOMMON)));

/*  public static RegistryEntry<Item> JUMBLECOMB = REGISTRATE.item("jumblecomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.JUMBLE.get(), 20 * 10), 1.0f)
          .fast().nutrition(3).saturationMod(1.5f).build()).rarity(Rarity.UNCOMMON))
      .register();*/

  // Genericcomb
  public static final DeferredHolder<Item, Item> GENERICCOMB = REGISTER.register("genericcomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.GENERIC, 20 * 10), 1.0f).fast().nutrition(3).saturationModifier(1.5f).build()).rarity(Rarity.UNCOMMON)));

/*  public static RegistryEntry<Item> GENERICCOMB = REGISTRATE.item("genericcomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.GENERIC.get(), 20 * 10), 1.0f)
          .fast().nutrition(3).saturationMod(1.5f).build()).rarity(Rarity.UNCOMMON))
      .register();*/

  // Boogercomb
  public static final DeferredHolder<Item, Item> BOOGERCOMB = REGISTER.register("boogercomb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().fast().nutrition(1).saturationModifier(0.5f).build()).rarity(Rarity.COMMON)));

/*  public static RegistryEntry<Item> BOOGERCOMB = REGISTRATE.item("boogercomb", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().fast().nutrition(1).saturationMod(0.5f).build())
          .rarity(Rarity.COMMON))
      .register();*/

/*  public static RegistryEntry<Item> ROYAL_JELLY = REGISTRATE.item("royal_jelly", Item::new)
      .properties(o -> o.food(new FoodProperties.Builder().fast().nutrition(20).saturationMod(20).alwaysEat().build())
          .rarity(Rarity.EPIC))
      .recipe((ctx, p) -> {
        ShapedRecipeBuilder.shaped(ctx::getEntry, 1)
            .pattern("FBS")
            .pattern("CHD")
            .pattern("TJL")
            .define('F', FUMBLECOMB.get())
            .define('B', BOMBYCOMB.get())
            .define('S', STUMBLECOMB.get())
            .define('C', CRUMBLECOMB.get())
            .define('D', DRUMBLECOMB.get())
            .define('T', TUMBLECOMB.get())
            .define('H', Items.HONEYCOMB)
            .define('L', THIMBLECOMB.get())
            .define('J', JUMBLECOMB.get())
            .unlockedBy("something", RegistrateRecipeProvider.hasItem(Items.HONEYCOMB))
            .save(p, CarrierBees.rl("royal_jelly"));
      })
      .register();*/

  public static final DeferredHolder<Item, DeferredSpawnEggItem> CARRIER_BEE_EGG = REGISTER.register("carrier_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.CARRIER_BEE, 0xedc343, 0x43241b, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> BOMBLE_BEE_EGG = REGISTER.register("bomble_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.BOMBLE_BEE, 0xedc343, 0xf94d38, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> FUMBLE_BEE_EGG = REGISTER.register("fumble_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.FUMBLE_BEE, 0xedc343, 0x6eae08, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> STUMBLE_BEE_EGG = REGISTER.register("stumble_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.STUMBLE_BEE, 0xd01adb, 0xcf97b5, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> CRUMBLE_BEE_EGG = REGISTER.register("crumble_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.CRUMBLE_BEE, 0xeecf98, 0xa0814a, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> DRUMBLE_BEE_EGG = REGISTER.register("drumble_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.DRUMBLE_BEE, 0xd8d2c0, 0x640000, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> TUMBLE_BEE_EGG = REGISTER.register("tumble_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.TUMBLE_BEE, 0xb974c2, 0x212373, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> THIMBLE_BEE_EGG = REGISTER.register("thimble_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.THIMBLE_BEE, 0x2f363f, 0xd7d8d0, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> JUMBLE_BEE_EGG = REGISTER.register("jumble_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.JUMBLE_BEE, 0xff00de, 0x510042, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> GENERIC_BEE_EGG = REGISTER.register("generic_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.GENERIC_BEE, 0xc8ff00, 0x160a82, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> BOOGER_BEE_EGG = REGISTER.register("booger_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.BOOGER_BEE, 0xc7b086, 0xe5b660, new Item.Properties()));
  public static final DeferredHolder<Item, DeferredSpawnEggItem> DRABBLE_BEE_EGG = REGISTER.register("drabble_bee_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.DRABBLE_BEE, 0x4bc1d1, 0xe33e14, new Item.Properties()));

  public static Collection<DeferredHolder<Item, ? extends Item>> getEntries() {
    return REGISTER.getEntries();
  }

  public static void register (IEventBus bus) {
    REGISTER.register(bus);
  }
}
