package noobanidus.mods.carrierbees;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import noobanidus.mods.carrierbees.commands.BeeSummonCommand;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.init.*;
import noobanidus.mods.carrierbees.setup.CommonSetup;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("carrierbees")
public class CarrierBees {
  public static final Logger LOG = LogManager.getLogger();
  public static final String MODID = "carrierbees";

  public static ResourceLocation rl (String path) {
    return ResourceLocation.fromNamespaceAndPath(MODID, path);
  }
/*
  public static CreativeModeTab GROUP = new CreativeModeTab(MODID) {
    @Override
    public ItemStack makeIcon() {
      return new ItemStack(Blocks.HONEYCOMB_BLOCK);
    }
  };*/

  public CarrierBees(ModContainer container, IEventBus modBus) {
    container.registerConfig(ModConfig.Type.COMMON, ConfigManager.COMMON_CONFIG);

    modBus.addListener(CommonSetup::setup);
    modBus.addListener(CommonSetup::onAttribute);
    modBus.addListener(ConfigManager::configReloaded);
    NeoForge.EVENT_BUS.addListener(this::onCommands);

    ModEntities.register(modBus);
    ModSounds.register(modBus);
    ModItems.register(modBus);
    ModEffects.register(modBus);
    ModBlocks.register(modBus);
    ModBlockEntities.register(modBus);
    ModParticles.register(modBus);
  }

  private void onCommands(RegisterCommandsEvent event) {
    BeeSummonCommand.register(event.getDispatcher());
  }
}
