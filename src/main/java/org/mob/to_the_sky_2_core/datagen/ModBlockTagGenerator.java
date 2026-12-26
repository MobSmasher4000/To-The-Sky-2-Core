package org.mob.to_the_sky_2_core.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ToTheSky2Core.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.CORE_CRAFTER_TIER_1_CONTROLLER.get(),
                        ModBlocks.CORE_CRAFTER_TIER_2_CONTROLLER.get(),
                        ModBlocks.CORE_CRAFTER_TIER_3_CONTROLLER.get(),
                        ModBlocks.NEXUS_FACTORY_CONTROLLER.get(),
                        ModBlocks.COMPRESSED_GROUT.get(),
                        ModBlocks.COMPRESSED_IRON_BLOCK.get(),
                        ModBlocks.COMPRESSED_GOLD_BLOCK.get(),
                        ModBlocks.COMPRESSED_DIAMOND_BLOCK.get(),
                        ModBlocks.COMPRESSED_REDSTONE_BLOCK.get(),
                        ModBlocks.COMPRESSED_COAL_BLOCK.get(),
                        ModBlocks.COMPRESSED_COPPER_BLOCK.get(),
                        ModBlocks.COMPRESSED_NICKEL_BLOCK.get(),
                        ModBlocks.COMPRESSED_TIN_BLOCK.get(),
                        ModBlocks.COMPRESSED_BLAZE_BLOCK.get(),
                        ModBlocks.TIER_1_AGGLOMERATE.get(),
                        ModBlocks.COMPRESSED_TIER_1_AGGLOMERATE.get(),
                        ModBlocks.TIER_2_AGGLOMERATE.get(),
                        ModBlocks.COMPRESSED_TIER_2_AGGLOMERATE.get(),
                        ModBlocks.TIER_1_CRAFTER_WALL.get(),
                        ModBlocks.TIER_2_CRAFTER_WALL.get(),
                        ModBlocks.TIER_3_CRAFTER_WALL.get(),
                        ModBlocks.NEXUS_FACTORY_WALL.get())
        ;
    }
}
