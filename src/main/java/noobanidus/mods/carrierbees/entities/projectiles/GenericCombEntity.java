package noobanidus.mods.carrierbees.entities.projectiles;

import net.minecraft.entity.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import noobanidus.mods.carrierbees.entities.BoogerBeeEntity;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.init.ModItems;
import noobanidus.mods.carrierbees.init.ModParticles;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.projectile.ItemSupplier;

@OnlyIn(
    value = Dist.CLIENT,
    _interface = ItemSupplier.class
)
public class GenericCombEntity extends HoneyCombEntity {
  private static ItemStack GENERIC_COMB = ItemStack.EMPTY;

  public GenericCombEntity(EntityType<? extends GenericCombEntity> type, Level world) {
    super(type, world);
  }

  public GenericCombEntity(LivingEntity parent, double accelX, double accelY, double accelZ, Level world) {
    super(ModEntities.GENERIC_COMB_PROJECTILE.get(), parent, accelX, accelY, accelZ, world);
  }

  @Override
  public ItemStack getItem() {
    if (GENERIC_COMB.isEmpty()) {
      GENERIC_COMB = new ItemStack(ModItems.BOOGERCOMB.get());
    }
    return GENERIC_COMB;
  }

  @Override
  public MobEffectInstance getInstance() {
    return null;
  }

  @Override
  protected ParticleOptions getTrailParticle() {
    return ModParticles.FALLING_BOOGER.get();
  }

  @Override
  protected void onHit(HitResult ray) {
    if (!level.isClientSide) {
      BlockPos position;
      if (ray.getType() == HitResult.Type.ENTITY) {
        position = ((EntityHitResult) ray).getEntity().blockPosition();
      } else if (ray.getType() == HitResult.Type.BLOCK) {
        position = ((BlockHitResult) ray).getBlockPos();
      } else {
        return;
      }

      int counter = 15;
      while (!level.isEmptyBlock(position) && counter > 0) {
        counter--;
        double x = position.getX() + (random.nextDouble() - 0.5d) * 3;
        double y = position.getY() + (random.nextDouble() - 0.5d) * 3;
        double z = position.getZ() + (random.nextDouble() - 0.5d) * 3;
        position = new BlockPos(x, y, z);
      }

      if (!level.isEmptyBlock(position)) {
        return;
      }

      Entity bee = ModEntities.BOOGER_BEE.get().spawn((ServerLevel) level, null, null, position, MobSpawnType.COMMAND, true, false);
      Entity parent = getOwner();
      if (bee != null && parent != null) {
        for (MobEffectInstance instance : ((LivingEntity)parent).getActiveEffects()) {
          MobEffectInstance copy = new MobEffectInstance(instance.getEffect(), instance.getDuration(), instance.getAmplifier(), instance.isAmbient(), instance.isVisible());
          ((LivingEntity)bee).addEffect(copy);
        }
      }

      level.addParticle(ModParticles.FALLING_BOOGER.get(), position.getX(), position.getY(), position.getZ(), 0, 0, 0);
      this.remove();
    }
  }
}
