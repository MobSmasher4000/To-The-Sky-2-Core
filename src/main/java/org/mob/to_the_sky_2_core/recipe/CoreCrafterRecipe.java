package org.mob.to_the_sky_2_core.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.ArrayList;
import java.util.List;

public class CoreCrafterRecipe implements Recipe<RecipeInput> {
    private final List<FluidStack> fluidInputs;
    private final int tier;
    private final NonNullList<Ingredient> inputItems;
    private final List<Integer> inputCounts;
    private final ItemStack output;

    public CoreCrafterRecipe(List<FluidStack> fluidInputs, int tier, List<Ingredient> inputItems, List<Integer> inputCounts, ItemStack output) {
        this.fluidInputs = fluidInputs;
        this.tier = tier;
        this.inputItems = NonNullList.create();
        this.inputItems.addAll(inputItems);
        this.inputCounts = inputCounts;
        this.output = output;
    }

    public List<FluidStack> getFluidInputs() {
        return this.fluidInputs;
    }

    public int getTier() {
        return this.tier;
    }

    public NonNullList<Ingredient> getIngredientsList() {
        return this.inputItems;
    }

    public List<Integer> getInputCounts() {
        return this.inputCounts;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return this.inputItems;
    }

    @Override
    public boolean matches(RecipeInput input, Level level) {
        if (level.isClientSide()) {
            return false;
        }

        int[] availableCounts = new int[input.size()];
        for (int i = 0; i < input.size(); i++) {
            availableCounts[i] = input.getItem(i).getCount();
        }

        for (int i = 0; i < inputItems.size(); i++) {
            Ingredient ingredient = inputItems.get(i);
            int remainingNeeded = inputCounts.get(i);

            for (int slot = 0; slot < input.size(); slot++) {
                if (remainingNeeded <= 0) break;

                ItemStack stack = input.getItem(slot);
                if (!stack.isEmpty() && availableCounts[slot] > 0 && ingredient.test(stack)) {
                    int take = Math.min(availableCounts[slot], remainingNeeded);
                    availableCounts[slot] -= take;
                    remainingNeeded -= take;
                }
            }

            if (remainingNeeded > 0) {
                return false;
            }
        }

        return true;
    }

    @Override
    public ItemStack assemble(RecipeInput input, HolderLookup.Provider registries) {
        return output.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return output.copy();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return Type.INSTANCE;
    }

    public static class Type implements RecipeType<CoreCrafterRecipe> {
        public static final Type INSTANCE = new Type();
        public static final String ID = "core_crafter";
    }

    public record FluidEntry(Fluid fluid, int amount) {
        public static final MapCodec<FluidEntry> MAP_CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                BuiltInRegistries.FLUID.byNameCodec().fieldOf("fluid").forGetter(FluidEntry::fluid),
                Codec.INT.fieldOf("amount").forGetter(FluidEntry::amount)
        ).apply(inst, FluidEntry::new));

        public static final Codec<FluidEntry> CODEC = MAP_CODEC.codec();

        public static final StreamCodec<RegistryFriendlyByteBuf, FluidEntry> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.registry(Registries.FLUID), FluidEntry::fluid,
                ByteBufCodecs.VAR_INT, FluidEntry::amount,
                FluidEntry::new
        );

        public FluidStack toFluidStack() {
            return new FluidStack(fluid, amount);
        }

        public static FluidEntry fromFluidStack(FluidStack stack) {
            return new FluidEntry(stack.getFluid(), stack.getAmount());
        }
    }

    public record IngredientEntry(Ingredient ingredient, int count) {
        public static final MapCodec<IngredientEntry> MAP_CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(IngredientEntry::ingredient),
                Codec.INT.optionalFieldOf("count", 1).forGetter(IngredientEntry::count)
        ).apply(inst, IngredientEntry::new));

        public static final Codec<IngredientEntry> CODEC = MAP_CODEC.codec();

        public static final StreamCodec<RegistryFriendlyByteBuf, IngredientEntry> STREAM_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, IngredientEntry::ingredient,
                ByteBufCodecs.VAR_INT, IngredientEntry::count,
                IngredientEntry::new
        );
    }

    public static class Serializer implements RecipeSerializer<CoreCrafterRecipe> {
        public static final Serializer INSTANCE = new Serializer();

        public static final MapCodec<CoreCrafterRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                FluidEntry.CODEC.listOf().fieldOf("fluids").forGetter(r -> {
                    List<FluidEntry> entries = new ArrayList<>(r.fluidInputs.size());
                    for (FluidStack stack : r.fluidInputs) {
                        entries.add(FluidEntry.fromFluidStack(stack));
                    }
                    return entries;
                }),
                Codec.INT.optionalFieldOf("tier", 1).forGetter(CoreCrafterRecipe::getTier),
                IngredientEntry.CODEC.listOf().fieldOf("ingredients").forGetter(r -> {
                    List<IngredientEntry> entries = new ArrayList<>(r.inputItems.size());
                    for (int i = 0; i < r.inputItems.size(); i++) {
                        entries.add(new IngredientEntry(r.inputItems.get(i), r.inputCounts.get(i)));
                    }
                    return entries;
                }),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(r -> r.output)
        ).apply(inst, (fluidEntries, tier, ingredientEntries, result) -> {
            List<FluidStack> fluids = new ArrayList<>(fluidEntries.size());
            for (FluidEntry entry : fluidEntries) {
                fluids.add(entry.toFluidStack());
            }
            List<Ingredient> ingredients = new ArrayList<>(ingredientEntries.size());
            List<Integer> counts = new ArrayList<>(ingredientEntries.size());
            for (IngredientEntry entry : ingredientEntries) {
                ingredients.add(entry.ingredient());
                counts.add(entry.count());
            }
            return new CoreCrafterRecipe(fluids, tier, ingredients, counts, result);
        }));

        public static final StreamCodec<RegistryFriendlyByteBuf, CoreCrafterRecipe> STREAM_CODEC = StreamCodec.composite(
                FluidEntry.STREAM_CODEC.apply(ByteBufCodecs.list()), r -> {
                    List<FluidEntry> entries = new ArrayList<>(r.fluidInputs.size());
                    for (FluidStack stack : r.fluidInputs) {
                        entries.add(FluidEntry.fromFluidStack(stack));
                    }
                    return entries;
                },
                ByteBufCodecs.VAR_INT, CoreCrafterRecipe::getTier,
                IngredientEntry.STREAM_CODEC.apply(ByteBufCodecs.list()), r -> {
                    List<IngredientEntry> entries = new ArrayList<>(r.inputItems.size());
                    for (int i = 0; i < r.inputItems.size(); i++) {
                        entries.add(new IngredientEntry(r.inputItems.get(i), r.inputCounts.get(i)));
                    }
                    return entries;
                },
                ItemStack.STREAM_CODEC, r -> r.output,
                (fluidEntries, tier, ingredientEntries, result) -> {
                    List<FluidStack> fluids = new ArrayList<>(fluidEntries.size());
                    for (FluidEntry entry : fluidEntries) {
                        fluids.add(entry.toFluidStack());
                    }
                    List<Ingredient> ingredients = new ArrayList<>(ingredientEntries.size());
                    List<Integer> counts = new ArrayList<>(ingredientEntries.size());
                    for (IngredientEntry entry : ingredientEntries) {
                        ingredients.add(entry.ingredient());
                        counts.add(entry.count());
                    }
                    return new CoreCrafterRecipe(fluids, tier, ingredients, counts, result);
                }
        );

        @Override
        public MapCodec<CoreCrafterRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CoreCrafterRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}