package com.blackmoss.fullscreenrecipebrowse.client;

import com.blackmoss.fullscreenrecipebrowse.FullScreenRecipeBrowse;
import com.blackmoss.fullscreenrecipebrowse.JeiRuntimeHolder;
import com.blackmoss.fullscreenrecipebrowse.client.screen.FullScreenBrowseScreen;
import mezz.jei.api.runtime.IJeiRuntime;
import mezz.jei.common.util.ImmutableRect2i;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2fStack;
import org.lwjgl.glfw.GLFW;

public final class BrowseButton {
    public static final int SHIFT = 22;
    private static final int BUTTON_SIZE = 20;
    private static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath("jei", "button_enabled_v2");
    private static final Identifier BACKGROUND_HIGHLIGHT = Identifier.fromNamespaceAndPath("jei", "button_highlight_v2");
    private static final Identifier ICON = FullScreenRecipeBrowse.identifier("icon/open_browser");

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

    public static boolean onKeyPressed(Screen screen, int keyCode) {
        if (!(screen instanceof FullScreenBrowseScreen)) {
            return false;
        }
        if (keyCode != GLFW.GLFW_KEY_E && keyCode != GLFW.GLFW_KEY_BACKSPACE) {
            return false;
        }
        if (keyCode == GLFW.GLFW_KEY_BACKSPACE) {
            IJeiRuntime runtime = JeiRuntimeHolder.getRuntime();
            if (runtime != null && runtime.getIngredientListOverlay().hasKeyboardFocus()) {
                return false;
            }
        }
        screen.onClose();
        return true;
    }

    public static void render(Screen screen, GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        if (!(screen instanceof AbstractContainerScreen<?>) || area.isEmpty()) {
            return;
        }
        boolean hovered = area.contains(mouseX, mouseY);
        Identifier background = hovered ? BACKGROUND_HIGHLIGHT : BACKGROUND;
        Matrix3x2fStack pose = graphics.pose();
        pose.pushMatrix();
        pose.identity();
        try {
            graphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    background,
                    area.x(), area.y(), BUTTON_SIZE, BUTTON_SIZE);
            graphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    ICON,
                    area.x() + 2, area.y() + 2, 16, 16);
            if (hovered) {
                graphics.setTooltipForNextFrame(
                        Component.translatable("key.fullscreenrecipebrowse.open_browser"),
                        mouseX, mouseY);
            }
        } finally {
            pose.popMatrix();
        }
    }
}
