package noobanidus.mods.carrierbees.client.model;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.ModelUtils;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import noobanidus.mods.carrierbees.entities.GenericBeeEntity;

public class GenericBeeModel extends BodyModel<GenericBeeEntity> {
  private final ModelPart rightAntenna;
  private final ModelPart leftAntenna;
  private final ModelPart stinger;
  private final ModelPart rightWing;
  private final ModelPart leftWing;
  private final ModelPart frontLegs;
  private final ModelPart middleLegs;
  private final ModelPart backLegs;
  private final ModelPart teeth;
  private final ModelPart tutu_up;
  private final ModelPart tutu_down;
  private final ModelPart tutu_east;
  private final ModelPart tutu_west;
  private final ModelPart cap;
  private float bodyPitch;

  public GenericBeeModel(ModelPart root) {
    this.body = root.getChild("bone").getChild("body");
    this.rightAntenna = this.body.getChild("rightAntenna");
    this.leftAntenna = this.body.getChild("leftAntenna");
    this.stinger = this.body.getChild("stinger");
    this.rightWing = this.body.getChild("rightWing");
    this.leftWing = this.body.getChild("leftWing");
    this.frontLegs = this.body.getChild("frontLegs");
    this.middleLegs = this.body.getChild("middleLegs");
    this.backLegs = this.body.getChild("backLegs");
    this.teeth = this.body.getChild("teeth");
    this.tutu_up = this.body.getChild("tutu_up");
    this.tutu_down = this.body.getChild("tutu_down");
    this.tutu_east = this.body.getChild("tutu_east");
    this.tutu_west = this.body.getChild("tutu_west");
    this.cap = this.body.getChild("cap");
  }

  public static LayerDefinition createBodyLayer() {
    MeshDefinition meshDefinition = new MeshDefinition();
    PartDefinition root = meshDefinition.getRoot();
    PartDefinition bone = root.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0f, 0.0f, 0.0f));
    PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
        .addBox(-3.5f, -4.0f, -5.0f, 7.0f, 7.0f, 10.0f), PartPose.offset(0.5f, 19.0f, 0.0f));

    PartDefinition rightAntenna = body.addOrReplaceChild("rightAntenna", CubeListBuilder.create().texOffs(2, 3)
        .addBox(-2.0f, -9.0f, -8.0f, 1.0f, 2.0f, 3.0f), PartPose.offset(-0.5f, 5.0f, 0.0f));

    PartDefinition leftAntenna = body.addOrReplaceChild("leftAntenna", CubeListBuilder.create().texOffs(2, 0)
        .addBox(2.0f, -9.0f, -8.0f, 1.0f, 2.0f, 3.0f), PartPose.offset(-0.5f, 5.0f, 0.0f));

    PartDefinition stinger = body.addOrReplaceChild("stinger", CubeListBuilder.create().texOffs(26, 7)
        .addBox(0.0f, 0.0f, 4.0f, 0.0f, 1.0f, 2.0f), PartPose.offset(0.0f, -1.0f, 1.0f));

    PartDefinition rightWing = body.addOrReplaceChild("rightWing", CubeListBuilder.create().texOffs(0, 18)
        .addBox(-9.0f, 0.0f, 0.0f, 9.0f, 0.0f, 6.0f), PartPose.offset(-1.5f, -4.0f, -3.0f));

    PartDefinition leftWing = body.addOrReplaceChild("leftWing", CubeListBuilder.create().texOffs(9, 24)
        .addBox(0.0f, 0.0f, 0.0f, 9.0f, 0.0f, 6.0f), PartPose.offset(1.5f, -4.0f, -3.0f));

    PartDefinition frontLegs = body.addOrReplaceChild("frontLegs", CubeListBuilder.create().texOffs(26, 1)
        .addBox(-5.0f, 0.0f, 0.0f, 7.0f, 2.0f, 0.0f), PartPose.offset(1.5f, 3.0f, -2.0f));

    PartDefinition middleLegs = body.addOrReplaceChild("middleLegs", CubeListBuilder.create().texOffs(26, 3)
        .addBox(-5.0f, 0.0f, 0.0f, 7.0f, 2.0f, 0.0f), PartPose.offset(1.5f, 3.0f, 0.0f));

    PartDefinition backLegs = body.addOrReplaceChild("backLegs", CubeListBuilder.create().texOffs(26, 5)
        .addBox(-5.0f, 0.0f, 0.0f, 7.0f, 2.0f, 0.0f), PartPose.offset(1.5f, 3.0f, 2.0f));

    PartDefinition teeth = body.addOrReplaceChild("teeth", CubeListBuilder.create().texOffs(59, 1)
        .addBox(0.75f, -3.25f, -5.25f, 1.0f, 1.0f, 1.0f)
        .addBox(0.75f, -2.75f, -5.25f, 1.0f, 1.0f, 1.0f).texOffs(57, 0)
        .addBox(-0.75f, -3.25f, -5.25f, 1.0f, 2.0f, 1.0f), PartPose.offset(-0.5f, 5.0f, 0.0f));

    PartDefinition tutu_up = body.addOrReplaceChild("tutu_up", CubeListBuilder.create().texOffs(42, 3)
        .addBox(-3.5f, -0.75f, -4.25f, 7.0f, 0.0f, 4.0f), PartPose.offsetAndRotation(0.0f, -4.75f, 5.0f, 0.3491f, 0f, 0f));
    PartDefinition tutu_down = body.addOrReplaceChild("tutu_down", CubeListBuilder.create().texOffs(42, 7)
        .addBox(-3.5f, 0.75f, -4.25f, 7.0f, 0.0f, 4.0f), PartPose.offsetAndRotation(0.0f, 3.75f, 5.0f, -0.3491f, 0f, 0f));
    PartDefinition tutu_east = body.addOrReplaceChild("tutu_east", CubeListBuilder.create().texOffs(48, 11)
        .addBox(-0.5f, -3.5f, -4.25f, 0.0f, 7.0f, 4.0f), PartPose.offsetAndRotation(-4.5f, -0.5f, 5.0f, 0.0f, -0.3491f, 0.0f));
    PartDefinition tutu_west = body.addOrReplaceChild("tutu_west", CubeListBuilder.create().texOffs(56, 11)
        .addBox(0.75f, -3.5f, -4.25f, 0.0f, 7.0f, 4.0f), PartPose.offsetAndRotation(4.25f, -0.5f, 5.0f, 0.0f, 0.3491f, 0.0f));

    PartDefinition cap = body.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(50, 22)
        .addBox(-1.5f, 0.0f, -2.25f, 3.0f, 1.0f, 4.0f)
        .texOffs(52, 27)
        .addBox(-1.5f, -1.0f, -1.25f, 3.0f, 1.0f, 3.0f), PartPose.offsetAndRotation(0.0f, -5.0f, -4.0f, 0.0f, -0.2618f, 0.0f));
    return LayerDefinition.create(meshDefinition, 64, 64);
  }

  @Override
  public void prepareMobModel(GenericBeeEntity entity, float limbSwing, float limbSwingAmount, float partialTicks) {
    super.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTicks);
    this.bodyPitch = entity.getRollAmount(partialTicks);
    this.stinger.visible = true;
  }


  @Override
  public void setupAnim(GenericBeeEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    this.rightWing.xRot = 0.0F;
    this.leftAntenna.xRot = 0.0F;
    this.rightAntenna.xRot = 0.0F;
    this.body.xRot = 0.0F;
    this.body.y = 19.0F;
    boolean onGround = entity.onGround() && entity.getDeltaMovement().lengthSqr() < 1.0E-7D;
    float v1;
    if (onGround) {
      this.rightWing.yRot = -0.2618F;
      this.rightWing.zRot = 0.0F;
      this.leftWing.xRot = 0.0F;
      this.leftWing.yRot = 0.2618F;
      this.leftWing.zRot = 0.0F;
      this.frontLegs.xRot = 0.0F;
      this.middleLegs.xRot = 0.0F;
      this.backLegs.xRot = 0.0F;
    } else {
      v1 = ageInTicks * 2.1F;
      this.rightWing.yRot = 0.0F;
      this.rightWing.zRot = Mth.cos(v1) * 3.1415927F * 0.15F;
      this.leftWing.xRot = this.rightWing.xRot;
      this.leftWing.yRot = this.rightWing.yRot;
      this.leftWing.zRot = -this.rightWing.zRot;
      this.frontLegs.xRot = 0.7853982F;
      this.middleLegs.xRot = 0.7853982F;
      this.backLegs.xRot = 0.7853982F;
      this.body.xRot = 0.0F;
      this.body.yRot = 0.0F;
      this.body.zRot = 0.0F;
      this.cap.yRot = -0.2618f;
    }

    if (!entity.isAngry()) {
      this.body.xRot = 0.0F;
      this.body.yRot = 0.0F;
      this.body.zRot = 0.0F;
      this.cap.yRot = -2.9671F;
      if (!onGround) {
        float f1 = Mth.cos(ageInTicks * 0.18F);
        this.body.xRot = 0.1F + f1 * (float) Math.PI * 0.025F;
        this.leftAntenna.xRot = f1 * (float) Math.PI * 0.03F;
        this.rightAntenna.xRot = f1 * (float) Math.PI * 0.03F;
        this.frontLegs.xRot = -f1 * (float) Math.PI * 0.1F + ((float) Math.PI / 8F);
        this.backLegs.xRot = -f1 * (float) Math.PI * 0.05F + ((float) Math.PI / 4F);
        this.body.y = 19.0F - Mth.cos(ageInTicks * 0.18F) * 0.9F;
      }
    }

    if (this.bodyPitch > 0.0F) {
      this.body.xRot = ModelUtils.rotlerpRad(this.body.xRot, 3.0915928F, this.bodyPitch);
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

  public void setRotationAngle(ModelPart modelRenderer, float x, float y, float z) {
    modelRenderer.xRot = x;
    modelRenderer.yRot = y;
    modelRenderer.zRot = z;
  }
}