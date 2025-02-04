package noobanidus.mods.carrierbees.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.client.model.BeehemothModel;
import noobanidus.mods.carrierbees.entities.BeehemothEntity;

@OnlyIn(Dist.CLIENT)
public class BeehemothRenderer extends MobRenderer<BeehemothEntity, BeehemothModel> {
  private static final ResourceLocation SKIN = new ResourceLocation(CarrierBees.MODID, "textures/entity/beehemoth.png");

  public BeehemothRenderer(EntityRenderDispatcher bee) {
    super(bee, new BeehemothModel(), 0.4F);
  }

  @Override
  public void render(BeehemothEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack stack, MultiBufferSource pBuffer, int pPackedLight) {
    stack.pushPose();
    float scale = 1.6f;
    stack.scale(scale, scale, scale);
    super.render(pEntity, pEntityYaw, pPartialTicks, stack, pBuffer, pPackedLight);
    stack.popPose();
  }

  @Override
  public ResourceLocation getTextureLocation(BeehemothEntity bee) {
    return SKIN;
  }
}
