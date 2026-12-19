package org.mob.to_the_sky_2_core.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.block.custom.multiblock.CoreCrafterControllerBlock;
import org.mob.to_the_sky_2_core.block.custom.multiblock.NexusFactoryControllerBlock;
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
