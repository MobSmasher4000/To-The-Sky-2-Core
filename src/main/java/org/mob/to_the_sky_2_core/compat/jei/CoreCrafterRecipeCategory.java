package org.mob.to_the_sky_2_core.compat.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.neoforge.NeoForgeTypes;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.fluids.FluidStack;
import org.mob.to_the_sky_2_core.block.ModBlocks;
import org.mob.to_the_sky_2_core.recipe.CoreCrafterRecipe;

import java.util.List;

import static org.mob.to_the_sky_2_core.ToTheSky2Core.resourceLocation;

public class CoreCrafterRecipeCategory implements IRecipeCategory<CoreCrafterRecipe> {
    public static final ResourceLocation UID = resourceLocation("core_crafter");

    public static final RecipeType<CoreCrafterRecipe> CORE_CRAFTER_RECIPE_TYPE =
            new RecipeType<>(UID, CoreCrafterRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable arrow;

    public CoreCrafterRecipeCategory(IGuiHelper helper) {
        this.background = helper.createBlankDrawable(200, 200);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.CORE_CRAFTER_TIER_1_CONTROLLER.get()));
        this.arrow = helper.createAnimatedRecipeArrow(100);
    }

    @Override
    public RecipeType<CoreCrafterRecipe> getRecipeType() {
        return CORE_CRAFTER_RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("category.to_the_sky_2_core.core_crafter");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void draw(CoreCrafterRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        int fluidCols = recipe.getFluidInputs().isEmpty() ? 0 : Math.min(3, recipe.getFluidInputs().size());

        int fluidBaseX = 10;
        int itemBaseX = fluidBaseX + (fluidCols * 18) + (fluidCols > 0 ? 10 : 0);

        int arrowX = itemBaseX + 54 + 10;

        arrow.draw(guiGraphics, arrowX, 28 + 20);

        // Draw "Processed in or higher"
        // Draw "tier core crafter:"
        Component line1 = Component.literal("Processed in or higher");
        Component line2 = Component.literal("tier core crafter:");

        Font font = Minecraft.getInstance().font;

        int textWidth1 = font.width(line1);
        int textWidth2 = font.width(line2);

        int textX1 = 140 - textWidth1 - 4;
        int textX2 = 140 - textWidth2 - 4;

        guiGraphics.drawString(font, line1, textX1, 7, 0xFF555555, false);
        guiGraphics.drawString(font, line2, textX2, 17, 0xFF555555, false);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, CoreCrafterRecipe recipe, IFocusGroup focuses) {

        int slotSize = 18;

        // Fluid tanks
        int fluidBaseX = 10;
        int fluidBaseY = 10 + 20;
        List<FluidStack> fluids = recipe.getFluidInputs();

        for (int i = 0; i < fluids.size(); i++) {
            int row = i / 3;
            int col = i % 3;
            int x = fluidBaseX + col * slotSize;
            int y = fluidBaseY + row * slotSize;

            builder.addSlot(RecipeIngredientRole.INPUT, x, y)
                    .addIngredient(NeoForgeTypes.FLUID_STACK, fluids.get(i))
                    .setFluidRenderer(fluids.get(i).getAmount(), true, 16, 16);
        }

        int fluidCols = fluids.isEmpty() ? 0 : Math.min(3, fluids.size());

        // Item inputs
        int itemBaseX = fluidBaseX + (fluidCols * slotSize) + (fluidCols > 0 ? 10 : 0);
        int itemBaseY = 10 + 20;

        List<Ingredient> inputs = recipe.getIngredientsList();
        List<Integer> counts = recipe.getInputCounts();

        for (int i = 0; i < inputs.size(); i++) {
            int row = i / 3;
            int col = i % 3;
            int x = itemBaseX + col * slotSize;
            int y = itemBaseY + row * slotSize;

            Ingredient ing = inputs.get(i);
            int count = counts.get(i);

            ItemStack[] matching = ing.getItems();
            if (matching.length > 0) {
                ItemStack stack = matching[0].copy();
                stack.setCount(count);
                builder.addSlot(RecipeIngredientRole.INPUT, x, y)
                        .addItemStack(stack);
            } else {
                builder.addSlot(RecipeIngredientRole.INPUT, x, y)
                        .addIngredients(ing);
            }
        }

        // Item output
        int arrowX = itemBaseX + 54 + 10;
        int outputX = arrowX + 24 + 10;

        builder.addSlot(RecipeIngredientRole.OUTPUT, outputX, 27 + 20)
                .addItemStack(recipe.getResultItem(null));

        Block machineBlock;
        switch (recipe.getTier()){
            case 1-> machineBlock = ModBlocks.CORE_CRAFTER_TIER_1_CONTROLLER.get();
            case 2-> machineBlock = ModBlocks.CORE_CRAFTER_TIER_2_CONTROLLER.get();
            default -> machineBlock = ModBlocks.CORE_CRAFTER_TIER_3_CONTROLLER.get();
        }

        builder.addSlot(RecipeIngredientRole.CATALYST, 140, 8)
                .addItemStack(new ItemStack(machineBlock));
    }
}