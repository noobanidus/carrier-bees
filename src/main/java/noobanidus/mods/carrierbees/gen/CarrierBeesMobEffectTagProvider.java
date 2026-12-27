package noobanidus.mods.carrierbees.gen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.CarrierBeesTags;

import java.util.concurrent.CompletableFuture;

public class CarrierBeesMobEffectTagProvider extends TagsProvider<MobEffect> {
  public CarrierBeesMobEffectTagProvider(PackOutput p_256012_, CompletableFuture<HolderLookup.Provider> p_256617_, @org.jetbrains.annotations.Nullable ExistingFileHelper existingFileHelper) {
    super(p_256012_, Registries.MOB_EFFECT, p_256617_, CarrierBees.MODID, existingFileHelper);
  }

  protected void addTags(HolderLookup.Provider p_256206_) {
    this.tag(CarrierBeesTags.MobEffects.EFFECT_PERSISTS);
    this.tag(CarrierBeesTags.MobEffects.SUPPRESS_PARTICLES);
  }
}
