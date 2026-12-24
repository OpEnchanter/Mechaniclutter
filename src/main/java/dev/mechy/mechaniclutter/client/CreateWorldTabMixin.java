package dev.mechy.mechaniclutter.client;

import dev.mechy.mechaniclutter.ClutterManager;
import dev.mechy.mechaniclutter.ui.CluttersTab;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import javax.security.auth.callback.Callback;
import java.util.HashMap;
import java.util.Map;

@Mixin(CreateWorldScreen.class)
public abstract class CreateWorldTabMixin extends Screen {

    @Shadow @Final private TabManager tabManager;
    @Shadow @Nullable private TabNavigationBar tabNavigationBar;

    @Shadow
    public abstract void repositionElements();

    protected CreateWorldTabMixin(Component title) {
        super(title);
    }

    // Inject the custom tab into the UI for the new world screen
    @Inject(method = "init", at = @At("RETURN"))
    private void mechaniclutter$addWorldCreationTab(CallbackInfo ci) {
        if (this.tabNavigationBar == null) return;

        TabNavigationBar newBar = TabNavigationBar.builder(this.tabManager, this.width).addTabs(new Tab[]{
            ((CreateWorldScreen) (Object) this).new GameTab(),
            ((CreateWorldScreen) (Object) this).new WorldTab(),
            ((CreateWorldScreen) (Object) this).new MoreTab(),
            new CluttersTab()
        }).build();

        this.removeWidget(this.tabNavigationBar);
        this.tabNavigationBar = this.addRenderableWidget(newBar);
        this.tabNavigationBar.selectTab(0, false);
        this.repositionElements();
    }

    // TODO: Mixin to method createNewWorld() at HEAD to store clutters temporarily in ClutterManager as pending until the world starts
    @Inject(method = "createNewWorld", at = @At("HEAD"))
    private void mechaniclutter$createNewWorld(CallbackInfo ci) {
        ClutterManager.pendingEnabledClutter = CluttersTab.cluttersEnabledMap;
    }
}