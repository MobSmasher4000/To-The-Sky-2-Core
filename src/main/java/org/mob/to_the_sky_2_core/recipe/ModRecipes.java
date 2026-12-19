package org.mob.to_the_sky_2_core.recipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.to_the_sky_2_core.ToTheSky2Core;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, ToTheSky2Core.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<NexusFactoryRecipe>> NEXUS_FACTORY_SERIALIZER =
            SERIALIZERS.register("nexus_factory", () -> NexusFactoryRecipe.Serializer.INSTANCE);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CoreCrafterRecipe>> CORE_CRAFTER_SERIALIZER =
            SERIALIZERS.register("core_crafter", () -> CoreCrafterRecipe.Serializer.INSTANCE);

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}
