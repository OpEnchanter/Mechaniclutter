package dev.mechy.mechaniclutter.event;

import dev.mechy.mechaniclutter.ClutterManager;
import dev.mechy.mechaniclutter.MechaniClutter;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.LevelEvent;

import java.util.HashMap;

public class WorldCreationEventHandlers {

    @SubscribeEvent
    public static void createSpawnPositionEvent(LevelEvent.CreateSpawnPosition event) {
        MechaniClutter.LOGGER.debug("Spawn position being created; adding enabled clutters");
        ServerLevel level = event.getLevel().getServer().overworld();

        level.setData(MechaniClutter.ENABLED_CLUTTERS, new HashMap<>(ClutterManager.pendingEnabledClutter));
        ClutterManager.pendingEnabledClutter.clear();
        MechaniClutter.LOGGER.debug(String.format("Done, %s", level.getData(MechaniClutter.ENABLED_CLUTTERS)));
    }
}
