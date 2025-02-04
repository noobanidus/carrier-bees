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
public class FumbleCombEntity extends HoneyCombEntity {
  private static ItemStack FUMBLE_COMB = ItemStack.EMPTY;

  public FumbleCombEntity(EntityType<? extends FumbleCombEntity> type, Level world) {
    super(type, world);
  }

  public FumbleCombEntity(LivingEntity parent, double accelX, double accelY, double accelZ, Level world) {
    super(ModEntities.FUMBLE_COMB_PROJECTILE.get(), parent, accelX, accelY, accelZ, world);
  }

  @Override
  public ItemStack getItem() {
    if (FUMBLE_COMB.isEmpty()) {
      FUMBLE_COMB = new ItemStack(ModItems.FUMBLECOMB.get());
    }
    return FUMBLE_COMB;
  }

  @Override
  public MobEffectInstance getInstance() {
    return new MobEffectInstance(ModEffects.FUMBLE.get(), 20 * 10);
  }
}
