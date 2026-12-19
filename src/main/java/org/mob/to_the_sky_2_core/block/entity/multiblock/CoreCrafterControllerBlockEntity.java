package org.mob.to_the_sky_2_core.block.entity.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;
import org.mob.mob_lib.block.entity.hatch.EnergyInputHatchBlockEntity;
import org.mob.mob_lib.block.entity.hatch.FluidInputHatchBlockEntity;
import org.mob.mob_lib.block.entity.hatch.ItemInputHatchBlockEntity;
import org.mob.mob_lib.block.entity.hatch.ItemOutputHatchBlockEntity;
import org.mob.mob_lib.util.MultiblockPattern;
import org.mob.to_the_sky_2_core.block.custom.multiblock.CoreCrafterControllerBlock;
import org.mob.to_the_sky_2_core.block.entity.ModBlockEntities;
import org.mob.to_the_sky_2_core.recipe.CoreCrafterRecipe;
import org.mob.to_the_sky_2_core.screen.menu.CoreCrafterControllerMenu;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CoreCrafterControllerBlockEntity extends BlockEntity implements MenuProvider {

    private int checkStructureTimer = 0;
    public boolean showPreview = false;

    private int progress = 0;
    private int maxProgress = 600; // 30 sec
    private static final int ENERGY_PER_TICK = 100;

    private final List<IItemHandler> itemInputHatches = new ArrayList<>();
    private final List<IItemHandler> itemOutputHatches = new ArrayList<>();
    private final List<IEnergyStorage> energyInputHatches = new ArrayList<>();
    private final List<IFluidHandler> fluidInputHatches = new ArrayList<>();

    public CoreCrafterControllerBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.CORE_CRAFTER_CONTROLLER_BE.get(), pos, blockState);
    }

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> CoreCrafterControllerBlockEntity.this.progress;
                case 1 -> CoreCrafterControllerBlockEntity.this.maxProgress;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> CoreCrafterControllerBlockEntity.this.progress = value;
                case 1 -> CoreCrafterControllerBlockEntity.this.maxProgress = value;
            }
        }

        @Override
        public int getCount() {
            return 2;
        }
    };

    public static void tick(Level level, BlockPos pos, BlockState state, CoreCrafterControllerBlockEntity be) {
        if (level.isClientSide()) return;

        if (be.checkStructureTimer-- <= 0) {
            be.checkStructureTimer = 20;
            be.updateStructure(level, pos, state);
        }

        if (state.getValue(CoreCrafterControllerBlock.FORMED)) {
            be.processRecipe(level);
        }
    }

    private void updateStructure(Level level, BlockPos pos, BlockState state) {
        if (!(state.getBlock() instanceof CoreCrafterControllerBlock controllerBlock)) return;

        MultiblockPattern pattern = controllerBlock.getTier().getPattern();
        MultiblockPattern.MatchResult result = pattern.check(level, pos, state.getValue(CoreCrafterControllerBlock.FACING));

        boolean wasFormed = state.getValue(CoreCrafterControllerBlock.FORMED);

        if (result.isFormed()) {
            if (!wasFormed) {
                level.setBlock(pos, state.setValue(CoreCrafterControllerBlock.FORMED, true), Block.UPDATE_ALL);
            }
            if (this.itemInputHatches.isEmpty() && this.itemOutputHatches.isEmpty()) {
                linkHatches(level, result);
            }
        } else if (wasFormed) {
            level.setBlock(pos, state.setValue(CoreCrafterControllerBlock.FORMED, false), Block.UPDATE_ALL);
            unlinkHatches();
            this.progress = 0;
            setChanged();
        }
    }

    private void linkHatches(Level level, MultiblockPattern.MatchResult result) {
        unlinkHatches();

        for (List<BlockPos> positions : result.getMatchedBlocks().values()) {
            for (BlockPos targetPos : positions) {
                BlockEntity be = level.getBlockEntity(targetPos);
                if (be == null) continue;

                if (be instanceof ItemInputHatchBlockEntity) {
                    IItemHandler handler = level.getCapability(Capabilities.ItemHandler.BLOCK, targetPos, null);
                    if (handler != null) itemInputHatches.add(handler);
                } else if (be instanceof ItemOutputHatchBlockEntity) {
                    IItemHandler handler = level.getCapability(Capabilities.ItemHandler.BLOCK, targetPos, null);
                    if (handler != null) itemOutputHatches.add(handler);
                } else if (be instanceof FluidInputHatchBlockEntity) {
                    IFluidHandler handler = level.getCapability(Capabilities.FluidHandler.BLOCK, targetPos, null);
                    if (handler != null) fluidInputHatches.add(handler);
                } else if (be instanceof EnergyInputHatchBlockEntity) {
                    IEnergyStorage storage = level.getCapability(Capabilities.EnergyStorage.BLOCK, targetPos, null);
                    if (storage != null) energyInputHatches.add(storage);
                }
            }
        }
    }

    private void unlinkHatches() {
        this.itemInputHatches.clear();
        this.itemOutputHatches.clear();
        this.energyInputHatches.clear();
        this.fluidInputHatches.clear();
    }

    private RecipeInput getAggregatedItemInput() {
        List<ItemStack> allItems = new ArrayList<>();
        for (IItemHandler handler : itemInputHatches) {
            for (int i = 0; i < handler.getSlots(); i++) {
                ItemStack stack = handler.getStackInSlot(i);
                if (!stack.isEmpty()) allItems.add(stack);
            }
        }
        return new RecipeInput() {
            @Override
            public ItemStack getItem(int index) {
                return allItems.get(index);
            }

            @Override
            public int size() {
                return allItems.size();
            }
        };
    }

    private boolean hasEnoughFluid(FluidStack required) {
        int totalFound = 0;
        for (IFluidHandler hatch : this.fluidInputHatches) {
            FluidStack simulated = hatch.drain(
                    new FluidStack(required.getFluid(), required.getAmount() - totalFound),
                    IFluidHandler.FluidAction.SIMULATE
            );
            if (!simulated.isEmpty()) totalFound += simulated.getAmount();
            if (totalFound >= required.getAmount()) return true;
        }
        return false;
    }

    private void consumeFluid(FluidStack required) {
        int remaining = required.getAmount();
        for (IFluidHandler hatch : this.fluidInputHatches) {
            if (remaining <= 0) break;
            FluidStack drained = hatch.drain(
                    new FluidStack(required.getFluid(), remaining),
                    IFluidHandler.FluidAction.EXECUTE
            );
            if (!drained.isEmpty()) remaining -= drained.getAmount();
        }
    }

    private boolean tryExtractEnergy(int amount, boolean simulate) {
        int extractedTotal = 0;
        for (IEnergyStorage storage : energyInputHatches) {
            extractedTotal += storage.extractEnergy(amount - extractedTotal, true);
            if (extractedTotal >= amount) break;
        }

        if (extractedTotal < amount) return false;

        if (!simulate) {
            int remainingToExtract = amount;
            for (IEnergyStorage storage : energyInputHatches) {
                if (remainingToExtract <= 0) break;
                remainingToExtract -= storage.extractEnergy(remainingToExtract, false);
            }
        }
        return true;
    }

    private boolean tryInsertOutput(ItemStack output, boolean simulate) {
        ItemStack remaining = output.copy();
        for (IItemHandler handler : itemOutputHatches) {
            remaining = ItemHandlerHelper.insertItem(handler, remaining, simulate);
            if (remaining.isEmpty()) return true;
        }
        return false;
    }

    private Optional<RecipeHolder<CoreCrafterRecipe>> getRecipe(Level level) {
        RecipeInput input = getAggregatedItemInput();
        if (input.isEmpty()) return Optional.empty();

        int myTier = 1;
        if (this.getBlockState().getBlock() instanceof CoreCrafterControllerBlock block) {
            myTier = block.getTier().getMachineTier();
        }
        final int targetTier = myTier;

        return level.getRecipeManager().getAllRecipesFor(CoreCrafterRecipe.Type.INSTANCE)
                .stream()
                .filter(holder -> holder.value().getTier() <= targetTier)
                .filter(holder -> holder.value().matches(input, level))
                .filter(holder -> {
                    for (FluidStack req : holder.value().getFluidInputs()) {
                        if (!hasEnoughFluid(req)) return false;
                    }
                    return true;
                })
                .findFirst();
    }

    private void processRecipe(Level level) {
        if (itemInputHatches.isEmpty() || itemOutputHatches.isEmpty() || energyInputHatches.isEmpty() || fluidInputHatches.isEmpty()) return;

        Optional<RecipeHolder<CoreCrafterRecipe>> match = getRecipe(level);
        if (match.isEmpty()) {
            this.progress = 0;
            return;
        }

        CoreCrafterRecipe recipe = match.get().value();
        ItemStack outputResult = recipe.getResultItem(level.registryAccess());

        if (!tryInsertOutput(outputResult, true)) return;

        if (tryExtractEnergy(ENERGY_PER_TICK, false)) {
            this.progress++;
            if (this.progress >= maxProgress) {
                consumeRecipeIngredients(recipe);
                for (FluidStack req : recipe.getFluidInputs()) {
                    consumeFluid(req);
                }
                tryInsertOutput(outputResult.copy(), false);
                this.progress = 0;
                setChanged();
            }
        }
    }

    private void consumeRecipeIngredients(CoreCrafterRecipe recipe) {
        List<Ingredient> ingredients = recipe.getIngredientsList();
        List<Integer> counts = recipe.getInputCounts();

        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient ingredient = ingredients.get(i);
            int requiredCount = counts.get(i);

            for (IItemHandler inputHandler : itemInputHatches) {
                for (int slot = 0; slot < inputHandler.getSlots(); slot++) {
                    if (requiredCount <= 0) break;

                    ItemStack stack = inputHandler.getStackInSlot(slot);
                    if (!stack.isEmpty() && ingredient.test(stack)) {
                        int extractAmount = Math.min(stack.getCount(), requiredCount);
                        inputHandler.extractItem(slot, extractAmount, false);
                        requiredCount -= extractAmount;
                    }
                }
                if (requiredCount <= 0) break;
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Progress", this.progress);
        tag.putBoolean("ShowPreview", this.showPreview);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.progress = tag.getInt("Progress");
        this.showPreview = tag.getBoolean("ShowPreview");
    }

    public boolean isShowPreview() {
        return this.showPreview;
    }

    public void togglePreview() {
        this.showPreview = !this.showPreview;
        this.setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_ALL);
        }
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable(this.getBlockState().getBlock().getDescriptionId());
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new CoreCrafterControllerMenu(containerId, playerInventory, this, this.data);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag, registries);
        return tag;
    }

    @Override
    public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt, HolderLookup.Provider registries) {
        CompoundTag tag = pkt.getTag();
        if (tag != null) {
            loadAdditional(tag, registries);
        }
    }
}