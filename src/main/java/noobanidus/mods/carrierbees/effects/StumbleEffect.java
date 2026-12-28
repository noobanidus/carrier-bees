package noobanidus.mods.carrierbees.effects;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;

public class StumbleEffect extends SimpleEffect {
  public StumbleEffect() {
    super(MobEffectCategory.HARMFUL, 0x5ae8ff);
  }

  @Override
  public boolean shouldApplyEffectTickThisTick(int p_295329_, int p_295167_) {
    return true;
  }

  @Override
  public boolean applyEffectTick(LivingEntity entity, int amplifier) {
    if (entity instanceof Player player) {
      if (player.getForcedPose() != Pose.SWIMMING) {
        player.setForcedPose(Pose.SWIMMING);
      }
    }
    return true;
  }

  @Override
  public boolean onEffectRemoved(LivingEntity entity, int amplifier) {
    if (entity instanceof Player player) {
      if (player.getForcedPose() == Pose.SWIMMING) {
        player.setForcedPose(null);
      }
    }
    return super.onEffectRemoved(entity, amplifier);
  }
}
