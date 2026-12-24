package dev.mechy.mechaniclutter.ui;

import dev.mechy.mechaniclutter.ClutterManager;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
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
            MutableComponent title = Component.empty();
            int[] chars = addon.name().codePoints().toArray();

            int startColor = addon.color().startColor();
            int endColor = addon.color().endColor();

            for (int i = 0; i < chars.length; i++) {

                float s = (float)i / (float)chars.length; // Calculate floating point scalar

                // Interpolate the RGB values
                int r = (int)Mth.lerp(s, startColor >> 16 & 0xff, endColor >> 16 & 0xff);
                int g = (int)Mth.lerp(s, startColor >> 8  & 0xff, endColor >> 8  & 0xff);
                int b = (int)Mth.lerp(s, startColor       & 0xff, endColor       & 0xff);

                title.append(
                    Component.literal(
                        Character.toString(chars[i]) // Add current character
                    ).withStyle(ChatFormatting.BOLD).withColor(r << 16 | g << 8 | b)
                );
            }

            rowHelper.addChild(
                new StringWidget(title, Minecraft.getInstance().font)
            );
            for (ClutterManager.Clutter clutter : addon.clutters()) {
                cluttersEnabledMap.put(clutter.id(), false);
                rowHelper.addChild(
                    Checkbox
                        .builder(
                            Component.literal(clutter.name())
                                .withStyle(ChatFormatting.ITALIC)
                                .withStyle(ChatFormatting.GRAY),
                        Minecraft.getInstance().font)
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
