package noobanidus.mods.carrierbees.client.model;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.ModelUtils;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import noobanidus.mods.carrierbees.entities.AdvancedBee;

public class CarrierBeeModel<T extends AdvancedBee> extends BodyModel<T> {
  private final ModelPart bone;
  private final ModelPart rightWing;
  private final ModelPart leftWing;
  private final ModelPart frontLeg;
  private final ModelPart midLeg;
  private final ModelPart backLeg;
  private final ModelPart stinger;
  private final ModelPart leftAntenna;
  private final ModelPart rightAntenna;
  private float rollAmount;
  private float bodyPitch;

  public CarrierBeeModel(ModelPart root) {
    super(false, 24.0F, 0.0F);
    this.bone = root.getChild("bone");
    this.body = this.bone;
    ModelPart modelpart = this.bone.getChild("body");
    this.stinger = modelpart.getChild("stinger");
    this.leftAntenna = modelpart.getChild("left_antenna");
    this.rightAntenna = modelpart.getChild("right_antenna");
    this.rightWing = this.bone.getChild("right_wing");
    this.leftWing = this.bone.getChild("left_wing");
    this.frontLeg = this.bone.getChild("front_legs");
    this.midLeg = this.bone.getChild("middle_legs");
    this.backLeg = this.bone.getChild("back_legs");
  }

  @Override
  public void prepareMobModel(T entity, float limbSwing, float limbSwingAmount, float partialTicks) {
    super.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTicks);
    this.bodyPitch = entity.getRollAmount(partialTicks);
    this.stinger.visible = true;
  }

  @Override
  public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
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
      this.frontLeg.xRot = 0.0F;
      this.midLeg.xRot = 0.0F;
      this.backLeg.xRot = 0.0F;
    } else {
      v1 = ageInTicks * 2.1F;
      this.rightWing.yRot = 0.0F;
      this.rightWing.zRot = Mth.cos(v1) * 3.1415927F * 0.15F;
      this.leftWing.xRot = this.rightWing.xRot;
      this.leftWing.yRot = this.rightWing.yRot;
      this.leftWing.zRot = -this.rightWing.zRot;
      this.frontLeg.xRot = 0.7853982F;
      this.midLeg.xRot = 0.7853982F;
      this.backLeg.xRot = 0.7853982F;
      this.body.xRot = 0.0F;
      this.body.yRot = 0.0F;
      this.body.zRot = 0.0F;
    }

    if (!entity.isAngry()) {
      this.body.xRot = 0.0F;
      this.body.yRot = 0.0F;
      this.body.zRot = 0.0F;
      if (!onGround) {
        float f1 = Mth.cos(ageInTicks * 0.18F);
        this.body.xRot = 0.1F + f1 * (float) Math.PI * 0.025F;
        this.leftAntenna.xRot = f1 * (float) Math.PI * 0.03F;
        this.rightAntenna.xRot = f1 * (float) Math.PI * 0.03F;
        this.frontLeg.xRot = -f1 * (float) Math.PI * 0.1F + ((float) Math.PI / 8F);
        this.backLeg.xRot = -f1 * (float) Math.PI * 0.05F + ((float) Math.PI / 4F);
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
}
