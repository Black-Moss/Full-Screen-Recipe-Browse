package com.blackmoss.fullscreenrecipebrowse;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;

@Mod(FullScreenRecipeBrowse.MODID)
public class FullScreenRecipeBrowse {
    public static final String MODID = "fullscreenrecipebrowse";

    public static ResourceLocation identifier(String path) {
        //noinspection removal
        return new ResourceLocation(MODID, path);
    }
}
