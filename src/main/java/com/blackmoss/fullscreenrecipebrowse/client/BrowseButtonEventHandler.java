package com.blackmoss.fullscreenrecipebrowse.client;

import com.blackmoss.fullscreenrecipebrowse.FullScreenRecipeBrowse;
import com.blackmoss.fullscreenrecipebrowse.JeiRuntimeHolder;
import com.blackmoss.fullscreenrecipebrowse.client.screen.FullScreenBrowseScreen;
import mezz.jei.api.runtime.IJeiRuntime;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = FullScreenRecipeBrowse.MODID, value = Dist.CLIENT)
public final class BrowseButtonEventHandler {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onRenderForeground(ScreenEvent.Render.Post event) {
        BrowseButton.render(
                event.getScreen(),
                event.getGuiGraphics(),
                event.getMouseX(),
                event.getMouseY());
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onMousePressed(ScreenEvent.MouseButtonPressed.Pre event) {
        if (BrowseButton.isClicked(
                event.getScreen(),
                event.getMouseX(),
                event.getMouseY(),
                event.getButton())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onKeyPressed(ScreenEvent.KeyPressed.Pre event) {
        if (!(event.getScreen() instanceof FullScreenBrowseScreen)) {
            return;
        }
        int keyCode = event.getKeyCode();
        if (keyCode != GLFW.GLFW_KEY_E && keyCode != GLFW.GLFW_KEY_BACKSPACE) {
            return;
        }
        if (keyCode == GLFW.GLFW_KEY_BACKSPACE) {
            IJeiRuntime runtime = JeiRuntimeHolder.getRuntime();
            if (runtime != null && runtime.getIngredientListOverlay().hasKeyboardFocus()) {
                return;
            }
        }
        event.getScreen().onClose();
        event.setCanceled(true);
    }
}
