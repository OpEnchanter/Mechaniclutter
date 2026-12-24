package dev.mechy.mechaniclutter.ui;

import dev.mechy.mechaniclutter.ClutterManager;
import dev.mechy.mechaniclutter.MechaniClutter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.util.HashMap;

@OnlyIn(Dist.CLIENT)
public class CluttersTab extends GridLayoutTab {
    private static final Component TITLE = Component.translatable("mechaniclutter.createWorld.tab.customize");

    public static HashMap<String, Boolean> cluttersEnabledMap = new HashMap<>();

    public CluttersTab() {
        super(TITLE);

        GridLayout.RowHelper rowHelper = this.layout.rowSpacing(8).createRowHelper(1);

        for (ClutterManager.Addon addon : ClutterManager.addons) {
            rowHelper.addChild(
                new StringWidget(Component.literal(addon.name()), Minecraft.getInstance().font).setColor(addon.color())
            );
            for (ClutterManager.Clutter clutter : addon.clutters()) {
                cluttersEnabledMap.put(clutter.id(), false);
                rowHelper.addChild(
                    Checkbox
                        .builder(Component.literal(clutter.name()), Minecraft.getInstance().font)
                        .tooltip(Tooltip.create(Component.literal(clutter.description())))
                        .onValueChange((component, value) -> {
                            cluttersEnabledMap.put(clutter.id(), value);
                        })
                        .build()
                );
            }
        }
    }
}
