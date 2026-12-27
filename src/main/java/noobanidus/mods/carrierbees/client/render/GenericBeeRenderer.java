package noobanidus.mods.carrierbees.client.render;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.client.layers.BeeHeldItemLayer;
import noobanidus.mods.carrierbees.client.model.GenericBeeModel;
import noobanidus.mods.carrierbees.entities.GenericBeeEntity;
import noobanidus.mods.carrierbees.setup.ClientSetup;

public class GenericBeeRenderer extends MobRenderer<GenericBeeEntity, GenericBeeModel> {
  public static final ResourceLocation GENERIC = CarrierBees.rl("textures/entity/genericbee.png");
  public static final ResourceLocation GENERIC_ANGRY = CarrierBees.rl("textures/entity/genericbee_angry.png");

  public GenericBeeRenderer(EntityRendererProvider.Context context) {
    // TODO: Bakity bake bake
    super(context, new GenericBeeModel(context.bakeLayer(ClientSetup.GENERIC_BEE_LAYER)), 0.4F);
    this.addLayer(new BeeHeldItemLayer<>(this));
  }

  public ResourceLocation getTextureLocation(GenericBeeEntity pEntity) {
    if (pEntity.isAngry()) {
      return GENERIC_ANGRY;
    }
    return GENERIC;
  }
}
