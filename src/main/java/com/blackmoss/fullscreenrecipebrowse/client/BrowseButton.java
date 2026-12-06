package com.blackmoss.fullscreenrecipebrowse.client;

import com.blackmoss.fullscreenrecipebrowse.client.screen.FullScreenBrowseScreen;
import mezz.jei.common.util.ImmutableRect2i;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

@SuppressWarnings("removal")
public final class BrowseButton {
    public static final int SHIFT = 22;
    private static final int BUTTON_SIZE = 20;
    private static final ResourceLocation JEI_ATLAS =
            new ResourceLocation("jei", "textures/atlas/gui.png");
    private static final ResourceLocation BACKGROUND =
            new ResourceLocation("jei", "button_enabled");
    private static final ResourceLocation BACKGROUND_HIGHLIGHT =
            new ResourceLocation("jei", "button_highlight");
    private static final ResourceLocation ICON = new ResourceLocation("jei", "icon/open_browser");

    private static ImmutableRect2i area = ImmutableRect2i.EMPTY;

    public static void setArea(ImmutableRect2i value) {
        area = value;
    }

    public static void clear() {
        area = ImmutableRect2i.EMPTY;
    }

    public static boolean isClicked(Screen screen, double mouseX, double mouseY, int button) {
        if (button != 0 || !(screen instanceof AbstractContainerScreen<?>)) {
            return false;
        }
        if (area.isEmpty() || !area.contains(mouseX, mouseY)) {
            return false;
        }
        Minecraft.getInstance().setScreen(new FullScreenBrowseScreen());
        return true;
    }

    public static void render(Screen screen, GuiGraphics graphics, int mouseX, int mouseY) {
        if (!(screen instanceof AbstractContainerScreen<?>) || area.isEmpty()) {
            return;
        }
        boolean hovered = area.contains(mouseX, mouseY);
        ResourceLocation backgroundId = hovered ? BACKGROUND_HIGHLIGHT : BACKGROUND;
        TextureAtlas atlas = (TextureAtlas) Minecraft.getInstance()
                .getTextureManager()
                .getTexture(JEI_ATLAS);
        TextureAtlasSprite background = atlas.getSprite(backgroundId);
        TextureAtlasSprite icon = atlas.getSprite(ICON);
        graphics.blit(area.x(), area.y(), 0, BUTTON_SIZE, BUTTON_SIZE, background);
        graphics.blit(area.x() + 2, area.y() + 2, 0, 16, 16, icon);
        if (hovered) {
            graphics.renderTooltip(
                    Minecraft.getInstance().font,
                    Component.translatable("key.fullscreenrecipebrowse.open_browser"),
                    mouseX, mouseY);
        }
    }
}
