package com.blackmoss.fullscreenrecipebrowse;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(FullScreenRecipeBrowse.MODID)
public class FullScreenRecipeBrowse {
    public static final String MODID = "fullscreenrecipebrowse";

    public static ResourceLocation identifier(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
