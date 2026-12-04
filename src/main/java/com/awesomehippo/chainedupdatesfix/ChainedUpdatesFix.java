package com.awesomehippo.chainedupdatesfix;

import com.awesomehippo.chainedupdatesfix.config.Config;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(ChainedUpdatesFix.MOD_ID)
public class ChainedUpdatesFix {
    public static final String MOD_ID = "chainedupdatesfix";

    public ChainedUpdatesFix() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
