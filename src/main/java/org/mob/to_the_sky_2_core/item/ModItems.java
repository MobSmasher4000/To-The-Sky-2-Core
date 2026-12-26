package org.mob.to_the_sky_2_core.item;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.fluid.ModFluids;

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

    // Mod Specific Cores
    public static final DeferredItem<Item> CREATE_CORE = ITEMS.register("create_core",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MEKANISM_CORE = ITEMS.register("mekanism_core",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BOTANIA_CORE = ITEMS.register("botania_core",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IMMERSIVE_ENGINEERING_CORE = ITEMS.register("immersive_engineering_core",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DRACONIC_EVOLUTION_CORE = ITEMS.register("draconic_evolution_core",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> POWAH_CORE = ITEMS.register("powah_core",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ORITECH_CORE = ITEMS.register("oritech_core",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARS_NOUVEAU_CORE = ITEMS.register("ars_nouveau_core",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FLUX_NETWORKS_CORE = ITEMS.register("flux_networks_core",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> JDT_CORE = ITEMS.register("jdt_core",
            () -> new Item(new Item.Properties()));

    // Mod Specific Shards
    public static final DeferredItem<Item> CREATE_SHARD = ITEMS.register("create_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MEKANISM_SHARD = ITEMS.register("mekanism_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BOTANIA_SHARD = ITEMS.register("botania_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IMMERSIVE_ENGINEERING_SHARD = ITEMS.register("immersive_engineering_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DRACONIC_EVOLUTION_SHARD = ITEMS.register("draconic_evolution_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> POWAH_SHARD = ITEMS.register("powah_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ORITECH_SHARD = ITEMS.register("oritech_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARS_NOUVEAU_SHARD = ITEMS.register("ars_nouveau_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FLUX_NETWORKS_SHARD = ITEMS.register("flux_networks_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> JDT_SHARD = ITEMS.register("jdt_shard",
            () -> new Item(new Item.Properties()));

    // Fluids
    public static final DeferredItem<BucketItem> MOLTEN_GROUT_BUCKET = ITEMS.register("molten_grout_bucket",
            () -> new BucketItem(ModFluids.SOURCE_MOLTEN_GROUT.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}