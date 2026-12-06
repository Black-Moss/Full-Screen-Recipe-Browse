package com.blackmoss.fullscreenrecipebrowse.mixin;

import com.blackmoss.fullscreenrecipebrowse.client.FullScreenState;
import mezz.jei.common.config.IIngredientGridConfig;
import mezz.jei.common.util.ImmutableRect2i;
import mezz.jei.gui.overlay.ingredients.IngredientGridLayout;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(IngredientGridLayout.class)
public final class IngredientGridLayoutMixin {
    @ModifyVariable(method = "calculateSize", at = @At("STORE"), name = "columns")
    private static int fullscreenColumns(
            int columns,
            IIngredientGridConfig config,
            ImmutableRect2i availableArea, boolean allowPartialRows) {
        if (!FullScreenState.isActive()) {
            return columns;
        }
        return availableArea.getWidth() / IngredientGridLayout.INGREDIENT_WIDTH;
    }

    @ModifyVariable(method = "calculateSize", at = @At("STORE"), name = "rows")
    private static int fullscreenRows(
            int rows,
            IIngredientGridConfig config,
            ImmutableRect2i availableArea,
            boolean allowPartialRows) {
        if (!FullScreenState.isActive()) {
            return rows;
        }
        return availableArea.getHeight() / IngredientGridLayout.INGREDIENT_HEIGHT;
    }
}
