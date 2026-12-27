package noobanidus.mods.carrierbees.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import noobanidus.mods.carrierbees.CarrierBees;
import noobanidus.mods.carrierbees.CarrierBeesTags;
import noobanidus.mods.carrierbees.config.ConfigManager;
import noobanidus.mods.carrierbees.effects.SimpleEffect;

import java.util.*;

@EventBusSubscriber(modid = CarrierBees.MODID)
public class EventsHandler {
  private static final Map<UUID, List<MobEffectInstance>> potionClone = new HashMap<>();

  public static boolean shouldPersist(MobEffectInstance effect) {
    if (!ConfigManager.getEffectsPersistTag()) {
      return true;
    }
    return effect.getEffect().is(CarrierBeesTags.MobEffects.EFFECT_PERSISTS);
  }

  @SubscribeEvent
  public static void playerClone(PlayerEvent.Clone event) {
    if (ConfigManager.getEffectsPersist()) {
      Player original = event.getOriginal();
      Collection<MobEffectInstance> instance = original.getActiveEffects();
      if (!instance.isEmpty()) {
        List<MobEffectInstance> map = potionClone.computeIfAbsent(original.getUUID(), (k) -> new ArrayList<>());
        for (MobEffectInstance effect : original.getActiveEffects()) {
          if (shouldPersist(effect)) {
            MobEffectInstance copy = new MobEffectInstance(effect.getEffect(), effect.getDuration(), effect.getAmplifier());
            map.add(copy);
          }
        }
      }
    }
  }

  @SubscribeEvent
  public static void playerRespawn(PlayerEvent.PlayerRespawnEvent event) {
    if (ConfigManager.getEffectsPersist() && !event.isEndConquered()) {
      Player player = event.getEntity();
      List<MobEffectInstance> effects = potionClone.get(player.getUUID());
      if (effects != null) {
        for (MobEffectInstance effect : effects) {
          player.addEffect(effect);
        }
        potionClone.remove(player.getUUID());
      }
    }
  }

  @SubscribeEvent
  public static void onPotionExpire(MobEffectEvent.Expired event) {
    if (event.getEffectInstance().getEffect().value() instanceof SimpleEffect simpleEffect) {
      if (simpleEffect.onEffectExpire(event.getEntity(), event.getEffectInstance().getAmplifier())) {
        event.setCanceled(true);
      }
    }
  }

  @SubscribeEvent
  public static void onPotionRemoved(MobEffectEvent.Remove event) {
    if (event.getEffectInstance() == null) {
      return;
    }
    if (event.getEffectInstance().getEffect().value() instanceof SimpleEffect simpleEffect) {
      if (simpleEffect.onEffectRemoved(event.getEntity(), event.getEffectInstance().getAmplifier())) {
        event.setCanceled(true);
      }
    }
  }

  // TODO: Roots needs this
  private static List<BlockPos> getPositionsWithinCircle(BlockPos center, int r) {
    List<BlockPos> positions = new ArrayList<>();
    int x = center.getX();
    int z = center.getZ();
    int y = center.getY();
    int r2 = r * r;
    for (int i = z - r; i < z + r; i++) {
      for (int j = x; (j - x) * (j - x) + (i - z) * (i - z) <= r2; j--) {
        positions.add(new BlockPos(j, y, i));
      }
      for (int j = x + 1; (j - x) * (j - x) + (i - z) * (i - z) <= r2; j++) {
        positions.add(new BlockPos(j, y, i));
      }
    }
    return positions;
  }
}
