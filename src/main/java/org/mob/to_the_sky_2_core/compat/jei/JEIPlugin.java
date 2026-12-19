package org.mob.to_the_sky_2_core.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import org.mob.to_the_sky_2_core.block.ModBlocks;
import org.mob.to_the_sky_2_core.recipe.CoreCrafterRecipe;
import org.mob.to_the_sky_2_core.recipe.NexusFactoryRecipe;

import java.util.List;

import static org.mob.to_the_sky_2_core.ToTheSky2Core.resourceLocation;

@JeiPlugin
public class JEIPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return resourceLocation("jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new CoreCrafterRecipeCategory(
                registration.getJeiHelpers().getGuiHelper()));

        registration.addRecipeCategories(new NexusFactoryRecipeCategory(
                registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = Minecraft.getInstance().level.getRecipeManager();

        List<CoreCrafterRecipe> coreCrafterRecipes = recipeManager.getAllRecipesFor(CoreCrafterRecipe.Type.INSTANCE).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(CoreCrafterRecipeCategory.CORE_CRAFTER_RECIPE_TYPE, coreCrafterRecipes);

        List<NexusFactoryRecipe> nexusFactoryRecipes = recipeManager.getAllRecipesFor(NexusFactoryRecipe.Type.INSTANCE).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(NexusFactoryRecipeCategory.NEXUS_FACTORY_RECIPE_TYPE, nexusFactoryRecipes);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.NEXUS_FACTORY_CONTROLLER.get().asItem()),
                NexusFactoryRecipeCategory.NEXUS_FACTORY_RECIPE_TYPE);

        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CORE_CRAFTER_TIER_1_CONTROLLER.get().asItem()),
                CoreCrafterRecipeCategory.CORE_CRAFTER_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CORE_CRAFTER_TIER_2_CONTROLLER.get().asItem()),
                CoreCrafterRecipeCategory.CORE_CRAFTER_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CORE_CRAFTER_TIER_3_CONTROLLER.get().asItem()),
                CoreCrafterRecipeCategory.CORE_CRAFTER_RECIPE_TYPE);

    }
}