package com.blackmoss.fullscreenrecipebrowse.mixin;

import com.blackmoss.fullscreenrecipebrowse.client.BrowseButton;
import mezz.jei.api.gui.handlers.IGuiProperties;
import mezz.jei.common.util.ImmutableRect2i;
import mezz.jei.gui.overlay.bookmarks.BookmarkOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Set;

@Mixin(BookmarkOverlay.class)
public abstract class BookmarkOverlayMixin {
    @Unique
    private static final int BORDER_MARGIN = 6;
    @Unique
    private static final int BUTTON_SIZE = 20;

    @Inject(method = "updateBounds", at = @At("HEAD"))
    private static void placeBrowseButton(
            IGuiProperties guiProperties,
            Set<ImmutableRect2i> guiExclusionAreas,
            CallbackInfo ci) {
        int left = Math.max(0, guiProperties.guiLeft());
        int height = guiProperties.screenHeight();
        int x = BORDER_MARGIN + BrowseButton.SHIFT * 2;
        if (left < x + BUTTON_SIZE || height < BORDER_MARGIN + BUTTON_SIZE) {
            BrowseButton.clear();
            return;
        }
        BrowseButton.setArea(new ImmutableRect2i(
                x, height - BORDER_MARGIN - BUTTON_SIZE, BUTTON_SIZE, BUTTON_SIZE));
    }
}
