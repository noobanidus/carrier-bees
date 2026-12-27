package noobanidus.mods.carrierbees.setup;


import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.client.model.DrabbleBeeModel;
import noobanidus.mods.carrierbees.client.model.GenericBeeModel;
import noobanidus.mods.carrierbees.client.particle.BoogerParticle;
import noobanidus.mods.carrierbees.client.render.CarrierBeeRenderer;
import noobanidus.mods.carrierbees.client.render.DrabbleBeeRenderer;
import noobanidus.mods.carrierbees.client.render.GenericBeeRenderer;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.init.ModParticles;

@EventBusSubscriber(modid = CarrierBees.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class ClientSetup {
  @SubscribeEvent
  public static void onParticle(RegisterParticleProvidersEvent event) {
    event.registerSpriteSet(ModParticles.DRIPPING_BOOGER.get(), BoogerParticle.DrippingBoogerFactory::new);
    event.registerSpriteSet(ModParticles.LANDING_BOOGER.get(), BoogerParticle.LandingBoogerFactory::new);
    event.registerSpriteSet(ModParticles.FALLING_BOOGER.get(), BoogerParticle.FallingBoogerFactory::new);
  }

  @SubscribeEvent
  public static void onRenderer(EntityRenderersEvent.RegisterRenderers event) {
    event.registerEntityRenderer(ModEntities.CARRIER_BEE.get(), CarrierBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.FUMBLE_BEE.get(), CarrierBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.BOMBLE_BEE.get(), CarrierBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.STUMBLE_BEE.get(), CarrierBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.CRUMBLE_BEE.get(), CarrierBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.DRUMBLE_BEE.get(), CarrierBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.TUMBLE_BEE.get(), CarrierBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.THIMBLE_BEE.get(), CarrierBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.JUMBLE_BEE.get(), CarrierBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.BOOGER_BEE.get(), CarrierBeeRenderer::new);

    event.registerEntityRenderer(ModEntities.GENERIC_BEE.get(), GenericBeeRenderer::new);
    event.registerEntityRenderer(ModEntities.DRABBLE_BEE.get(), DrabbleBeeRenderer::new);

    // TODO: Projectiles
    event.registerEntityRenderer(ModEntities.HONEY_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.FUMBLE_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.BOMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.STUMBLE_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.CRUMBLE_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.DRUMBLE_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.TUMBLE_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.THIMBLE_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.JUMBLE_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.BOOGER_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.GENERIC_COMB_PROJECTILE.get(), ThrownItemRenderer::new);
    event.registerEntityRenderer(ModEntities.BUCKET_PROJECTILE.get(), ThrownItemRenderer::new);
  }

  @SubscribeEvent
  public static void onLayerDefinition(EntityRenderersEvent.RegisterLayerDefinitions event) {
   event.registerLayerDefinition(GENERIC_BEE_LAYER, GenericBeeModel::createBodyLayer);
   event.registerLayerDefinition(DRABBLE_BEE_LAYER, DrabbleBeeModel::createBodyLayer);
  }

  public static final ModelLayerLocation GENERIC_BEE_LAYER = new ModelLayerLocation(CarrierBees.rl("generic_bee"), "main");
  public static final ModelLayerLocation DRABBLE_BEE_LAYER = new ModelLayerLocation(CarrierBees.rl("drabble_bee"), "main");
}
