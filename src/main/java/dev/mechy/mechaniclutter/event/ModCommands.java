package dev.mechy.mechaniclutter.event;

import com.mojang.brigadier.Command;
import dev.mechy.mechaniclutter.ClutterManager;
import dev.mechy.mechaniclutter.ui.CluttersTab;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public class ModCommands {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
            Commands.literal("clutter")
                .then(Commands.literal("list").executes(ctx -> {
                    ctx.getSource().sendSuccess(() -> Component.literal(
                        ClutterManager.getCluttersMap(ctx.getSource().getLevel()).toString()
                    ), false);
                    return Command.SINGLE_SUCCESS;
                }))

        );
    }
}
