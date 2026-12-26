package org.mob.to_the_sky_2_core.fluid;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.block.ModBlocks;
import org.mob.to_the_sky_2_core.item.ModItems;

public class ModFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, ToTheSky2Core.MOD_ID);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, ToTheSky2Core.MOD_ID);

    private static final ResourceLocation THIN_STILL = ResourceLocation.parse("block/water_still");
    private static final ResourceLocation THIN_FLOW = ResourceLocation.parse("block/water_flow");

    // Molten Grout
    public static final DeferredHolder<FluidType, FluidType> MOLTEN_GROUT_TYPE = FLUID_TYPES.register("molten_grout",
            () -> new BaseFluidType(FluidType.Properties.create()
                    .density(3000).viscosity(6000),
                    0xFF878787, THIN_STILL, THIN_FLOW));

    public static final DeferredHolder<Fluid, FlowingFluid> SOURCE_MOLTEN_GROUT = FLUIDS.register("molten_grout",
            () -> new BaseFlowingFluid.Source(ModFluids.MOLTEN_GROUT_PROPERTIES));

    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_MOLTEN_GROUT = FLUIDS.register("flowing_molten_grout",
            () -> new BaseFlowingFluid.Flowing(ModFluids.MOLTEN_GROUT_PROPERTIES));

    public static final BaseFlowingFluid.Properties MOLTEN_GROUT_PROPERTIES = new BaseFlowingFluid.Properties(
            MOLTEN_GROUT_TYPE, SOURCE_MOLTEN_GROUT, FLOWING_MOLTEN_GROUT)
            .block(ModBlocks.MOLTEN_GROUT_BLOCK)
            .bucket(ModItems.MOLTEN_GROUT_BUCKET);

    public static void register(IEventBus eventBus) {
        FLUID_TYPES.register(eventBus);
        FLUIDS.register(eventBus);
    }
}