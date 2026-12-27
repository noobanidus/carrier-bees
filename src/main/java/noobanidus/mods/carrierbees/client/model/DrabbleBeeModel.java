package noobanidus.mods.carrierbees.client.model;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.ModelUtils;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import noobanidus.mods.carrierbees.entities.DrabbleBeeEntity;

public class DrabbleBeeModel extends BodyModel<DrabbleBeeEntity> {
  private final ModelPart rightWing;
  private final ModelPart leftWing;
  private final ModelPart frontLegs;
  private final ModelPart middleLegs;
  private final ModelPart backLegs;
  private final ModelPart stinger;
  private final ModelPart leftAntenna;
  private final ModelPart rightAntenna;
  private float rollAmount;

  public DrabbleBeeModel(ModelPart root) {
    super(false, 24.0F, 0.0F);
    this.body = root.getChild("body");
    ModelPart torso = this.body.getChild("torso");
    this.stinger = torso.getChild("stinger");
    this.leftAntenna = torso.getChild("left_antenna");
    this.rightAntenna = torso.getChild("right_antenna");
    this.rightWing = this.body.getChild("right_wing");
    this.leftWing = this.body.getChild("left_wing");
    this.frontLegs = this.body.getChild("front_legs");
    this.middleLegs = this.body.getChild("middle_legs");
    this.backLegs = this.body.getChild("back_legs");
  }

  public static LayerDefinition createBodyLayer() {
    MeshDefinition mesh = new MeshDefinition();
    CubeDeformation wing = new CubeDeformation(0.001F);
    PartDefinition body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 19.0F, 0.0F));

    PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0)
        .addBox(-3.5F, -4.0F, -5.0F, 7.0F, 7.0F, 10.0F), PartPose.ZERO);
    torso.addOrReplaceChild("stinger", CubeListBuilder.create().texOffs(26, 7)
        .addBox(0.0F, -1.0F, 5.0F, 0.0F, 1.0F, 2.0F), PartPose.ZERO);
    torso.addOrReplaceChild("left_antenna", CubeListBuilder.create().texOffs(2, 0)
        .addBox(1.5F, -2.0F, -3.0F, 1.0F, 2.0F, 3.0F), PartPose.offset(0.0F, -2.0F, -5.0F));
    torso.addOrReplaceChild("right_antenna", CubeListBuilder.create().texOffs(2, 3)
        .addBox(-2.5F, -2.0F, -3.0F, 1.0F, 2.0F, 3.0F), PartPose.offset(0.0F, -2.0F, -5.0F));

    body.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(0, 18)
        .addBox(-9.0F, 0.0F, 0.0F, 9.0F, 0.0F, 6.0F, wing), PartPose.offsetAndRotation(-1.5F, -4.0F, -3.0F, 0.0F, -0.2618F, 0.0F));
    body.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 18).mirror()
        .addBox(0.0F, 0.0F, 0.0F, 9.0F, 0.0F, 6.0F, wing), PartPose.offsetAndRotation(1.5F, -4.0F, -3.0F, 0.0F, 0.2618F, 0.0F));

    body.addOrReplaceChild("front_legs", CubeListBuilder.create().texOffs(26, 1)
        .addBox(-5.0F, 0.0F, 0.0F, 7.0F, 2.0F, 0.0F), PartPose.offset(1.5F, 3.0F, -2.0F));
    body.addOrReplaceChild("middle_legs", CubeListBuilder.create().texOffs(26, 3)
        .addBox(-5.0F, 0.0F, 0.0F, 7.0F, 2.0F, 0.0F), PartPose.offset(1.5F, 3.0F, 0.0F));
    body.addOrReplaceChild("back_legs", CubeListBuilder.create().texOffs(26, 5)
        .addBox(-5.0F, 0.0F, 0.0F, 7.0F, 2.0F, 0.0F), PartPose.offset(1.5F, 3.0F, 2.0F));

    body.addOrReplaceChild("hat", CubeListBuilder.create()
        .texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F)
        .texOffs(44, 0).addBox(-2.0F, -3.0F, 0.1F, 4.0F, 2.0F, 4.0F)
        .texOffs(40, 6).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 1.0F, 6.0F), PartPose.offset(0.0F, -4.0F, -5.0F));
    return LayerDefinition.create(mesh, 64, 64);
  }

  @Override
  public void prepareMobModel(DrabbleBeeEntity entity, float limbSwing, float limbSwingAmount, float partialTicks) {
    super.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTicks);
    this.rollAmount = entity.getRollAmount(partialTicks);
    this.stinger.visible = false;
  }

  @Override
  public void setupAnim(DrabbleBeeEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    this.rightWing.xRot = 0.0F;
    this.leftAntenna.xRot = 0.0F;
    this.rightAntenna.xRot = 0.0F;
    this.body.xRot = 0.0F;
    this.body.yRot = 0.0F;
    this.body.zRot = 0.0F;
    this.body.y = 19.0F;
    if (entity.onGround() && entity.getDeltaMovement().lengthSqr() < 1.0E-7D) {
      this.rightWing.yRot = -0.2618F;
      this.rightWing.zRot = 0.0F;
      this.leftWing.xRot = 0.0F;
      this.leftWing.yRot = 0.2618F;
      this.leftWing.zRot = 0.0F;
      this.frontLegs.xRot = 0.0F;
      this.middleLegs.xRot = 0.0F;
      this.backLegs.xRot = 0.0F;
    } else {
      this.rightWing.yRot = 0.0F;
      this.rightWing.zRot = Mth.cos(ageInTicks * 2.1F) * (float) Math.PI * 0.15F;
      this.leftWing.xRot = this.rightWing.xRot;
      this.leftWing.yRot = this.rightWing.yRot;
      this.leftWing.zRot = -this.rightWing.zRot;
      float bob = Mth.cos(ageInTicks * 0.18F);
      this.body.xRot = 0.1F + bob * (float) Math.PI * 0.025F;
      this.leftAntenna.xRot = bob * (float) Math.PI * 0.03F;
      this.rightAntenna.xRot = bob * (float) Math.PI * 0.03F;
      this.frontLegs.xRot = -bob * (float) Math.PI * 0.1F + (float) Math.PI / 8F;
      this.middleLegs.xRot = (float) Math.PI / 4F;
      this.backLegs.xRot = -bob * (float) Math.PI * 0.05F + (float) Math.PI / 4F;
      this.body.y = 19.0F - bob * 0.9F;
    }

    if (this.rollAmount > 0.0F) {
      this.body.xRot = ModelUtils.rotlerpRad(this.body.xRot, 3.0915928F, this.rollAmount);
    }
  }

  @Override
  protected Iterable<ModelPart> headParts() {
    return ImmutableList.of();
  }

  @Override
  protected Iterable<ModelPart> bodyParts() {
    return ImmutableList.of(this.body);
  }
}
