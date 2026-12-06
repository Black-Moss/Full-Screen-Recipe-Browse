package com.blackmoss.fullscreenrecipebrowse.client.screen;

import mezz.jei.api.gui.handlers.IGuiProperties;
import net.minecraft.client.gui.screens.Screen;

import java.util.Objects;

public record FullScreenGuiProperties(
        Class<? extends Screen> screenClass,
        int screenWidth,
        int screenHeight
) implements IGuiProperties {
    public FullScreenGuiProperties {
        Objects.requireNonNull(screenClass, "screenClass");
    }

    @Override
    public int guiLeft() {
        return 0;
    }

    @Override
    public int guiTop() {
        return 0;
    }

    @Override
    public int guiXSize() {
        return screenWidth;
    }

    @Override
    public int guiYSize() {
        return screenHeight;
    }

    @Override
    public int guiRight() {
        return 0;
    }

    @Override
    public int guiBottom() {
        return 0;
    }
}
