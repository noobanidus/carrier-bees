package noobanidus.mods.carrierbees;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;

public class CarrierBeesTags {
  public static class MobEffects {
    public static final TagKey<MobEffect> EFFECT_PERSISTS = modTag("effect_persists");
    public static final TagKey<MobEffect> SUPPRESS_PARTICLES = modTag("suppress_particles");

    static TagKey<MobEffect> modTag(String name) {
      return TagKey.create(Registries.MOB_EFFECT, CarrierBees.rl(name));
    }
  }

  public static class Items {
    public static final TagKey<Item> CRUMBLE_BLACKLIST = modTag("crumble_blacklist");
    public static final TagKey<Item> FUMBLE_BLACKLIST = modTag("fumble_blacklist");

    static TagKey<Item> modTag(String name) {
      return TagKey.create(Registries.ITEM, CarrierBees.rl(name));
    }
  }
}
