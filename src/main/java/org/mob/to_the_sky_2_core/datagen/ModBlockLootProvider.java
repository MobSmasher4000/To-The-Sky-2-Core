package org.mob.to_the_sky_2_core.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.mob.to_the_sky_2_core.block.ModBlocks;

import java.util.Set;

public class ModBlockLootProvider extends BlockLootSubProvider {
    protected ModBlockLootProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        // Compressed blocks
        dropSelf(ModBlocks.COMPRESSED_GROUT.get());
        dropSelf(ModBlocks.COMPRESSED_IRON_BLOCK.get());
        dropSelf(ModBlocks.COMPRESSED_GOLD_BLOCK.get());
        dropSelf(ModBlocks.COMPRESSED_DIAMOND_BLOCK.get());
        dropSelf(ModBlocks.COMPRESSED_REDSTONE_BLOCK.get());
        dropSelf(ModBlocks.COMPRESSED_COAL_BLOCK.get());
        dropSelf(ModBlocks.COMPRESSED_COPPER_BLOCK.get());
        dropSelf(ModBlocks.COMPRESSED_NICKEL_BLOCK.get());
        dropSelf(ModBlocks.COMPRESSED_TIN_BLOCK.get());
        dropSelf(ModBlocks.COMPRESSED_BLAZE_BLOCK.get());

        // Agglomerates
        dropSelf(ModBlocks.TIER_1_AGGLOMERATE.get());
        dropSelf(ModBlocks.COMPRESSED_TIER_1_AGGLOMERATE.get());
        dropSelf(ModBlocks.TIER_2_AGGLOMERATE.get());
        dropSelf(ModBlocks.COMPRESSED_TIER_2_AGGLOMERATE.get());

        // Walls
        dropSelf(ModBlocks.TIER_1_CRAFTER_WALL.get());
        dropSelf(ModBlocks.TIER_2_CRAFTER_WALL.get());
        dropSelf(ModBlocks.TIER_3_CRAFTER_WALL.get());
        dropSelf(ModBlocks.NEXUS_FACTORY_WALL.get());

        // Controllers
        dropSelf(ModBlocks.CORE_CRAFTER_TIER_1_CONTROLLER.get());
        dropSelf(ModBlocks.CORE_CRAFTER_TIER_2_CONTROLLER.get());
        dropSelf(ModBlocks.CORE_CRAFTER_TIER_3_CONTROLLER.get());
        dropSelf(ModBlocks.NEXUS_FACTORY_CONTROLLER.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}