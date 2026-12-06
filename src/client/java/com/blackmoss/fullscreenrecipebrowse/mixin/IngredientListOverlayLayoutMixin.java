package com.blackmoss.fullscreenrecipebrowse.mixin;

import com.blackmoss.fullscreenrecipebrowse.client.FullScreenState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "mezz.jei.gui.overlay.IngredientListOverlayLayout")
public final class IngredientListOverlayLayoutMixin {
    @ModifyVariable(method = "isSearchBarCentered", at = @At("HEAD"), argsOnly = true, name = "centerSearchBarEnabled")
    private static boolean fullscreenStandardSearch(boolean centerSearchBarEnabled) {
        if (FullScreenState.isActive()) {
            return false;
        }
        return centerSearchBarEnabled;
    }
}
