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

public class JumbleCombEntity extends HoneyCombEntity {
  private static ItemStack JUMBLE_COMB = ItemStack.EMPTY;

  public JumbleCombEntity(EntityType<? extends JumbleCombEntity> type, Level world) {
    super(type, world);
  }

  public JumbleCombEntity(LivingEntity parent, Vec3 movement, Level world) {
    super(ModEntities.JUMBLE_COMB_PROJECTILE.get(), parent, movement, world);
  }

  @Override
  public ItemStack getItem() {
    if (JUMBLE_COMB.isEmpty()) {
      JUMBLE_COMB = new ItemStack(ModItems.JUMBLECOMB.get());
    }
    return JUMBLE_COMB;
  }

  @Override
  public MobEffectInstance getInstance() {
    return new MobEffectInstance(ModEffects.JUMBLE, 20 * 5);
  }
}
