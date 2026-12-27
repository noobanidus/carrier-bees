package noobanidus.mods.carrierbees.effects;

import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class InstantExplosiveEffect extends InstantenousMobEffect implements IBeeEffect {
  public InstantExplosiveEffect() {
    super(MobEffectCategory.HARMFUL, 0xeb4e10);
  }

  @Override
  public boolean applyEffectTick(LivingEntity entity, int amplifier) {
    if (entity instanceof Player player && !player.level().isClientSide()) {
      player.level().explode(player, player.damageSources().explosion(player, player), null, player.getX(), player.getY(), player.getZ(), 2.0F, false, Level.ExplosionInteraction.TNT);
    }
    return true;
  }
}
