package org.mob.to_the_sky_2_core.block.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.mob.to_the_sky_2_core.block.custom.multiblock.CoreCrafterControllerBlock;
import org.mob.to_the_sky_2_core.block.entity.multiblock.CoreCrafterControllerBlockEntity;

import java.util.Map;

public class CoreCrafterControllerRenderer implements BlockEntityRenderer<CoreCrafterControllerBlockEntity> {

    public CoreCrafterControllerRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(CoreCrafterControllerBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        BlockState state = blockEntity.getBlockState();

        if (blockEntity.showPreview && !state.getValue(CoreCrafterControllerBlock.FORMED)) {
            if (state.getBlock() instanceof CoreCrafterControllerBlock controllerBlock) {
                Direction facing = state.getValue(CoreCrafterControllerBlock.FACING);

                Map<BlockPos, BlockState> preview = controllerBlock.getTier().getPattern().getPreviewOffsets(facing);
                BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();

                for (Map.Entry<BlockPos, BlockState> entry : preview.entrySet()) {
                    BlockPos offset = entry.getKey();

                    poseStack.pushPose();
                    poseStack.translate(offset.getX(), offset.getY(), offset.getZ());
                    poseStack.translate(0.1, 0.1, 0.1);
                    poseStack.scale(0.8f, 0.8f, 0.8f);

                    dispatcher.renderSingleBlock(
                            entry.getValue(),
                            poseStack,
                            bufferSource,
                            15728880,
                            OverlayTexture.NO_OVERLAY,
                            ModelData.EMPTY,
                            null
                    );

                    poseStack.popPose();
                }
            }
        }
    }
}