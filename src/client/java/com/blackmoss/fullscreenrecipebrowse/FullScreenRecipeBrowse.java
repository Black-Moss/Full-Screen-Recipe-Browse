package com.blackmoss.fullscreenrecipebrowse;

import com.blackmoss.fullscreenrecipebrowse.client.BrowseButton;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.resources.Identifier;

public final class FullScreenRecipeBrowse implements ClientModInitializer {
    public static final String MODID = "fullscreenrecipebrowse";

    public static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((_, screen, _, _) -> {
            ScreenMouseEvents.allowMouseClick(screen).register((current, event) ->
                    !BrowseButton.isClicked(current, event.x(), event.y(), event.button()));
            ScreenKeyboardEvents.allowKeyPress(screen).register((current, event) ->
                    !BrowseButton.onKeyPressed(current, event.key()));
        });
    }
}
