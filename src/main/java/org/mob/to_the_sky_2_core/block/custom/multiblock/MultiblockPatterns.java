package org.mob.to_the_sky_2_core.block.custom.multiblock;

import org.mob.mob_lib.block.ModBlocks;
import org.mob.mob_lib.util.MultiblockConfigLoader;
import org.mob.mob_lib.util.MultiblockPattern;

public class MultiblockPatterns {

    public static MultiblockPattern CORE_CRAFTER_TIER_1;
    public static MultiblockPattern CORE_CRAFTER_TIER_2;
    public static MultiblockPattern CORE_CRAFTER_TIER_3;
    public static MultiblockPattern NEXUS_FACTORY;

    public static void init() {
        CORE_CRAFTER_TIER_1 = MultiblockConfigLoader.loadFromConfig("To_The_sky_2_core", "tier_1_core_crafter.json");
        CORE_CRAFTER_TIER_1 = MultiblockConfigLoader.loadFromConfig("To_The_sky_2_core", "tier_2_core_crafter.json");
        CORE_CRAFTER_TIER_1 = MultiblockConfigLoader.loadFromConfig("To_The_sky_2_core", "tier_3_core_crafter.json");
        NEXUS_FACTORY = MultiblockConfigLoader.loadFromConfig("To_The_sky_2_core", "nexus_factory.json");
    }

    public static void init1() {

        NEXUS_FACTORY = MultiblockPattern.builder()
                .layer(" H ",
                        "IOF",
                        " C ")
                .where('F', state -> state.is(ModBlocks.ITEM_OUTPUT_HATCH.get()), ModBlocks.ITEM_OUTPUT_HATCH.get().defaultBlockState())
                .where('O', state -> state.is(ModBlocks.ITEM_INPUT_HATCH.get()), ModBlocks.ITEM_INPUT_HATCH.get().defaultBlockState())
                .where('H', state -> state.is(ModBlocks.ENERGY_INPUT_HATCH.get()), ModBlocks.ENERGY_INPUT_HATCH.get().defaultBlockState())
                .where('I', state -> state.is(ModBlocks.FLUID_INPUT_HATCH.get()), ModBlocks.FLUID_INPUT_HATCH.get().defaultBlockState())
                .build();

        CORE_CRAFTER_TIER_1 = NEXUS_FACTORY;
        CORE_CRAFTER_TIER_2 = NEXUS_FACTORY;
        CORE_CRAFTER_TIER_3 = NEXUS_FACTORY;
    }
}