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
public class TumbleCombEntity extends HoneyCombEntity {
  private static ItemStack TUMBLE_COMB = ItemStack.EMPTY;

  public TumbleCombEntity(EntityType<? extends TumbleCombEntity> type, Level world) {
    super(type, world);
  }

  public TumbleCombEntity(LivingEntity parent, double accelX, double accelY, double accelZ, Level world) {
    super(ModEntities.TUMBLE_COMB_PROJECTILE.get(), parent, accelX, accelY, accelZ, world);
  }

  @Override
  public ItemStack getItem() {
    if (TUMBLE_COMB.isEmpty()) {
      TUMBLE_COMB = new ItemStack(ModItems.TUMBLECOMB.get());
    }
    return TUMBLE_COMB;
  }

  @Override
  public MobEffectInstance getInstance() {
    return new MobEffectInstance(ModEffects.TUMBLE.get(), 30);
  }
}
