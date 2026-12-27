package noobanidus.mods.carrierbees.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.BeeRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;


import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.client.layers.BeeHeldItemLayer;
import noobanidus.mods.carrierbees.client.model.CarrierBeeModel;
import noobanidus.mods.carrierbees.client.model.GenericBeeModel;
import noobanidus.mods.carrierbees.entities.*;

public class CarrierBeeRenderer extends MobRenderer<AdvancedBee, CarrierBeeModel<AdvancedBee>> {
  private static final ResourceLocation SKIN = CarrierBees.rl("textures/entity/carrier_bee.png");
  private static final ResourceLocation ANGRY_SKIN = CarrierBees.rl("textures/entity/carrier_bee_angry.png");
  private static final ResourceLocation FUMBLE_SKIN = CarrierBees.rl("textures/entity/fumblebee.png");
  private static final ResourceLocation FUMBLE_ANGRY_SKIN = CarrierBees.rl("textures/entity/fumblebee_angry.png");
  private static final ResourceLocation BOMBLE_SKIN = CarrierBees.rl("textures/entity/bomblebee.png");
  private static final ResourceLocation BOMBLE_SKIN_ANGRY = CarrierBees.rl("textures/entity/bomblebee_angry.png");
  private static final ResourceLocation STUMBLE_SKIN = CarrierBees.rl("textures/entity/stumblebee.png");
  private static final ResourceLocation STUMBLE_SKIN_ANGRY = CarrierBees.rl("textures/entity/stumblebee_angry.png");
  private static final ResourceLocation CRUMBLE_SKIN = CarrierBees.rl("textures/entity/crumblebee.png");
  private static final ResourceLocation CRUMBLE_SKIN_ANGRY = CarrierBees.rl("textures/entity/crumblebee_angry.png");
  private static final ResourceLocation DRUMBLE_SKIN = CarrierBees.rl("textures/entity/drumblebee.png");
  private static final ResourceLocation DRUMBLE_SKIN_ANGRY = CarrierBees.rl("textures/entity/drumblebee_angry.png");
  private static final ResourceLocation TUMBLE_SKIN = CarrierBees.rl("textures/entity/tumblebee.png");
  private static final ResourceLocation TUMBLE_SKIN_ANGRY = CarrierBees.rl("textures/entity/tumblebee_angry.png");
  private static final ResourceLocation THIMBLE_SKIN = CarrierBees.rl("textures/entity/thimblebee.png");
  private static final ResourceLocation THIMBLE_SKIN_ANGRY = CarrierBees.rl("textures/entity/thimblebee_angry.png");
  private static final ResourceLocation JUMBLE_SKIN = CarrierBees.rl("textures/entity/jumblebee.png");
  private static final ResourceLocation JUMBLE_SKIN_ANGRY = CarrierBees.rl("textures/entity/jumblebee_angry.png");
  private static final ResourceLocation BOOGER_SKIN = CarrierBees.rl("textures/entity/boogerbee.png");
  private static final ResourceLocation BOOGER_SKIN_ANGRY = CarrierBees.rl("textures/entity/boogerbee_angry.png");

  public CarrierBeeRenderer(EntityRendererProvider.Context context) {
    // TODO: Bakity bake bake
    super(context, new CarrierBeeModel<>(context.bakeLayer(ModelLayers.BEE)), 0.4F);
    this.addLayer(new BeeHeldItemLayer<>(this));
  }

  @Override
  public void render(AdvancedBee pEntity, float pEntityYaw, float pPartialTicks, PoseStack stack, MultiBufferSource pBuffer, int pPackedLight) {
    stack.pushPose();
    float scale = 1.5f;
    if (pEntity instanceof BombleBeeEntity) {
      scale = 1.9f;
    } else if (pEntity instanceof CrumbleBeeEntity) {
      scale = 2.1f;
    } else if (pEntity instanceof DrumbleBeeEntity) {
      scale = 3.5f;
    } else if (pEntity instanceof TumbleBeeEntity) {
      scale = 1.1f;
    } else if (pEntity instanceof ThimbleBeeEntity || pEntity instanceof BoogerBeeEntity) {
      scale = 0.6f;
    } else if (pEntity instanceof GenericBeeEntity) {
      scale = 1.1f;
    }
    stack.scale(scale, scale, scale);
    super.render(pEntity, pEntityYaw, pPartialTicks, stack, pBuffer, pPackedLight);
    stack.popPose();
  }

  @Override
  public ResourceLocation getTextureLocation(AdvancedBee bee) {
    if (bee instanceof FumbleBeeEntity) {
      if (bee.isAngry()) {
        return FUMBLE_ANGRY_SKIN;
      }
      return FUMBLE_SKIN;
    }
    if (bee instanceof BombleBeeEntity) {
      if (bee.isAngry()) {
        return BOMBLE_SKIN_ANGRY;
      }
      return BOMBLE_SKIN;
    }
    if (bee instanceof StumbleBeeEntity) {
      if (bee.isAngry()) {
        return STUMBLE_SKIN_ANGRY;
      }
      return STUMBLE_SKIN;
    }
    if (bee instanceof CrumbleBeeEntity) {
      if (bee.isAngry()) {
        return CRUMBLE_SKIN_ANGRY;
      }
      return CRUMBLE_SKIN;
    }
    if (bee instanceof DrumbleBeeEntity) {
      if (bee.isAngry()) {
        return DRUMBLE_SKIN_ANGRY;
      }
      return DRUMBLE_SKIN;
    }
    if (bee instanceof TumbleBeeEntity) {
      if (bee.isAngry()) {
        return TUMBLE_SKIN_ANGRY;
      }
      return TUMBLE_SKIN;
    }
    if (bee instanceof ThimbleBeeEntity) {
      if (bee.isAngry()) {
        return THIMBLE_SKIN_ANGRY;
      }
      return THIMBLE_SKIN;
    }
    if (bee instanceof JumbleBeeEntity) {
      if (bee.isAngry()) {
        return JUMBLE_SKIN_ANGRY;
      }
      return JUMBLE_SKIN;
    }
    if (bee instanceof BoogerBeeEntity) {
      if (bee.isAngry()) {
        return BOOGER_SKIN_ANGRY;
      }
      return BOOGER_SKIN;
    }
    if (bee.isAngry()) {
      return ANGRY_SKIN;
    }
    return SKIN;
  }
}
