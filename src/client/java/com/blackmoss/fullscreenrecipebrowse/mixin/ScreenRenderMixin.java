package com.blackmoss.fullscreenrecipebrowse.mixin;

import com.blackmoss.fullscreenrecipebrowse.client.BrowseButton;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class ScreenRenderMixin {
    // 必须在 extractDeferredElements 之前绘制，否则 tooltip 不会在本帧提交，且图标会盖在 tooltip 图层之上
    @Inject(
            method = "extractRenderStateWithTooltipAndSubtitles",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;extractDeferredElements(IIF)V"))
    private void fullscreenRenderBrowseButton(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci) {
        BrowseButton.render((Screen) (Object) this, graphics, mouseX, mouseY);
    }
}
