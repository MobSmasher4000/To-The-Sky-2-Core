package org.mob.to_the_sky_2_core.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.block.custom.multiblock.CoreCrafterControllerBlock;
import org.mob.to_the_sky_2_core.block.custom.multiblock.NexusFactoryControllerBlock;
import org.mob.to_the_sky_2_core.fluid.ModFluids;
import org.mob.to_the_sky_2_core.item.ModItems;
import org.mob.to_the_sky_2_core.util.CoreCrafterTier;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ToTheSky2Core.MOD_ID);

    // Core Crafter
    public static final DeferredBlock<Block> CORE_CRAFTER_TIER_1_CONTROLLER = registerBlock("core_crafter_tier_1_controller",
            () -> new CoreCrafterControllerBlock(CoreCrafterTier.T1));

    public static final DeferredBlock<Block> CORE_CRAFTER_TIER_2_CONTROLLER = registerBlock("core_crafter_tier_2_controller",
            () -> new CoreCrafterControllerBlock(CoreCrafterTier.T2));

    public static final DeferredBlock<Block> CORE_CRAFTER_TIER_3_CONTROLLER = registerBlock("core_crafter_tier_3_controller",
            () -> new CoreCrafterControllerBlock(CoreCrafterTier.T3));

    public static final DeferredBlock<Block> NEXUS_FACTORY_CONTROLLER = registerBlock("nexus_factory_controller",
            NexusFactoryControllerBlock::new);

    // Compressed Blocks
    public static final DeferredBlock<Block> COMPRESSED_GROUT = registerBlock("compressed_grout",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> COMPRESSED_IRON_BLOCK = registerBlock("compressed_iron_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final DeferredBlock<Block> COMPRESSED_GOLD_BLOCK = registerBlock("compressed_gold_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_BLOCK)));
    public static final DeferredBlock<Block> COMPRESSED_DIAMOND_BLOCK = registerBlock("compressed_diamond_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK)));
    public static final DeferredBlock<Block> COMPRESSED_REDSTONE_BLOCK = registerBlock("compressed_redstone_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_BLOCK)));
    public static final DeferredBlock<Block> COMPRESSED_COAL_BLOCK = registerBlock("compressed_coal_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_BLOCK)));
    public static final DeferredBlock<Block> COMPRESSED_COPPER_BLOCK = registerBlock("compressed_copper_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK)));
    public static final DeferredBlock<Block> COMPRESSED_NICKEL_BLOCK = registerBlock("compressed_nickel_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final DeferredBlock<Block> COMPRESSED_TIN_BLOCK = registerBlock("compressed_tin_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final DeferredBlock<Block> COMPRESSED_BLAZE_BLOCK = registerBlock("compressed_blaze_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS)));

    // Agglomerates
    public static final DeferredBlock<Block> TIER_1_AGGLOMERATE = registerBlock("tier_1_agglomerate",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> COMPRESSED_TIER_1_AGGLOMERATE = registerBlock("compressed_tier_1_agglomerate",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> TIER_2_AGGLOMERATE = registerBlock("tier_2_agglomerate",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> COMPRESSED_TIER_2_AGGLOMERATE = registerBlock("compressed_tier_2_agglomerate",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));

    // Walls
    public static final DeferredBlock<Block> TIER_1_CRAFTER_WALL = registerBlock("tier_1_crafter_wall",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));
    public static final DeferredBlock<Block> TIER_2_CRAFTER_WALL = registerBlock("tier_2_crafter_wall",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));
    public static final DeferredBlock<Block> TIER_3_CRAFTER_WALL = registerBlock("tier_3_crafter_wall",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));
    public static final DeferredBlock<Block> NEXUS_FACTORY_WALL = registerBlock("nexus_factory_wall",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS)));

    // Fluids
    public static final DeferredBlock<LiquidBlock> MOLTEN_GROUT_BLOCK = BLOCKS.register("molten_grout_block",
            () -> new LiquidBlock(ModFluids.SOURCE_MOLTEN_GROUT.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.LAVA).noLootTable()));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block){
        DeferredBlock<T> toReturn = BLOCKS.register(name,block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        ModItems.ITEMS.register(name, ()-> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}