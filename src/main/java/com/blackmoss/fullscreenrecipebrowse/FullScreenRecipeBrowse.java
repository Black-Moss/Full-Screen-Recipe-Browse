package com.blackmoss.fullscreenrecipebrowse;

import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = FullScreenRecipeBrowse.MODID, dist = Dist.CLIENT)
public class FullScreenRecipeBrowse {
    public static final String MODID = "fullscreenrecipebrowse";

    public static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
