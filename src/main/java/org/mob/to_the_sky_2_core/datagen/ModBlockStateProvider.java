package org.mob.to_the_sky_2_core.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.block.ModBlocks;

import java.util.List;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ToTheSky2Core.MOD_ID, exFileHelper);
    }

    List<DeferredBlock<Block>> compressedBlocks = List.of(
            ModBlocks.COMPRESSED_BLAZE_BLOCK, ModBlocks.COMPRESSED_COAL_BLOCK, ModBlocks.COMPRESSED_COPPER_BLOCK,
            ModBlocks.COMPRESSED_DIAMOND_BLOCK, ModBlocks.COMPRESSED_GOLD_BLOCK, ModBlocks.COMPRESSED_GROUT,
            ModBlocks.COMPRESSED_IRON_BLOCK, ModBlocks.COMPRESSED_NICKEL_BLOCK, ModBlocks.COMPRESSED_REDSTONE_BLOCK,
            ModBlocks.COMPRESSED_TIN_BLOCK
    );

    List<DeferredBlock<Block>> aglomerate = List.of(
            ModBlocks.TIER_1_AGGLOMERATE, ModBlocks.COMPRESSED_TIER_1_AGGLOMERATE
    );

    List<DeferredBlock<Block>> walls = List.of(
            ModBlocks.TIER_1_CRAFTER_WALL, ModBlocks.TIER_2_CRAFTER_WALL, ModBlocks.TIER_3_CRAFTER_WALL,
            ModBlocks.NEXUS_FACTORY_WALL
    );

    @Override
    protected void registerStatesAndModels() {
        registerAll("compressed", compressedBlocks);
        registerAll("aglomerate", aglomerate);
        registerAll("walls", walls);
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock){
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void cubeAllInFolder(DeferredBlock<Block> block, String folder) {
        String name = block.getId().getPath();
        ResourceLocation texture = modLoc("block/" + folder + "/" + name);
        ModelFile model = models().cubeAll(name, texture);
        simpleBlockWithItem(block.get(), model);
    }

    private void registerAll(String folder, List<DeferredBlock<Block>> blockList){
        for (DeferredBlock<Block> block : blockList){
            cubeAllInFolder(block, folder);
        }
    }
}
