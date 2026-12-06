package com.blackmoss.fullscreenrecipebrowse.mixin;

import com.blackmoss.fullscreenrecipebrowse.client.FullScreenState;
import mezz.jei.common.config.IIngredientGridConfig;
import mezz.jei.common.util.ImmutableRect2i;
import mezz.jei.common.util.ImmutableSize2i;
import mezz.jei.gui.overlay.ingredients.IngredientGridLayout;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(IngredientGridLayout.class)
public final class IngredientGridLayoutMixin {
    // JEI 19.70 has no LocalVariableTable, so @ModifyVariable cannot reach the local columns/rows.
    @Overwrite
    public static ImmutableSize2i calculateSize(
            IIngredientGridConfig config,
            ImmutableRect2i availableArea,
            boolean allowPartialRows) {
        final int columns;
        final int rows;
        if (FullScreenState.isActive()) {
            columns = availableArea.getWidth() / IngredientGridLayout.INGREDIENT_WIDTH;
            rows = availableArea.getHeight() / IngredientGridLayout.INGREDIENT_HEIGHT;
        } else {
            columns = Math.min(
                    availableArea.getWidth() / IngredientGridLayout.INGREDIENT_WIDTH,
                    config.maxColumns().get());
            rows = Math.min(
                    availableArea.getHeight() / IngredientGridLayout.INGREDIENT_HEIGHT,
                    config.maxRows().get());
        }
        if (rows < config.getMinRows() || columns < config.getMinColumns()) {
            return ImmutableSize2i.EMPTY;
        }
        int height = rows * IngredientGridLayout.INGREDIENT_HEIGHT;
        if (allowPartialRows && rows < config.maxRows().get()) {
            height = availableArea.height();
        }
        return new ImmutableSize2i(columns * IngredientGridLayout.INGREDIENT_WIDTH, height);
    }
}
