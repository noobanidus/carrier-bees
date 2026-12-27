package noobanidus.mods.carrierbees.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.CompoundTagArgument;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.phys.Vec3;
import noobanidus.mods.carrierbees.init.ModEntities;

public class BeeSummonCommand {
  private static final SimpleCommandExceptionType ERROR_FAILED = new SimpleCommandExceptionType(Component.translatable("commands.summon.failed"));
  private static final SimpleCommandExceptionType ERROR_DUPLICATE_UUID = new SimpleCommandExceptionType(Component.translatable("commands.summon.failed.uuid"));
  private static final SimpleCommandExceptionType INVALID_POSITION = new SimpleCommandExceptionType(Component.translatable("commands.summon.invalidPosition"));

  public static void register(CommandDispatcher<CommandSourceStack> dispatch) {
    dispatch.register(Commands.literal("bee").requires((c) -> c.hasPermission(2))
        .executes((source) -> spawnRandomBee(source.getSource(), source.getSource()
            .getPosition(), new CompoundTag(), true))
        .then(Commands.argument("pos", Vec3Argument.vec3()).executes((c) -> {
          return spawnRandomBee(c.getSource(), Vec3Argument.getVec3(c, "pos"), new CompoundTag(), true);
        }).then(Commands.argument("nbt", CompoundTagArgument.compoundTag()).executes((c) -> {
          return spawnRandomBee(c.getSource(), Vec3Argument.getVec3(c, "pos"), CompoundTagArgument.getCompoundTag(c, "nbt"), false);
        }))));
  }

  private static int spawnRandomBee(CommandSourceStack source, Vec3 pos, CompoundTag nbt, boolean v) throws CommandSyntaxException {
    BlockPos blockpos = BlockPos.containing(pos);
    if (!source.getLevel().isInWorldBounds(blockpos)) {
      throw INVALID_POSITION.create();
    } else {
      CompoundTag compoundnbt = nbt.copy();
      ResourceLocation random = ModEntities.SUMMONABLES.get(source.getLevel().getRandom()
          .nextInt(ModEntities.SUMMONABLES.size()));
      compoundnbt.putString("id", random.toString());
      ServerLevel serverworld = source.getLevel();
      Entity entity = EntityType.loadEntityRecursive(compoundnbt, serverworld, (p_218914_1_) -> {
        p_218914_1_.moveTo(pos.x, pos.y, pos.z, p_218914_1_.yRotO, p_218914_1_.xRotO);
        return p_218914_1_;
      });
      if (entity == null) {
        throw ERROR_FAILED.create();
      } else {
        if (v && entity instanceof Mob) {
          ((Mob) entity).finalizeSpawn(source.getLevel(), source.getLevel()
              .getCurrentDifficultyAt(entity.blockPosition()), MobSpawnType.COMMAND, null);
        }

        if (!serverworld.tryAddFreshEntityWithPassengers(entity)) {
          throw ERROR_DUPLICATE_UUID.create();
        } else {
          source.sendSuccess(() -> Component.translatable("commands.summon.success", entity.getDisplayName()), true);
          return 1;
        }
      }
    }
  }
}
