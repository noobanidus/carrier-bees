package noobanidus.mods.carrierbees.effects;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.level.Explosion;

public class ExplosiveEffect extends InstantenousMobEffect implements IBeeEffect {
  public ExplosiveEffect() {
    super(MobEffectCategory.HARMFUL, 0xeb4e10);
  }

  @Override
  public void applyEffectTick(LivingEntity entity, int amplifier) {
    if (entity instanceof Player) {
      Player player = (Player) entity;
      player.level.explode(player, DamageSource.explosion(player), null, player.getX(), player.getY(), player.getZ(), 2.0F, false, Explosion.BlockInteraction.BREAK);
    }
  }
}
