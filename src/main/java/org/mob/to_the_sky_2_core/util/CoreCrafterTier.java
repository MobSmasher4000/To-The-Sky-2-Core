package org.mob.to_the_sky_2_core.util;

import net.minecraft.util.StringRepresentable;
import org.mob.mob_lib.util.MultiblockPattern;
import org.mob.to_the_sky_2_core.block.custom.multiblock.MultiblockPatterns;

import java.util.function.Supplier;

public enum CoreCrafterTier implements StringRepresentable {
    T1("t1", () -> MultiblockPatterns.CORE_CRAFTER_TIER_1, 1),
    T2("t2", () -> MultiblockPatterns.CORE_CRAFTER_TIER_2, 2),
    T3("t3", () -> MultiblockPatterns.CORE_CRAFTER_TIER_3, 3);

    private final String name;
    private final Supplier<MultiblockPattern> patternSupplier;
    private final int tier;

    CoreCrafterTier(String name, Supplier<MultiblockPattern> patternSupplier, int tier) {
        this.name = name;
        this.patternSupplier = patternSupplier;
        this.tier = tier;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }

    public MultiblockPattern getPattern() {
        return this.patternSupplier.get();
    }

    public int getMachineTier(){return this.tier;}
}
