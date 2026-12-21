package org.mob.to_the_sky_2_core.block.custom.multiblock;

import org.mob.mob_lib.util.MultiblockConfigLoader;
import org.mob.mob_lib.util.MultiblockPattern;

public class MultiblockPatterns {

    public static MultiblockPattern CORE_CRAFTER_TIER_1;
    public static MultiblockPattern CORE_CRAFTER_TIER_2;
    public static MultiblockPattern CORE_CRAFTER_TIER_3;
    public static MultiblockPattern NEXUS_FACTORY;

    public static void init() {
        CORE_CRAFTER_TIER_1 = MultiblockConfigLoader.loadFromConfig("To_The_Sky_2_Core", "tier_1_core_crafter.json");
        CORE_CRAFTER_TIER_2 = MultiblockConfigLoader.loadFromConfig("To_The_Sky_2_Core", "tier_2_core_crafter.json");
        CORE_CRAFTER_TIER_3 = MultiblockConfigLoader.loadFromConfig("To_The_Sky_2_Core", "tier_3_core_crafter.json");
        NEXUS_FACTORY = MultiblockConfigLoader.loadFromConfig("To_The_Sky_2_Core", "nexus_factory.json");
    }

}