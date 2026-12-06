package com.blackmoss.fullscreenrecipebrowse.client.screen;

import com.blackmoss.fullscreenrecipebrowse.client.FullScreenState;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class FullScreenBrowseScreen extends Screen {
    public FullScreenBrowseScreen() {
        super(Component.empty());
    }

    @Override
    protected void init() {
        super.init();
        FullScreenState.setActive(true);
    }

    @Override
    public void onClose() {
        FullScreenState.setActive(false);
        super.onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
