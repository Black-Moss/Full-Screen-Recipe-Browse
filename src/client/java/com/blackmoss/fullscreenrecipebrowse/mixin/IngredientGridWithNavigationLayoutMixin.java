package com.blackmoss.fullscreenrecipebrowse.mixin;

import com.blackmoss.fullscreenrecipebrowse.client.FullScreenState;
import mezz.jei.gui.overlay.ingredients.IngredientGridWithNavigationLayout;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(IngredientGridWithNavigationLayout.class)
public final class IngredientGridWithNavigationLayoutMixin {
    @ModifyVariable(method = "shrinkToFit", at = @At("HEAD"), argsOnly = true, name = "ingredientCount")
    private int fullscreenNoShrink(int ingredientCount) {
        if (FullScreenState.isActive()) {
            return Integer.MAX_VALUE;
        }
        return ingredientCount;
    }
}
