package noobanidus.mods.carrierbees.compat;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;
import net.minecraft.world.level.Level;

public class BumbleZone {
  public static final String MODID = "the_bumblezone";
  public static final ResourceLocation MOD_DIMENSION_ID = ResourceLocation.fromNamespaceAndPath(MODID, MODID);
  public static final ResourceKey<Level> BZ_WORLD_KEY = ResourceKey.create(Registries.DIMENSION, MOD_DIMENSION_ID);
}
