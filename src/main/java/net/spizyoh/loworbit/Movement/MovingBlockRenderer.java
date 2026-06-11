package net.spizyoh.loworbit.Movement;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;

public class MovingBlockRenderer extends EntityRenderer<MovingBlock> {

    private final BlockRenderDispatcher blockRenderer;

    public MovingBlockRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
        this.blockRenderer = Minecraft.getInstance().getBlockRenderer();
    }
    @Override
    public void render(MovingBlock entity, float yaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {

        BlockState state = entity.getBlockState();
        if (state == null || state.getRenderShape() == RenderShape.INVISIBLE) return;

        poseStack.pushPose();

        poseStack.translate(0.0, 0.0, 0.0);

        blockRenderer.renderSingleBlock(
                state,
                poseStack,
                bufferSource,
                packedLight,
                OverlayTexture.NO_OVERLAY
        );
        poseStack.popPose();
        super.render(entity, yaw, partialTick, poseStack, bufferSource, packedLight);

    }

    @Override
    public ResourceLocation getTextureLocation(MovingBlock entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }



}
