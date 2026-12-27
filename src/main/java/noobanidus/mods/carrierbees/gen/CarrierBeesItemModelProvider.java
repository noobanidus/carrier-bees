package noobanidus.mods.carrierbees.gen;

import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.init.ModItems;

public class CarrierBeesItemModelProvider extends ItemModelProvider {
  public CarrierBeesItemModelProvider(PackOutput output, ExistingFileHelper helper) {
    super(output, CarrierBees.MODID, helper);
  }

  @Override
  protected void registerModels() {
    for (DeferredHolder<Item, ? extends Item> item : ModItems.getEntries()) {
      if (item.get() instanceof SpawnEggItem) {
        withExistingParent(item.getId().getPath(), mcLoc("item/template_spawn_egg"));
      } else {
        basicItem(item.get());
      }
    }
  }
}
