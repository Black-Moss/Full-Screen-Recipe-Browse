package com.blackmoss.fullscreenrecipebrowse;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.Mod;

@Mod(FullScreenRecipeBrowse.MODID)
public class FullScreenRecipeBrowse {
    public static final String MODID = "fullscreenrecipebrowse";

    public static ResourceLocation identifier(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
