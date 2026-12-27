package noobanidus.mods.carrierbees.entities.projectiles;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;


import noobanidus.mods.carrierbees.init.ModEffects;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.init.ModItems;

public class DrumbleCombEntity extends HoneyCombEntity {
  private static ItemStack DRUMBLE_COMB = ItemStack.EMPTY;

  public DrumbleCombEntity(EntityType<? extends DrumbleCombEntity> type, Level world) {
    super(type, world);
  }

  public DrumbleCombEntity(LivingEntity parent, Vec3 movement, Level world) {
    super(ModEntities.DRUMBLE_COMB_PROJECTILE.get(), parent, movement, world);
  }

  @Override
  public ItemStack getItem() {
    if (DRUMBLE_COMB.isEmpty()) {
      DRUMBLE_COMB = new ItemStack(ModItems.DRUMBLECOMB.get());
    }
    return DRUMBLE_COMB;
  }

  @Override
  public MobEffectInstance getInstance() {
    return new MobEffectInstance(ModEffects.DRUMBLE, 20 * 10);
  }
}
