package com.blackmoss.fullscreenrecipebrowse;

import com.blackmoss.fullscreenrecipebrowse.client.screen.FullScreenBrowseScreen;
import com.blackmoss.fullscreenrecipebrowse.client.screen.FullScreenGuiProperties;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@JeiPlugin
public final class JeiRuntimeHolder implements IModPlugin {
    private static IJeiRuntime runtime;

    public static IJeiRuntime getRuntime() {
        return runtime;
    }

    @Override
    public void onRuntimeAvailable(@NotNull IJeiRuntime jeiRuntime) {
        runtime = jeiRuntime;
    }

    @Override
    public void onRuntimeUnavailable() {
        runtime = null;
    }

    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return FullScreenRecipeBrowse.identifier("jei_runtime_holder");
    }

    @Override
    public void registerGuiHandlers(@NotNull IGuiHandlerRegistration registration) {
        registration.addGuiScreenHandler(
                FullScreenBrowseScreen.class,
                screen -> new FullScreenGuiProperties(FullScreenBrowseScreen.class, screen.width, screen.height));
    }
}
