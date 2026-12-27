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

public class CrumbleCombEntity extends HoneyCombEntity {
  private static ItemStack CRUMBLE_COMB = ItemStack.EMPTY;

  public CrumbleCombEntity(EntityType<? extends CrumbleCombEntity> type, Level world) {
    super(type, world);
  }

  public CrumbleCombEntity(LivingEntity parent, Vec3 movement, Level world) {
    super(ModEntities.CRUMBLE_COMB_PROJECTILE.get(), parent, movement, world);
  }

  @Override
  public ItemStack getItem() {
    if (CRUMBLE_COMB.isEmpty()) {
      CRUMBLE_COMB = new ItemStack(ModItems.CRUMBLECOMB.get());
    }
    return CRUMBLE_COMB;
  }

  @Override
  public MobEffectInstance getInstance() {
    return new MobEffectInstance(ModEffects.CRUMBLE, 20 * 10);
  }
}
