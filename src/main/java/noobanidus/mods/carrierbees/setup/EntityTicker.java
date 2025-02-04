package noobanidus.mods.carrierbees.setup;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.entities.BeehemothEntity;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = CarrierBees.MODID)
public class EntityTicker {
  private static final List<BeehemothEntity> entities = new ArrayList<>();

  @SubscribeEvent
  public static void onServerTick(TickEvent.ServerTickEvent event) {
    if (event.phase == TickEvent.Phase.END) {
      entities.removeIf(Entity::isAddedToWorld);
      for (BeehemothEntity entity : entities) {
        ServerLevel world = (ServerLevel) entity.level;
        ServerChunkCache provider = world.getChunkSource();
        ChunkAccess ichunk = provider.getChunk(Mth.floor(entity.getX() / 16.0D), Mth.floor(entity.getZ() / 16.0D), ChunkStatus.FULL, false);
        if (ichunk != null) {
          world.addFreshEntity(entity);
        }
      }
    }
  }

  public static void addEntity(BeehemothEntity entity) {
    entities.add(entity);
  }
}
