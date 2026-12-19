package org.mob.to_the_sky_2_core;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.to_the_sky_2_core.block.ModBlocks;
import org.mob.to_the_sky_2_core.item.ModItems;

import java.util.List;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ToTheSky2Core.MOD_ID);

    static List<DeferredItem<Item>> shard_list = List.of(
            ModItems.TIER_1_SMALL_SHARD, ModItems.TIER_1_MEDIUM_SHARD, ModItems.TIER_1_LARGE_SHARD,
            ModItems.TIER_2_SMALL_SHARD, ModItems.TIER_2_MEDIUM_SHARD, ModItems.TIER_2_LARGE_SHARD,
            ModItems.TIER_3_SMALL_SHARD, ModItems.TIER_3_MEDIUM_SHARD, ModItems.TIER_3_LARGE_SHARD);

    static List<DeferredItem<Item>> core_list = List.of(
            ModItems.TIER_1_SMALL_CORE, ModItems.TIER_1_MEDIUM_CORE, ModItems.TIER_1_LARGE_CORE,
            ModItems.TIER_2_SMALL_CORE, ModItems.TIER_2_MEDIUM_CORE, ModItems.TIER_2_LARGE_CORE,
            ModItems.TIER_3_SMALL_CORE, ModItems.TIER_3_MEDIUM_CORE, ModItems.TIER_3_LARGE_CORE
    );

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RFTS_TAB = CREATIVE_MODE_TABS.register("rfts_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.COMPLETION_TROPHY.get()))
                    .title(Component.translatable("creative_tab.tts2_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        pOutput.accept(ModItems.COMPLETION_TROPHY.get());

                        pOutput.accept(ModBlocks.CORE_CRAFTER_TIER_1_CONTROLLER.get());
                        pOutput.accept(ModBlocks.CORE_CRAFTER_TIER_2_CONTROLLER.get());
                        pOutput.accept(ModBlocks.CORE_CRAFTER_TIER_3_CONTROLLER.get());
                        pOutput.accept(ModBlocks.NEXUS_FACTORY_CONTROLLER.get());

                        for (DeferredItem<Item> item : shard_list){
                            pOutput.accept(item.get());
                        }

                        for (DeferredItem<Item> item : core_list){
                            pOutput.accept(item.get());
                        }
                    })
                    .build());


    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
