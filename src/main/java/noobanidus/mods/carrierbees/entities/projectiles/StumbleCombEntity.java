package noobanidus.mods.carrierbees.entities.projectiles;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import noobanidus.mods.carrierbees.init.ModEffects;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.init.ModItems;

@OnlyIn(
    value = Dist.CLIENT,
    _interface = ItemSupplier.class
)
public class StumbleCombEntity extends HoneyCombEntity {
  private static ItemStack STUMBLE_COMB = ItemStack.EMPTY;

  public StumbleCombEntity(EntityType<? extends StumbleCombEntity> type, Level world) {
    super(type, world);
  }

  public StumbleCombEntity(LivingEntity parent, double accelX, double accelY, double accelZ, Level world) {
    super(ModEntities.STUMBLE_COMB_PROJECTILE.get(), parent, accelX, accelY, accelZ, world);
  }

  @Override
  public ItemStack getItem() {
    if (STUMBLE_COMB.isEmpty()) {
      STUMBLE_COMB = new ItemStack(ModItems.STUMBLECOMB.get());
    }
    return STUMBLE_COMB;
  }

  @Override
  public MobEffectInstance getInstance() {
    return new MobEffectInstance(ModEffects.STUMBLE.get(), 20 * 10);
  }
}
