package noobanidus.mods.carrierbees.setup;


import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.entities.*;
import noobanidus.mods.carrierbees.init.ModEntities;

@EventBusSubscriber(modid = CarrierBees.MODID, bus = EventBusSubscriber.Bus.MOD)
public class CommonSetup {
  public static void onAttribute(EntityAttributeCreationEvent event) {
    AttributeSupplier.Builder attr = AdvancedBee.createAttributes();
    event.put(ModEntities.BOMBLE_BEE.get(), attr.build());
    event.put(ModEntities.FUMBLE_BEE.get(), attr.build());
    event.put(ModEntities.CARRIER_BEE.get(), attr.build());
    event.put(ModEntities.STUMBLE_BEE.get(), attr.build());
    event.put(ModEntities.CRUMBLE_BEE.get(), attr.build());
    event.put(ModEntities.DRUMBLE_BEE.get(), attr.build());
    event.put(ModEntities.TUMBLE_BEE.get(), attr.build());
    event.put(ModEntities.THIMBLE_BEE.get(), ThimbleBeeEntity.createAttributes().build());
    event.put(ModEntities.JUMBLE_BEE.get(), JumbleBeeEntity.createAttributes().build());
    event.put(ModEntities.GENERIC_BEE.get(), attr.build());
    event.put(ModEntities.BOOGER_BEE.get(), BoogerBeeEntity.createAttributes().build());
  }
}
