package noobanidus.mods.carrierbees.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.minecraft.world.entity.Entity;


import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.entities.BoogerBeeEntity;
import noobanidus.mods.carrierbees.entities.projectiles.ThimbleCombEntity;

import java.nio.file.Path;
import java.util.List;
import java.util.Random;

public class ConfigManager {
  private static Random rand = new Random();
  private static final ModConfigSpec.Builder COMMON_BUILDER = new ModConfigSpec.Builder();

  public static ModConfigSpec COMMON_CONFIG;

  private static ModConfigSpec.BooleanValue IMPROVE_AI;
  private static ModConfigSpec.DoubleValue HONEYCOMB_DAMAGE;
  private static ModConfigSpec.DoubleValue EXPLOSION_DAMAGE;
  private static ModConfigSpec.DoubleValue EXPLOSION_SIZE;
  private static ModConfigSpec.IntValue HONEYCOMB_SLOW;
  private static ModConfigSpec.BooleanValue ALWAYS_ANGRY;
  private static ModConfigSpec.DoubleValue HONEYCOMB_SIZE;
  private static ModConfigSpec.BooleanValue STING_KILLS;
  private static ModConfigSpec.IntValue DAMAGE_AMOUNT;
  private static ModConfigSpec.DoubleValue DAMAGE_CHANCE;
  private static ModConfigSpec.BooleanValue NICE_MODE;
  private static ModConfigSpec.IntValue FUMBLE_CHANCE;
  private static ModConfigSpec.IntValue DRUMBLE_CHANCE;
  private static ModConfigSpec.DoubleValue DRABBLEBEE_CHANCE;
  private static ModConfigSpec.IntValue AI_HEIGHT;
  private static ModConfigSpec.BooleanValue ADDITIONAL_THIMBLEBEES;
  private static ModConfigSpec.BooleanValue EFFECTS_PERSIST;
  private static ModConfigSpec.BooleanValue SNIPER_MODE;
  private static ModConfigSpec.BooleanValue EFFECTS_PERSIST_TAG;
  private static ModConfigSpec.BooleanValue HIDE_PARTICLES;

  private static int always_angry = -1;
  private static float honeycomb_damage = -1;
  private static float explosion_damage = -1;
  private static float explosion_size = -1;
  private static int honeycomb_slow = -1;
  private static double honeycomb_size = -1;
  private static int sting_kills = -1;
  private static int damage_amount = -1;
  private static double damage_chance = -1;
  private static int nice_mode = -1;
  private static int fumble_chance = -1;
  private static int drumble_chance = -1;
  private static int improve_ai = -1;
  private static double drabblebee_chance = -1;
  private static int ai_height = -1;
  private static int additional_thimblebees = -1;
  private static int effects_persist = -1;
  private static int sniper_mode = -1;
  private static int effects_persist_tag = -1;
  private static int hide_particles = -1;

  public static boolean getSniperMode () {
    if (sniper_mode == -1) {
      sniper_mode = SNIPER_MODE.get() ? 1 : 0;
    }
    return sniper_mode == 1;
  }

  public static boolean getEffectsPersist () {
    if (effects_persist == -1) {
      effects_persist = EFFECTS_PERSIST.get() ? 1 : 0;
    }
    return effects_persist == 1;
  }

  public static boolean getEffectsPersistTag() {
    if (effects_persist_tag == -1) {
      effects_persist_tag = EFFECTS_PERSIST_TAG.get() ? 1 : 0;
    }
    return effects_persist_tag == 1;
  }

  public static boolean getHideParticles() {
    if (hide_particles == -1) {
      hide_particles = HIDE_PARTICLES.get() ? 1 : 0;
    }
    return hide_particles == 1;
  }

  public static boolean getAdditionalThimblebees () {
    if (additional_thimblebees == -1) {
      additional_thimblebees = ADDITIONAL_THIMBLEBEES.get() ? 1 : 0;
    }
    return additional_thimblebees == 1;
  }

  public static int getAIHeight() {
    if (ai_height == -1) {
      ai_height = AI_HEIGHT.get();
    }
    return ai_height;
  }

  public static double getDrabblebeeChance() {
    if (drabblebee_chance == -1) {
      drabblebee_chance = DRABBLEBEE_CHANCE.get();
    }
    return drabblebee_chance;
  }

  public static boolean getImprovedAI() {
    if (improve_ai == -1) {
      improve_ai = IMPROVE_AI.get() ? 1 : 0;
    }
    return improve_ai == 1;
  }

  public static int getDrumbleChance() {
    if (drumble_chance == -1) {
      drumble_chance = DRUMBLE_CHANCE.get();
    }
    return drumble_chance;
  }

  public static int getFumbleChance() {
    if (fumble_chance == -1) {
      fumble_chance = FUMBLE_CHANCE.get();
    }
    return fumble_chance;
  }

  public static boolean getNiceMode() {
    if (nice_mode == -1) {
      nice_mode = NICE_MODE.get() ? 1 : 0;
    }
    return nice_mode == 1;
  }

  public static int getDamageAmount() {
    if (damage_amount == -1) {
      damage_amount = DAMAGE_AMOUNT.get();
    }
    return damage_amount;
  }

  public static double getDamageChance() {
    if (damage_chance == -1) {
      damage_chance = DAMAGE_CHANCE.get();
    }
    return damage_chance;
  }

  public static boolean getStingKills() {
    if (sting_kills == -1) {
      sting_kills = STING_KILLS.get() ? 1 : 0;
    }
    return sting_kills == 1;
  }

  public static boolean getAlwaysAngry() {
    if (always_angry == -1) {
      always_angry = ALWAYS_ANGRY.get() ? 1 : 0;
    }
    return always_angry == 1;
  }

  public static float getHoneycombDamage(Entity entity) {
    if (honeycomb_damage == -1) {
      honeycomb_damage = (float) (double) HONEYCOMB_DAMAGE.get();
    }
    if (entity instanceof ThimbleCombEntity || entity instanceof BoogerBeeEntity) {
      return 0.5f;
    }
    return honeycomb_damage;
  }

  public static float getExplosionDamage() {
    if (explosion_damage == -1) {
      explosion_damage = (float) (double) EXPLOSION_DAMAGE.get();
    }
    return explosion_damage;
  }

  public static float getExplosionSize() {
    if (explosion_size == -1) {
      explosion_size = (float) (double) EXPLOSION_SIZE.get();
    }

    return explosion_size;
  }

  public static int getHoneycombSlow() {
    if (honeycomb_slow == -1) {
      honeycomb_slow = HONEYCOMB_SLOW.get();
    }
    return honeycomb_slow;
  }

  public static double getHoneycombSize() {
    if (honeycomb_size == -1) {
      honeycomb_size = HONEYCOMB_SIZE.get();
    }
    return honeycomb_size * 2;
  }

  public static ModConfigSpec.ConfigValue<List<? extends String>> COMMANDS;

  static {
    COMMON_BUILDER.push("carrier bees");
    HONEYCOMB_DAMAGE = COMMON_BUILDER.comment("the amount of damage the honeycomb projectile does").defineInRange("honeycomb_damage", 3.5, 0, Double.MAX_VALUE);
    HONEYCOMB_SLOW = COMMON_BUILDER.comment("the length of time in ticks that honeycomb slows for").defineInRange("honeycomb_slow", 8 * 20, 0, Integer.MAX_VALUE);
    HONEYCOMB_SIZE = COMMON_BUILDER.comment("the radius of the honeycomb projectile's splash damage/slow").defineInRange("honeycomb_size", 4, 0, Double.MAX_VALUE);
    COMMON_BUILDER.pop();
    COMMON_BUILDER.push("bomblebees");
    EXPLOSION_DAMAGE = COMMON_BUILDER.comment("the amount of damage that the bomblebee's explosive projectile does").defineInRange("explosion_damage", 3.5, 0, Double.MAX_VALUE);
    EXPLOSION_SIZE = COMMON_BUILDER.comment("the size of the bomblebee's explosive projectile's explosion").defineInRange("explosion_size", 4, 0, Double.MAX_VALUE);
    COMMON_BUILDER.pop();
    COMMON_BUILDER.push("fumblebee");
    FUMBLE_CHANCE = COMMON_BUILDER.comment("the chance of dropping an item per tick, expressed as 1 in X").defineInRange("fumble_chance", 24, 0, Integer.MAX_VALUE);
    COMMON_BUILDER.pop();
    COMMON_BUILDER.push("drumblebee");
    DRUMBLE_CHANCE = COMMON_BUILDER.comment("the chance of being granted slowness x while under the effects of the drumble debuff, expressed as 1 in X").defineInRange("fumble_chance", 30, 0, Integer.MAX_VALUE);
    COMMON_BUILDER.pop();
    COMMON_BUILDER.push("crumblebees");
    DAMAGE_AMOUNT = COMMON_BUILDER.comment("the maximum amount of durability damage applied (randomly from 1 to X)").defineInRange("durability_damage", 3, 0, Integer.MAX_VALUE);
    DAMAGE_CHANCE = COMMON_BUILDER.comment("the chance as a percent per tick of the potion effect that a tool or sword will take durability damage").defineInRange("durability_chance", 0.015, 0, Double.MAX_VALUE);
    NICE_MODE = COMMON_BUILDER.comment("whether or not crumble will damage items at or below 10 durability").define("nice_mode", true);
    COMMON_BUILDER.pop();
    COMMON_BUILDER.push("drabblebees");
    DRABBLEBEE_CHANCE = COMMON_BUILDER.comment("the chance per fire tick to summon a drabble bee").defineInRange("drabblebee_chance", 0.4, -1, Double.MAX_VALUE);
    COMMON_BUILDER.pop();
    COMMON_BUILDER.push("thimblebee");
    ADDITIONAL_THIMBLEBEES = COMMON_BUILDER.comment("whether or not up to 2 additional thimblebees should spawn when a single thimblebee is spawned").define("additional_thimblebees", true);
    COMMON_BUILDER.pop();
    COMMON_BUILDER.push("general");
    ALWAYS_ANGRY = COMMON_BUILDER.comment("whether or not bees will always attack or only if angered").define("always_angry", true);
    STING_KILLS = COMMON_BUILDER.comment("whether or not bees will die after stinging").define("sting_kills", false);
    EFFECTS_PERSIST = COMMON_BUILDER.comment("whether or not potion effects given by bees should persist through death").define("effects_persist", true);
    EFFECTS_PERSIST_TAG = COMMON_BUILDER.comment("if effects_persist is true, whether or not only effects in the carrierbees:effect_persists tag should persist").define("effects_persist_tag", false);
    HIDE_PARTICLES = COMMON_BUILDER.comment("whether or not the particles of potion effects given by bees should be hidden").define("hide_particles", false);
    IMPROVE_AI = COMMON_BUILDER.comment("whether or not bees should have their AI improved").define("improved_ai", true);
    AI_HEIGHT = COMMON_BUILDER.comment("if improved_ai is true, the maximum height above the highest block a bee should fly to").defineInRange("ai_height", 10, 1, Integer.MAX_VALUE);
    SNIPER_MODE = COMMON_BUILDER.comment("if improved_ai is true, whether or not bees should remain stationary when they have a target").define("sniper_mode", true);

    COMMON_BUILDER.pop();
    COMMON_CONFIG = COMMON_BUILDER.build();
  }

  public static String getCommand() {
    List<? extends String> COMMAND_LIST = COMMANDS.get();

    if (COMMAND_LIST.isEmpty()) {
      return null;
    }

    return COMMAND_LIST.get(rand.nextInt(COMMAND_LIST.size()));
  }

  public static void configReloaded(ModConfigEvent.Reloading event) {
    if (event.getConfig().getType() == ModConfig.Type.COMMON) {
      honeycomb_damage = -1;
      explosion_damage = -1;
      explosion_size = -1;
      honeycomb_slow = -1;
      honeycomb_size = -1;
      always_angry = -1;
      sting_kills = -1;
      damage_amount = -1;
      damage_chance = -1;
      nice_mode = -1;
      fumble_chance = -1;
      drumble_chance = -1;
      improve_ai = -1;
      drabblebee_chance = -1;
      ai_height = -1;
      sniper_mode = -1;
      effects_persist = -1;
      effects_persist_tag = -1;
      hide_particles = -1;
      additional_thimblebees = -1;
      CarrierBees.LOG.info("CarrierBees config reloaded!");
    }
  }
}
