package noobanidus.mods.carrierbees.client.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.model.AgeableModel;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import noobanidus.mods.carrierbees.client.model.BodyModel;
import noobanidus.mods.carrierbees.client.model.CarrierBeeModel;
import noobanidus.mods.carrierbees.entities.AppleBeeEntity;

@SuppressWarnings("deprecation")
@OnlyIn(Dist.CLIENT)
public class BeeHeldItemLayer<T extends Animal, M extends BodyModel<T>> extends RenderLayer<T, M> {
  public BeeHeldItemLayer(RenderLayerParent<T, M> bee) {
    super(bee);
  }

  @Override
  public void render(PoseStack matrixStack, MultiBufferSource buffer, int light, T entity, float pLimbSwing, float pLimbSwingAmount, float pPartialTicks, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
    ItemStack itemstack = entity.getMainHandItem();
    if (itemstack.isEmpty()) {
      itemstack = entity.getOffhandItem();
    }
    if (!itemstack.isEmpty()) {
      boolean block = itemstack.getItem() instanceof BlockItem;
      matrixStack.pushPose();
      if (this.getParentModel().young) {
        matrixStack.translate(0.0D, 0.75D, 0.0D);
        matrixStack.scale(0.5F, 0.5F, 0.5F);
      }

      BodyModel<T> m = getParentModel();
      matrixStack.pushPose();
      matrixStack.translate(0, block ? 1.57 : 1.5, block ? 0.15 : 0.05);
      matrixStack.translate(0, -m.body.xRot * 0.5f, 0);
      matrixStack.mulPose(Vector3f.XN.rotationDegrees(block ? 180f : 90f));
      matrixStack.mulPose(new Quaternion(m.body.xRot * 1f, m.body.yRot * 1f, m.body.zRot * 1f, false));
      matrixStack.scale(0.5f, 0.5f, 0.5f);
      Minecraft.getInstance().getItemInHandRenderer().renderItem(entity, itemstack, ItemTransforms.TransformType.FIXED, true, matrixStack, buffer, light);
      matrixStack.popPose();
      matrixStack.popPose();
    }
  }
}
