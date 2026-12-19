package org.mob.to_the_sky_2_core.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import org.mob.to_the_sky_2_core.block.ModBlocks;

import java.util.Set;

public class ModBlockLootProvider extends BlockLootSubProvider {
    public ModBlockLootProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.CORE_CRAFTER_TIER_1_CONTROLLER.get());
        dropSelf(ModBlocks.CORE_CRAFTER_TIER_2_CONTROLLER.get());
        dropSelf(ModBlocks.CORE_CRAFTER_TIER_3_CONTROLLER.get());
        dropSelf(ModBlocks.NEXUS_FACTORY_CONTROLLER.get());
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
