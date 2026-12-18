package net.luckystudio.cozyhome.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.luckystudio.cozyhome.block.custom.seatable.chairs.ChairBlock;
import net.luckystudio.cozyhome.block.custom.seatable.chairs.ChairBlockEntity;
import net.luckystudio.cozyhome.block.custom.seatable.couches.CouchBlockEntity;
import net.luckystudio.cozyhome.block.custom.seatable.sofas.SofaBlock;
import net.luckystudio.cozyhome.block.custom.seatable.sofas.SofaBlockEntity;
import net.luckystudio.cozyhome.block.util.ModProperties;
import net.luckystudio.cozyhome.util.ModColorHandler;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/** Renderers for chairs, sofas and couches (frame models plus the optional cushion). */
public final class SeatBlockEntityRenderers {
    private SeatBlockEntityRenderers() {
    }

    public static class CushionState extends BlockEntityRenderState {
        public float rotation;
        public double offsetX;
        public double offsetZ;
        public @Nullable Identifier cushionTexture;
        public int cushionColor = -1;
    }

    static void extractCushion(ItemStack stack, CushionState state) {
        state.cushionTexture = CozyTextures.cushion(stack);
        state.cushionColor = ModColorHandler.getItemColor(stack, CozyTextures.DEFAULT_FABRIC_COLOR);
    }

    static void submitCushion(ModelPart cushion, CushionState state, PoseStack poseStack, SubmitNodeCollector collector) {
        if (state.cushionTexture != null) {
            collector.submitModelPart(cushion, poseStack, RenderTypes.entityCutoutZOffset(state.cushionTexture), state.lightCoords, OverlayTexture.NO_OVERLAY, null, state.cushionColor);
        }
    }

    // ---------------------------------------------------------------- chairs

    public static class ChairState extends CushionState {
        public Identifier texture;
    }

    public static class Chair implements BlockEntityRenderer<ChairBlockEntity, ChairState> {
        private final ModelPart chair = CozyModels.chair().bakeRoot();
        private final ModelPart cushion = CozyModels.cushion().bakeRoot();

        public Chair(BlockEntityRendererProvider.Context context) {
        }

        @Override
        public ChairState createRenderState() {
            return new ChairState();
        }

        @Override
        public void extractRenderState(ChairBlockEntity entity, ChairState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
            BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPosition, breakProgress);
            var blockState = entity.getBlockState();
            ChairBlock block = (ChairBlock) blockState.getBlock();
            state.texture = CozyTextures.chair(block.getChairType(), blockState.getValue(BlockStateProperties.TRIGGERED));
            state.rotation = ModProperties.setSeatRotationFromRotation(blockState);

            // Slide in and out when the chair is tucked under a table
            if (blockState.getValue(ChairBlock.TUCKED)) {
                entity.currentOffset = Math.min(entity.currentOffset + 0.1F * partialTicks, 0.625F);
            } else {
                entity.currentOffset = Math.max(entity.currentOffset - 0.1F * partialTicks, 0.0F);
            }
            int rot = blockState.getValue(ChairBlock.ROTATION);
            state.offsetX = 0;
            state.offsetZ = 0;
            switch (rot) {
                case 0 -> state.offsetZ = -entity.currentOffset;
                case 4 -> state.offsetX = entity.currentOffset;
                case 8 -> state.offsetZ = entity.currentOffset;
                case 12 -> state.offsetX = -entity.currentOffset;
                default -> {
                }
            }
            extractCushion(entity.getTheItem(), state);
        }

        @Override
        public void submit(ChairState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
            poseStack.pushPose();
            poseStack.translate(0.5 + state.offsetX, 1.5, 0.5 + state.offsetZ);
            poseStack.rotateDegrees(Axis.XP, 180);
            poseStack.rotateDegrees(Axis.YP, state.rotation);
            collector.submitModelPart(this.chair, poseStack, RenderTypes.entityCutoutZOffset(state.texture), state.lightCoords, OverlayTexture.NO_OVERLAY, null);
            submitCushion(this.cushion, state, poseStack, collector);
            poseStack.popPose();
        }
    }

    // ---------------------------------------------------------------- sofas

    public static class SofaState extends CushionState {
        public Identifier texture;
        public int color;
    }

    public static class Sofa implements BlockEntityRenderer<SofaBlockEntity, SofaState> {
        private final ModelPart sofa = CozyModels.sofa().bakeRoot();
        private final ModelPart cushion = CozyModels.sofaCushion().bakeRoot();

        public Sofa(BlockEntityRendererProvider.Context context) {
        }

        @Override
        public SofaState createRenderState() {
            return new SofaState();
        }

        @Override
        public void extractRenderState(SofaBlockEntity entity, SofaState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
            BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPosition, breakProgress);
            var blockState = entity.getBlockState();
            state.texture = CozyTextures.sofa(((SofaBlock) blockState.getBlock()).getSofaType());
            state.rotation = ModProperties.setSeatRotationFromRotation(blockState);
            state.color = ModColorHandler.getBlockColor(entity, CozyTextures.DEFAULT_FABRIC_COLOR);
            extractCushion(entity.getTheItem(), state);
        }

        @Override
        public void submit(SofaState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
            submitSofa(this.sofa, state.texture, state.color, state.lightCoords, OverlayTexture.NO_OVERLAY, poseStack, collector, state.rotation);
            poseStack.pushPose();
            poseStack.translate(0.5, 1.5, 0.5);
            poseStack.rotateDegrees(Axis.XP, 180);
            poseStack.rotateDegrees(Axis.YP, state.rotation);
            submitCushion(this.cushion, state, poseStack, collector);
            poseStack.popPose();
        }

        static void submitSofa(ModelPart sofa, Identifier texture, int color, int light, int overlay, PoseStack poseStack, SubmitNodeCollector collector, float rotation) {
            poseStack.pushPose();
            poseStack.translate(0.5, 1.5, 0.5);
            poseStack.rotateDegrees(Axis.XP, 180);
            poseStack.rotateDegrees(Axis.YP, rotation);
            collector.submitModelPart(sofa.getChild("frame"), poseStack, RenderTypes.entityCutoutZOffset(texture), light, overlay, null);
            collector.submitModelPart(sofa.getChild("dyeable"), poseStack, RenderTypes.entityCutout(texture), light, overlay, null, color);
            poseStack.popPose();
        }
    }

    // ---------------------------------------------------------------- couches (block model frame, cushion drawn here)

    public static class Couch implements BlockEntityRenderer<CouchBlockEntity, CushionState> {
        private final ModelPart cushion = CozyModels.couchCushion().bakeRoot();

        public Couch(BlockEntityRendererProvider.Context context) {
        }

        @Override
        public CushionState createRenderState() {
            return new CushionState();
        }

        @Override
        public void extractRenderState(CouchBlockEntity entity, CushionState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
            BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPosition, breakProgress);
            state.rotation = ModProperties.setSeatRotationFromShape(entity.getBlockState()) + 180;
            extractCushion(entity.getTheItem(), state);
        }

        @Override
        public void submit(CushionState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
            if (state.cushionTexture == null) return;
            poseStack.pushPose();
            poseStack.translate(0.5, 1.5, 0.5);
            poseStack.rotateDegrees(Axis.XP, 180);
            poseStack.rotateDegrees(Axis.YP, state.rotation);
            submitCushion(this.cushion, state, poseStack, collector);
            poseStack.popPose();
        }
    }
}
