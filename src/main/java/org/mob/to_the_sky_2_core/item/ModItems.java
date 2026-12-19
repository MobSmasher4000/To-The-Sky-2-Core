package org.mob.to_the_sky_2_core.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.to_the_sky_2_core.ToTheSky2Core;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(ToTheSky2Core.MOD_ID);

    public static final DeferredItem<Item> COMPLETION_TROPHY = ITEMS.register("completion_trophy",
            () -> new Item(new Item.Properties()));

//    tier 1
    public static final DeferredItem<Item> TIER_1_SMALL_CORE = ITEMS.register("tier_1_small_core",
        () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_1_SMALL_SHARD = ITEMS.register("tier_1_small_shard",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_1_MEDIUM_CORE = ITEMS.register("tier_1_medium_core",
        () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_1_MEDIUM_SHARD = ITEMS.register("tier_1_medium_shard",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_1_LARGE_CORE = ITEMS.register("tier_1_large_core",
        () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_1_LARGE_SHARD = ITEMS.register("tier_1_large_shard",
            () -> new Item(new Item.Properties()));

//    tier 2
    public static final DeferredItem<Item> TIER_2_SMALL_CORE = ITEMS.register("tier_2_small_core",
        () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_2_SMALL_SHARD = ITEMS.register("tier_2_small_shard",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_2_MEDIUM_CORE = ITEMS.register("tier_2_medium_core",
        () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_2_MEDIUM_SHARD = ITEMS.register("tier_2_medium_shard",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_2_LARGE_CORE = ITEMS.register("tier_2_large_core",
        () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_2_LARGE_SHARD = ITEMS.register("tier_2_large_shard",
            () -> new Item(new Item.Properties()));

//    tier 3
    public static final DeferredItem<Item> TIER_3_SMALL_CORE = ITEMS.register("tier_3_small_core",
        () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_3_SMALL_SHARD = ITEMS.register("tier_3_small_shard",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_3_MEDIUM_CORE = ITEMS.register("tier_3_medium_core",
        () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_3_MEDIUM_SHARD = ITEMS.register("tier_3_medium_shard",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_3_LARGE_CORE = ITEMS.register("tier_3_large_core",
        () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TIER_3_LARGE_SHARD = ITEMS.register("tier_3_large_shard",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
