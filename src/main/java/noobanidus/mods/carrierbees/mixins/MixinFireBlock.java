package noobanidus.mods.carrierbees.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.entities.DrabbleBeeEntity;
import noobanidus.mods.carrierbees.init.ModEntities;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireBlock.class)
public class MixinFireBlock {
  @Inject(method = "tick", at = @At(value = "HEAD"))
  private void fireTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
    if (!level.dimension().equals(Level.OVERWORLD)) {
      return;
    }
    if (level.getBlockState(pos.below()).isFireSource(level, pos.below(), Direction.UP)) {
      return;
    }
    if (ConfigManager.getDrabblebeeChance() == -1 || random.nextDouble() >= ConfigManager.getDrabblebeeChance()) {
      return;
    }
    AABB box = DrabbleBeeEntity.FIRE_SEARCH.move(pos);
    if (level.getEntitiesOfClass(DrabbleBeeEntity.class, box).size() > 3) {
      return;
    }
    for (BlockPos spot : BlockPos.betweenClosed(pos.offset(-1, -1, -1), pos.offset(1, 1, 1))) {
      if (spot.distSqr(pos) < 1.5 && level.isEmptyBlock(spot)) {
        DrabbleBeeEntity bee = ModEntities.DRABBLE_BEE.get().spawn(level, null, null, spot.immutable(), MobSpawnType.TRIGGERED, true, true);
        if (bee != null) {
          bee.setTTL(60 * 20 + random.nextInt(30) * 20);
          return;
        }
      }
    }
  }
}
