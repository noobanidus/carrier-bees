package noobanidus.mods.carrierbees.network;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import noobanidus.mods.carrierbees.entities.BeehemothEntity;

public class FlightHandler {
  public static boolean isFlying(Player player) {
    Entity lowest = player.getRootVehicle();
    return lowest instanceof BeehemothEntity && lowest.getControllingPassenger() == player;

  }

  public static boolean isGoingUp(Player player) {
    return SyncHandler.isHoldingUp(player) && isFlying(player);
  }
}
