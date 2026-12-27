package noobanidus.mods.carrierbees.gen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.CarrierBeesTags;
import noobanidus.mods.carrierbees.init.ModBlocks;
import noobanidus.mods.carrierbees.init.ModEffects;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.init.ModItems;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;

public class CarrierBeesLanguageProvider extends LanguageProvider {
  public CarrierBeesLanguageProvider(PackOutput output) {
    super(output, CarrierBees.MODID, "en_us");
  }

  @Override
  protected void addTranslations() {
    add("itemGroup.carrierbees", "Carrier Bees");
    add("subtitles.carrierbees.sploosh", "Sploosh!");
    add("subtitles.carrierbees.crumbled", "Item crumbled");

    add("subtitles.carrierbees.genericbee.dies", "Generic Bee dies!");
    add("subtitles.carrierbees.genericbee.hurt", "Generic Bee hurts!");
    add("subtitles.carrierbees.genericbee.ambient", "Generic Bee whinges!");
    add("subtitles.carrierbees.boogerbee.death", "Booger Bee dies!");
    add("subtitles.carrierbees.boogerbee.hurt", "Booger Bee hurts!");
    add("subtitles.carrierbees.boogerbee.ambient", "Booger Bee whinges!");

    // Generic bee loops

    add("carrierbees.advancements.collection.title", "Wax Included");
    add("carrierbees.advancements.collection.description", "Collect one of every honeycomb type.");
    add("carrierbees.advancements.root.title", "Carried Away");
    add("carrierbees.advancements.root.title.desc", "No bath-houses included, sorry.");

    addBlock(ModBlocks.CRAWL, getDescription(ModBlocks.CRAWL));
    addEffect(ModEffects.CRUMBLE, getDescription(ModEffects.CRUMBLE));
    addEffect(ModEffects.DRUMBLE, getDescription(ModEffects.DRUMBLE));
    addEffect(ModEffects.EXPLOSIVE, getDescription(ModEffects.EXPLOSIVE));
    addEffect(ModEffects.FUMBLE, getDescription(ModEffects.FUMBLE));
    addEffect(ModEffects.GENERIC, getDescription(ModEffects.GENERIC));
    addEffect(ModEffects.JUMBLE, getDescription(ModEffects.JUMBLE));
    addEffect(ModEffects.STUMBLE, getDescription(ModEffects.STUMBLE));
    addEffect(ModEffects.THIMBLE, getDescription(ModEffects.THIMBLE));
    addEffect(ModEffects.TUMBLE, getDescription(ModEffects.TUMBLE));

    ModItems.getEntries().forEach(item -> addItem(item, getDescription(item)));
    ModEntities.getEntries().forEach(entity -> addEntityType(entity, getDescription(entity)));

    add(CarrierBeesTags.MobEffects.EFFECT_PERSISTS, "Effects Persist Through Death");
    add(CarrierBeesTags.Items.CRUMBLE_BLACKLIST, "Crumble Blacklist");
    add(CarrierBeesTags.Items.FUMBLE_BLACKLIST, "Fumble Blacklist");
    add(CarrierBeesTags.MobEffects.SUPPRESS_PARTICLES, "Particles Suppressed");

  }

  private String getDescription(DeferredHolder<?, ?> holder) {
    return Arrays.stream(holder.getKey().location().getPath().toLowerCase(Locale.ROOT).split("_")).map(StringUtils::capitalize).collect(Collectors.joining(" "));
  }
}
