package noobanidus.mods.carrierbees.entities;

import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.EventHooks;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.projectiles.ThimbleCombEntity;
import noobanidus.mods.carrierbees.init.ModEntities;

import javax.annotation.Nullable;

public class ThimbleBeeEntity extends AdvancedBee {
  public ThimbleBeeEntity(EntityType<? extends ThimbleBeeEntity> type, Level world) {
    super(type, world);
  }

  @Override
  protected void registerGoals() {
    super.registerGoals();
    if (ConfigManager.getHoneycombDamage(this) > 0) {
      this.goalSelector.addGoal(1, new ThimbleBeeEntity.HoneycombProjectileAttackGoal(this));
    }
  }

  public static AttributeSupplier.Builder createAttributes() {
    return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 4.0D).add(Attributes.FLYING_SPEED, 0.4)
        .add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.ATTACK_DAMAGE, 4.0D).add(Attributes.FOLLOW_RANGE, 128.0D);
  }

  @Nullable
  @Override
  public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData data) {
    if (ConfigManager.getAdditionalThimblebees() && !(data instanceof ThimbleGroupData)) {
      data = new ThimbleGroupData();
      int count = this.random.nextInt(3);
      for (int i = 0; i < count; i++) {
        ThimbleBeeEntity bee = ModEntities.THIMBLE_BEE.get().create(level.getLevel());
        if (bee != null) {
          bee.moveTo(this.getX(), this.getY(), this.getZ(), this.random.nextFloat() * 360.0F, 0.0F);
          EventHooks.finalizeMobSpawn(bee, level, difficulty, reason, data);
          level.addFreshEntity(bee);
        }
      }
    }
    return super.finalizeSpawn(level, difficulty, reason, data);
  }

  private static class ThimbleGroupData extends AgeableMob.AgeableMobGroupData {
    private ThimbleGroupData() {
      super(false);
    }
  }

  static class HoneycombProjectileAttackGoal extends Goal {
    private final ThimbleBeeEntity parentEntity;
    public int attackTimer;

    public HoneycombProjectileAttackGoal(ThimbleBeeEntity bee) {
      this.parentEntity = bee;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
      return true;
    }

    @Override
    public boolean canUse() {
      return this.parentEntity.getTarget() != null && this.parentEntity.isAngry();
    }

    @Override
    public void start() {
      this.attackTimer = 0;
    }

    @Override
    public boolean canContinueToUse() {
      return this.parentEntity.isAngry();
    }

    @Override
    public void stop() {
      this.parentEntity.setTarget(null);
      this.parentEntity.setAggressive(false);
      this.parentEntity.getNavigation().stop();
    }

    @Override
    public void tick() {
      LivingEntity livingentity = this.parentEntity.getTarget();
      if (livingentity == null) {
        return;
      }
      if (livingentity.distanceToSqr(this.parentEntity) < 400D && this.parentEntity.hasLineOfSight(livingentity)) {
        Level world = this.parentEntity.level();
        ++this.attackTimer;
        if (this.attackTimer == 20) {
          double d2 = livingentity.getX() - this.parentEntity.getX();
          double d3 = livingentity.getY(0.5D) - (0.5D + this.parentEntity.getY(0.5D));
          double d4 = livingentity.getZ() - this.parentEntity.getZ();
          ThimbleCombEntity honeycomb = new ThimbleCombEntity(this.parentEntity, new Vec3(d2, d3, d4), world);
          honeycomb.setPos(this.parentEntity.getX(), this.parentEntity.getY(0.5D) + 0.2D, honeycomb.getZ());
          world.addFreshEntity(honeycomb);
          this.attackTimer = -40;
        }
      } else if (this.attackTimer > 0) {
        --this.attackTimer;
      }
    }
  }
}
