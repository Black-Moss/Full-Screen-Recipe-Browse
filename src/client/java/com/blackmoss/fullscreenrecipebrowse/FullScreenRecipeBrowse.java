package com.blackmoss.fullscreenrecipebrowse;

import com.blackmoss.fullscreenrecipebrowse.client.BrowseButton;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.resources.ResourceLocation;

public final class FullScreenRecipeBrowse implements ClientModInitializer {
    public static final String MODID = "fullscreenrecipebrowse";

    public static ResourceLocation identifier(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((minecraft, screen, width, height) -> {
            ScreenEvents.afterRender(screen).register((current, graphics, mouseX, mouseY, delta) ->
                    BrowseButton.render(current, graphics, mouseX, mouseY));
            ScreenMouseEvents.allowMouseClick(screen).register((current, mouseX, mouseY, button) ->
                    !BrowseButton.isClicked(current, mouseX, mouseY, button));
            ScreenKeyboardEvents.allowKeyPress(screen).register((current, keyCode, scancode, modifiers) ->
                    !BrowseButton.onKeyPressed(current, keyCode));
        });
    }
}
