package org.mob.to_the_sky_2_core.block.entity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.block.ModBlocks;
import org.mob.to_the_sky_2_core.block.entity.multiblock.CoreCrafterControllerBlockEntity;
import org.mob.to_the_sky_2_core.block.entity.multiblock.NexusFactoryControllerBlockEntity;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, ToTheSky2Core.MOD_ID);

    public static final Supplier<BlockEntityType<NexusFactoryControllerBlockEntity>> NEXUS_FACTORY_CONTROLLER_BE =
            BLOCK_ENTITIES.register("nexus_factory_controller_be", () ->
                    BlockEntityType.Builder.of(NexusFactoryControllerBlockEntity::new,
                            ModBlocks.NEXUS_FACTORY_CONTROLLER.get()).build(null));

    public static final Supplier<BlockEntityType<CoreCrafterControllerBlockEntity>> CORE_CRAFTER_CONTROLLER_BE =
            BLOCK_ENTITIES.register("core_crafter_controller_be", () ->
                    BlockEntityType.Builder.of(CoreCrafterControllerBlockEntity::new,
                            ModBlocks.CORE_CRAFTER_TIER_1_CONTROLLER.get(), ModBlocks.CORE_CRAFTER_TIER_2_CONTROLLER.get(), ModBlocks.CORE_CRAFTER_TIER_3_CONTROLLER.get()).build(null));


    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
