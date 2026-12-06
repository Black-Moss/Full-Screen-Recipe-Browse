package com.blackmoss.fullscreenrecipebrowse.client.screen;

import mezz.jei.api.gui.handlers.IGuiProperties;
import net.minecraft.client.gui.screens.Screen;
import org.jspecify.annotations.NonNull;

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
    public @NonNull Class<? extends Screen> getScreenClass() {
        return screenClass;
    }

    // JEI 15 crops the ingredient area by guiLeft + guiXSize. For fullscreen that must be 0,
    // while validation still requires a positive gui size.
    @Override
    public int getGuiLeft() {
        return -1;
    }

    @Override
    public int getGuiTop() {
        return -1;
    }

    @Override
    public int getGuiXSize() {
        return 1;
    }

    @Override
    public int getGuiYSize() {
        return 1;
    }

    @Override
    public int getScreenWidth() {
        return screenWidth;
    }

    @Override
    public int getScreenHeight() {
        return screenHeight;
    }
}
