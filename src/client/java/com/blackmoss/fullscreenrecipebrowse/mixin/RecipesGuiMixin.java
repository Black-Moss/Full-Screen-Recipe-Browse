package com.blackmoss.fullscreenrecipebrowse.mixin;

import com.blackmoss.fullscreenrecipebrowse.client.FullScreenState;
import mezz.jei.gui.recipes.IRecipeGuiLogic;
import mezz.jei.gui.recipes.RecipesGui;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RecipesGui.class)
public abstract class RecipesGuiMixin {
    @Final
    @Shadow
    private IRecipeGuiLogic logic;

    @Inject(method = "back", at = @At("HEAD"), cancellable = true)
    private void fullscreenBackToBrowse(CallbackInfo ci) {
        if (!FullScreenState.isActive()) {
            return;
        }
        if (!logic.back()) {
            RecipesGui gui = (RecipesGui) (Object) this;
            gui.onClose();
        }
        ci.cancel();
    }
}
