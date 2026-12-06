package com.blackmoss.fullscreenrecipebrowse;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = FullScreenRecipeBrowse.MODID, dist = Dist.CLIENT)
public class FullScreenRecipeBrowse {
    public static final String MODID = "fullscreenrecipebrowse";

    public static ResourceLocation identifier(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
