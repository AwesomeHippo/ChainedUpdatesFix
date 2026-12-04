package com.awesomehippo.chainedupdatesfix.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue SKIP_NON_TICKING_CHUNKS;

    static {
        SKIP_NON_TICKING_CHUNKS = BUILDER.comment("Skip neighbor updates into chunks that are not ticking").define("skipNonTickingChunks", false);
    }

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
