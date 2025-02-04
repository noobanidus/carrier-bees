package noobanidus.mods.carrierbees.entities;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.registries.ForgeRegistries;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.projectiles.HoneyCombEntity;
import noobanidus.mods.carrierbees.util.EffectBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CarrierBeeEntity extends AppleBeeEntity {
  private List<EffectBuilder> effects = new ArrayList<>();

  public CarrierBeeEntity(EntityType<? extends CarrierBeeEntity> type, Level world) {
    super(type, world);
  }

  @Override
  protected void registerGoals() {
    super.registerGoals();
    if (ConfigManager.getHoneycombDamage(this) > 0) {
      this.goalSelector.addGoal(1, new CarrierBeeEntity.HoneycombProjectileAttackGoal(this));
    }
  }

  @Override
  public void addAdditionalSaveData(CompoundTag tag) {
    super.addAdditionalSaveData(tag);
    if (!effects.isEmpty()) {
      ListTag list = new ListTag();
      list.addAll(effects.stream().map(EffectBuilder::asTag).collect(Collectors.toList()));
      tag.put("effects", list);
    }
  }

  @Override
  public void readAdditionalSaveData(CompoundTag tag) {
    super.readAdditionalSaveData(tag);
    effects.clear();
    if (tag.contains("effects", Constants.NBT.TAG_LIST)) {
      ListTag listEffects = tag.getList("effects", Constants.NBT.TAG_COMPOUND);
      for (int i = 0; i < listEffects.size(); i++) {
        CompoundTag thisTag = listEffects.getCompound(i);
        if (thisTag.contains("d", Constants.NBT.TAG_INT) && thisTag.contains("n", Constants.NBT.TAG_STRING) && thisTag.contains("a", Constants.NBT.TAG_INT)) {
          ResourceLocation rl = new ResourceLocation(thisTag.getString("n"));
          MobEffect e = ForgeRegistries.POTIONS.getValue(rl);
          if (e == null) {
            CarrierBees.LOG.error("Invalid effect name: '" + rl.toString() + "', full tag: " + thisTag.toString());
          } else {
            int dur = thisTag.getInt("d");
            int amp = thisTag.getInt("a");
            effects.add(new EffectBuilder(e, dur, amp));
          }
        } else {
          CarrierBees.LOG.error("Invalid effect tag: " + thisTag.toString());
        }
      }
    }
  }

  static class HoneycombProjectileAttackGoal extends Goal {
    private final CarrierBeeEntity parentEntity;
    public int attackTimer;

    public HoneycombProjectileAttackGoal(CarrierBeeEntity bee) {
      this.parentEntity = bee;
    }

    @Override
    public boolean canUse() {
      return this.parentEntity.getTarget() != null && this.parentEntity.isAngry();
    }

    @Override
    public boolean canContinueToUse() {
      return this.parentEntity.isAngry();
    }

    @Override
    public void start() {
      this.attackTimer = 0;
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
      if (livingentity.distanceToSqr(this.parentEntity) < 400D && this.parentEntity.canSee(livingentity)) {
        Level world = this.parentEntity.level;
        ++this.attackTimer;
        if (this.attackTimer == 20) {
          double d2 = livingentity.getX() - this.parentEntity.getX();
          double d3 = livingentity.getY(0.5D) - (0.5D + this.parentEntity.getY(0.5D));
          double d4 = livingentity.getZ() - this.parentEntity.getZ();
          HoneyCombEntity honeycomb = new HoneyCombEntity(this.parentEntity, d2, d3, d4, world);
          honeycomb.setPos(this.parentEntity.getX(), this.parentEntity.getY(0.5D) + 0.5D, honeycomb.getZ());
          world.addFreshEntity(honeycomb);
          this.attackTimer = -40;
        }
      } else if (this.attackTimer > 0) {
        --this.attackTimer;
      }
    }
  }
}
