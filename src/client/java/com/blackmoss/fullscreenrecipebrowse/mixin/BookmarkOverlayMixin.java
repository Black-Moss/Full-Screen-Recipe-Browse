package com.blackmoss.fullscreenrecipebrowse.mixin;

import com.blackmoss.fullscreenrecipebrowse.client.BrowseButton;
import mezz.jei.api.gui.handlers.IGuiProperties;
import mezz.jei.common.util.ImmutableRect2i;
import mezz.jei.gui.elements.IconButton;
import mezz.jei.gui.overlay.bookmarks.BookmarkOverlay;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Set;

@Mixin(BookmarkOverlay.class)
public abstract class BookmarkOverlayMixin {
    @Final
    @Shadow
    private IconButton bookmarkButton;

    @Inject(method = "updateBounds", at = @At("TAIL"))
    private void placeBrowseButton(
            IGuiProperties guiProperties,
            Set<ImmutableRect2i> guiExclusionAreas,
            CallbackInfo ci) {
        ImmutableRect2i bookmarkArea = bookmarkButton.getArea();
        if (bookmarkArea.isEmpty() ||
                bookmarkArea.x() + BrowseButton.SHIFT * 2 + 20 > guiProperties.guiLeft()) {
            BrowseButton.clear();
            return;
        }
        BrowseButton.setArea(bookmarkArea.moveRight(BrowseButton.SHIFT * 2));
    }
}
