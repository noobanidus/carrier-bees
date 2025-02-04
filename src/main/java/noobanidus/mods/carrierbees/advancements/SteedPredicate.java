package noobanidus.mods.carrierbees.advancements;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.server.level.ServerPlayer;
import noobanidus.libs.noobutil.advancement.IGenericPredicate;

import javax.annotation.Nullable;

public class SteedPredicate implements IGenericPredicate<Void> {
  @Override
  public boolean test(ServerPlayer player, Void condition) {
    return true;
  }

  @Override
  public IGenericPredicate<Void> deserialize(@Nullable JsonElement jsonElement) {
    return new SteedPredicate();
  }
}
