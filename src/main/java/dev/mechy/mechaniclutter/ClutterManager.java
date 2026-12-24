package dev.mechy.mechaniclutter;

import net.minecraft.server.level.ServerLevel;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static dev.mechy.mechaniclutter.MechaniClutter.ENABLED_CLUTTERS;

public final class ClutterManager {
    public record Clutter(String id, String name, String description) {}
    public record Gradient(int startColor, int endColor) {}
    public record Addon(String id, String name, List<Clutter> clutters, Gradient color) {
        public Addon(String id, String name, List<Clutter> clutters) {
            this(id, name, clutters, new Gradient(0xffffff, 0xffffff));
        }
    }

    public static List<Addon> addons = new ArrayList<>();

    public static HashMap<String, Boolean> pendingEnabledClutter;

    // Register an addon with its id, name and list of clutters (each with their own id and name
    public static void registerAddon(Addon addon) {
        addons.add(addon);
    }

    // Method to get clutters for a specific level
    public static HashMap<String, Boolean> getCluttersMap(ServerLevel level) {
        ServerLevel overworld = level.getServer().overworld();
        HashMap<String, Boolean> clutters = overworld.getData(ENABLED_CLUTTERS);
        return clutters;
    }

    // Get if a clutter is enabled in a specific world from any level (dimension) in the world
    public static boolean getClutterEnabled(String id, ServerLevel currentLevel) {
        ServerLevel overworld = currentLevel.getServer().overworld();
        HashMap<String, Boolean> clutters = overworld.getData(ENABLED_CLUTTERS);
        return clutters.getOrDefault(id, false);
    }
}
