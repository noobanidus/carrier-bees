package noobanidus.mods.carrierbees.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import noobanidus.mods.carrierbees.CarrierBees;

public class ModCreativeTabs {
  private static final DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CarrierBees.MODID);

  public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CARRIER_BEES = REGISTER.register("carrierbees", () -> CreativeModeTab.builder()
      .title(Component.translatable("itemGroup.carrierbees"))
      .icon(() -> new ItemStack(Blocks.HONEYCOMB_BLOCK))
      .displayItems((parameters, output) -> ModItems.getEntries().forEach(item -> output.accept(item.get())))
      .build());

  public static void register(IEventBus bus) {
    REGISTER.register(bus);
  }
}
