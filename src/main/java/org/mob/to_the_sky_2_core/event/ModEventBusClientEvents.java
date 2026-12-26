package org.mob.to_the_sky_2_core.event;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.block.ModBlocks;
import org.mob.to_the_sky_2_core.block.entity.ModBlockEntities;
import org.mob.to_the_sky_2_core.block.entity.renderer.CoreCrafterControllerRenderer;
import org.mob.to_the_sky_2_core.block.entity.renderer.NexusFactoryControllerRenderer;
import org.mob.to_the_sky_2_core.fluid.ModFluids;
import org.mob.to_the_sky_2_core.item.ModItems;
import org.mob.to_the_sky_2_core.screen.ModMenuTypes;
import org.mob.to_the_sky_2_core.screen.screen.CoreCrafterControllerScreen;
import org.mob.to_the_sky_2_core.screen.screen.NexusFactoryControllerScreen;

@EventBusSubscriber(modid = ToTheSky2Core.MOD_ID, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(ModFluids.SOURCE_MOLTEN_GROUT.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModFluids.FLOWING_MOLTEN_GROUT.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MOLTEN_GROUT_BLOCK.get(), RenderType.translucent());
    }

    @SubscribeEvent
    public static void registerBER(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.CORE_CRAFTER_CONTROLLER_BE.get(), CoreCrafterControllerRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.NEXUS_FACTORY_CONTROLLER_BE.get(), NexusFactoryControllerRenderer::new);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event){
        event.register(ModMenuTypes.CORE_CRAFTER_MENU.get(), CoreCrafterControllerScreen::new);
        event.register(ModMenuTypes.NEXUS_FACTORY_MENU.get(), NexusFactoryControllerScreen::new);
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {

        event.register((stack, tintIndex) -> {
            return tintIndex == 1 ? 0xFF878787 : -1;
        }, ModItems.MOLTEN_GROUT_BUCKET.get());

    }
}
