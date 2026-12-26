package org.mob.to_the_sky_2_core;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.mob.to_the_sky_2_core.block.ModBlocks;
import org.mob.to_the_sky_2_core.block.custom.multiblock.MultiblockPatterns;
import org.mob.to_the_sky_2_core.block.entity.ModBlockEntities;
import org.mob.to_the_sky_2_core.fluid.ModFluids;
import org.mob.to_the_sky_2_core.item.ModItems;
import org.mob.to_the_sky_2_core.recipe.ModRecipes;
import org.mob.to_the_sky_2_core.screen.ModMenuTypes;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ToTheSky2Core.MOD_ID)
public class ToTheSky2Core {
    public static final String MOD_ID = "to_the_sky_2_core";
    private static final Logger LOGGER = LogUtils.getLogger();


    public ToTheSky2Core(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModFluids.register(modEventBus);
        ModCreativeModTabs.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);

//        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(MultiblockPatterns::init);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    public static ResourceLocation resourceLocation(String name){
        return ResourceLocation.fromNamespaceAndPath(MOD_ID,name);
    }
}
