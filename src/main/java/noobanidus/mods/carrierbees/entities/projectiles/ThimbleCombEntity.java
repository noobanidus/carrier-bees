package noobanidus.mods.carrierbees.entities.projectiles;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.AppleBeeEntity;
import noobanidus.mods.carrierbees.entities.IAppleBee;
import noobanidus.mods.carrierbees.init.ModEntities;
import noobanidus.mods.carrierbees.init.ModItems;
import noobanidus.mods.carrierbees.init.ModSounds;

import java.util.List;
import java.util.stream.Collectors;

@OnlyIn(
    value = Dist.CLIENT,
    _interface = ItemSupplier.class
)
public class ThimbleCombEntity extends HoneyCombEntity {
  private static ItemStack THIMBLE_COMB = ItemStack.EMPTY;

  public ThimbleCombEntity(EntityType<? extends ThimbleCombEntity> type, Level world) {
    super(type, world);
  }

  public ThimbleCombEntity(LivingEntity parent, double accelX, double accelY, double accelZ, Level world) {
    super(ModEntities.THIMBLE_COMB_PROJECTILE.get(), parent, accelX, accelY, accelZ, world);
  }

  @Override
  public ItemStack getItem() {
    if (THIMBLE_COMB.isEmpty()) {
      THIMBLE_COMB = new ItemStack(ModItems.THIMBLECOMB.get());
    }
    return THIMBLE_COMB;
  }

  @Override
  protected void onHit(HitResult ray) {
    HitResult.Type raytraceresult$type = ray.getType();
    if (raytraceresult$type == HitResult.Type.ENTITY) {
      this.onHitEntity((EntityHitResult) ray);
    } else if (raytraceresult$type == HitResult.Type.BLOCK) {
      this.onHitBlock((BlockHitResult) ray);
    }
    if (!level.isClientSide()) {
      if (ray.getType() == HitResult.Type.ENTITY) {
        EntityHitResult ray2 = (EntityHitResult) ray;
        Entity entity = ray2.getEntity();
        Entity shootingEntity = this.getOwner();
        if ((entity != this || entity != shootingEntity) && entity instanceof LivingEntity && !(entity instanceof IAppleBee) && !(entity instanceof Bee)) {
          LivingEntity living = (LivingEntity) ray2.getEntity();
          DamageSource source;
          if (shootingEntity instanceof LivingEntity) {
            source = DamageSource.mobAttack((LivingEntity) shootingEntity).setMagic();
          } else {
            source = DamageSource.MAGIC;
          }
          living.hurt(source, ConfigManager.getHoneycombDamage(shootingEntity));
          BlockState state = entity.level.getBlockState(entity.blockPosition());
          VoxelShape shape = state.getShape(entity.level, entity.blockPosition());
          if (shape.isEmpty() || !(shape.bounds().getYsize() < 1)) {
            entity.level.setBlockAndUpdate(entity.blockPosition().above(), Blocks.COBWEB.defaultBlockState());
          }
          double val = ConfigManager.getHoneycombSize();
          List<LivingEntity> list = this.level.getEntities(living, this.getBoundingBox().inflate(val, val, val)).stream().filter(o -> o instanceof LivingEntity).map(o -> (LivingEntity) o).collect(Collectors.toList());
          level.addParticle(ParticleTypes.FALLING_HONEY, living.getX(), living.getY(), living.getZ(), 0, 0, 0);
          level.playSound(null, this.blockPosition(), ModSounds.SPLOOSH.get(), SoundSource.HOSTILE, 1f, 0.5f);
          for (LivingEntity l : list) {
            if (l == shootingEntity || l instanceof AppleBeeEntity || l instanceof Bee) {
              continue;
            }
            state = entity.level.getBlockState(entity.blockPosition());
            shape = state.getShape(entity.level, entity.blockPosition());
            if (shape.isEmpty() || !(shape.bounds().getYsize() < 1)) {
              entity.level.setBlockAndUpdate(entity.blockPosition().above(), Blocks.COBWEB.defaultBlockState());
            }
            l.hurt(source, ConfigManager.getHoneycombDamage(shootingEntity));
            level.addParticle(ParticleTypes.FALLING_HONEY, l.getX(), l.getY(), l.getZ(), 0, 0, 0);
          }
        }
      }
    }
    if (!level.isClientSide) {
      this.remove();
    }
  }

  @Override
  public MobEffectInstance getInstance() {
    return null;
  }
}
