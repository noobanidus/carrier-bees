package noobanidus.mods.carrierbees.client.render;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.client.layers.BeeHeldItemLayer;
import noobanidus.mods.carrierbees.client.model.DrabbleBeeModel;
import noobanidus.mods.carrierbees.entities.DrabbleBeeEntity;
import noobanidus.mods.carrierbees.setup.ClientSetup;

public class DrabbleBeeRenderer extends MobRenderer<DrabbleBeeEntity, DrabbleBeeModel> {
  public static final ResourceLocation DRABBLE = CarrierBees.rl("textures/entity/drabblebee.png");

  public DrabbleBeeRenderer(EntityRendererProvider.Context context) {
    super(context, new DrabbleBeeModel(context.bakeLayer(ClientSetup.DRABBLE_BEE_LAYER)), 0.4F);
    this.addLayer(new BeeHeldItemLayer<>(this));
  }

  @Override
  public ResourceLocation getTextureLocation(DrabbleBeeEntity entity) {
    return DRABBLE;
  }
}
