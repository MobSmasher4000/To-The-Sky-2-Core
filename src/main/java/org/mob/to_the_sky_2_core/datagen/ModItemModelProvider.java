package org.mob.to_the_sky_2_core.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.item.ModItems;

import java.util.List;
import java.util.Map;

import static org.mob.to_the_sky_2_core.ToTheSky2Core.resourceLocation;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ToTheSky2Core.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        Map<String, List<DeferredItem<Item>>> core_map = Map.of(
                "t1/", List.of(ModItems.TIER_1_SMALL_CORE, ModItems.TIER_1_MEDIUM_CORE, ModItems.TIER_1_LARGE_CORE),
                "t2/", List.of(ModItems.TIER_2_SMALL_CORE, ModItems.TIER_2_MEDIUM_CORE, ModItems.TIER_2_LARGE_CORE),
                "t3/", List.of(ModItems.TIER_3_SMALL_CORE, ModItems.TIER_3_MEDIUM_CORE, ModItems.TIER_3_LARGE_CORE)
        );

        Map<String, List<DeferredItem<Item>>> shard_map = Map.of(
                "t1/", List.of(ModItems.TIER_1_SMALL_SHARD, ModItems.TIER_1_MEDIUM_SHARD, ModItems.TIER_1_LARGE_SHARD),
                "t2/", List.of(ModItems.TIER_2_SMALL_SHARD, ModItems.TIER_2_MEDIUM_SHARD, ModItems.TIER_2_LARGE_SHARD),
                "t3/", List.of(ModItems.TIER_3_SMALL_SHARD, ModItems.TIER_3_MEDIUM_SHARD, ModItems.TIER_3_LARGE_SHARD)
        );

        List<DeferredItem<Item>> cores = List.of(
                ModItems.BOTANIA_CORE, ModItems.CREATE_CORE, ModItems.DRACONIC_EVOLUTION_CORE,
                ModItems.JDT_CORE, ModItems.MEKANISM_CORE, ModItems.POWAH_CORE
        );

        List<DeferredItem<Item>> shards = List.of(
                ModItems.BOTANIA_SHARD, ModItems.CREATE_SHARD, ModItems.DRACONIC_EVOLUTION_SHARD,
                ModItems.JDT_SHARD, ModItems.MEKANISM_SHARD, ModItems.POWAH_SHARD
        );

        registerTieredItems("core", core_map);
        registerTieredItems("shard", shard_map);

        registerCoreShard("core", cores);
        registerCoreShard("shard", shards);

        simpleItem(ModItems.COMPLETION_TROPHY);

    }

    private ItemModelBuilder simpleItem(DeferredItem<Item> item){
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                resourceLocation("item/" + item.getId().getPath()));
    }

    private void registerTieredItems(String category, Map<String, List<DeferredItem<Item>>> tierMap) {
        for (Map.Entry<String, List<DeferredItem<Item>>> entry : tierMap.entrySet()) {
            String tierFolder = entry.getKey();
            for (DeferredItem<Item> item : entry.getValue()) {
                String itemPath = item.getId().getPath();
                String texturePath = "item/" + category + "/" + tierFolder + itemPath;

                withExistingParent(itemPath, ResourceLocation.parse("item/generated"))
                        .texture("layer0", modLoc(texturePath));
            }
        }
    }

    private void registerCoreShard(String category, List<DeferredItem<Item>> items) {
        for (DeferredItem<Item> item : items) {
            String itemPath = item.getId().getPath();
            String texturePath = "item/" + category + "/" + itemPath;

            withExistingParent(itemPath, ResourceLocation.parse("item/generated"))
                    .texture("layer0", modLoc(texturePath));
        }
    }

}
