package net.luckystudio.cozyhome.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.luckystudio.cozyhome.block.custom.clocks.grandfather_clock.GrandfatherClockBlock;
import net.luckystudio.cozyhome.block.custom.clocks.grandfather_clock.GrandfatherClockBlockEntity;
import net.luckystudio.cozyhome.block.custom.clocks.wall_clock.WallClockBlock;
import net.luckystudio.cozyhome.block.custom.clocks.wall_clock.WallClockBlockEntity;
import net.luckystudio.cozyhome.block.custom.telescope.TelescopeBlock;
import net.luckystudio.cozyhome.block.custom.telescope.TelescopeBlockEntity;
import net.luckystudio.cozyhome.block.util.ModProperties;
import net.luckystudio.cozyhome.block.util.enums.TripleTallBlock;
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
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/** Renderers for wall clocks, grandfather clocks and the telescope. */
public final class ClockAndTelescopeRenderers {
    private static final float DEG = (float) Math.PI / 180.0F;

    private ClockAndTelescopeRenderers() {
    }

    // ---------------------------------------------------------------- wall clock

    public static class WallClockState extends BlockEntityRenderState {
        public Identifier texture;
        public float rotation;
        public float hour;
        public float minute;
    }

    public static class WallClock implements BlockEntityRenderer<WallClockBlockEntity, WallClockState> {
        private final AnimatedPartsModel model = wallClockModel();

        static AnimatedPartsModel wallClockModel() {
            return new AnimatedPartsModel(CozyModels.wallClock().bakeRoot(), "hour_hand", "minute_hand");
        }

        public WallClock(BlockEntityRendererProvider.Context context) {
        }

        @Override
        public WallClockState createRenderState() {
            return new WallClockState();
        }

        @Override
        public void extractRenderState(WallClockBlockEntity entity, WallClockState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
            BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPosition, breakProgress);
            state.texture = CozyTextures.wallClock(((WallClockBlock) entity.getBlockState().getBlock()).getClockType());
            state.rotation = ModProperties.setSeatRotationFromFacing(entity.getBlockState());
            state.hour = Mth.lerp(partialTicks, entity.lastHourHandAngle, entity.currentHourHandAngle) * DEG;
            state.minute = Mth.lerp(partialTicks, entity.lastMinuteHandAngle, entity.currentMinuteHandAngle) * DEG;
        }

        @Override
        public void submit(WallClockState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
            submitWallClock(this.model, state.texture, state.hour, state.minute, state.lightCoords, OverlayTexture.NO_OVERLAY, poseStack, collector, state.rotation);
        }

        static void submitWallClock(AnimatedPartsModel model, Identifier texture, float hour, float minute, int light, int overlay, PoseStack poseStack, SubmitNodeCollector collector, float rotation) {
            poseStack.pushPose();
            poseStack.translate(0.5, 1.5, 0.5);
            poseStack.rotateDegrees(Axis.XP, 180);
            poseStack.rotateDegrees(Axis.YP, rotation);
            collector.submitModel(model, AnimatedPartsModel.Pose.z(hour, minute), poseStack, RenderTypes.entityCutoutZOffset(texture), light, overlay, -1, null, 0);
            poseStack.popPose();
        }
    }

    // ---------------------------------------------------------------- grandfather clock

    public static class GrandfatherClockState extends BlockEntityRenderState {
        public boolean top;
        public Identifier texture;
        public float rotation;
        public float hour;
        public float minute;
        public float pendulum;
    }

    public static class GrandfatherClock implements BlockEntityRenderer<GrandfatherClockBlockEntity, GrandfatherClockState> {
        private final AnimatedPartsModel model = new AnimatedPartsModel(CozyModels.grandfatherClock().bakeRoot(), "hour_hand", "min_hand", "pendulum");

        public GrandfatherClock(BlockEntityRendererProvider.Context context) {
        }

        @Override
        public GrandfatherClockState createRenderState() {
            return new GrandfatherClockState();
        }

        @Override
        public void extractRenderState(GrandfatherClockBlockEntity entity, GrandfatherClockState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
            BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPosition, breakProgress);
            var blockState = entity.getBlockState();
            state.top = blockState.getValue(ModProperties.TRIPLE_TALL_BLOCK) == TripleTallBlock.TOP;
            state.texture = CozyTextures.grandfatherClock(((GrandfatherClockBlock) blockState.getBlock()).getGrandfatherClockType(), blockState.getValue(BlockStateProperties.TRIGGERED));
            state.rotation = ModProperties.setSeatRotationFromRotation(blockState);
            state.hour = Mth.lerp(partialTicks, entity.lastHourHandAngle, entity.currentHourHandAngle) * DEG;
            state.minute = Mth.lerp(partialTicks, entity.lastMinuteHandAngle, entity.currentMinuteHandAngle) * DEG;
            state.pendulum = Mth.lerp(partialTicks, entity.lastPendulumAngle, entity.currentPendulumAngle) * DEG;
        }

        @Override
        public void submit(GrandfatherClockState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
            if (!state.top) return;
            poseStack.pushPose();
            poseStack.translate(0.5, -0.5, 0.5);
            poseStack.rotateDegrees(Axis.XP, 180);
            poseStack.rotateDegrees(Axis.YP, state.rotation);
            collector.submitModel(this.model, AnimatedPartsModel.Pose.z(state.hour, state.minute, state.pendulum), poseStack, RenderTypes.entityCutoutZOffset(state.texture), state.lightCoords, OverlayTexture.NO_OVERLAY, -1, null, 0);
            poseStack.popPose();
        }

        @Override
        public boolean shouldRenderOffScreen() {
            return true;
        }
    }

    // ---------------------------------------------------------------- telescope

    public static class TelescopeState extends BlockEntityRenderState {
        public float facing;
        public float yaw;
        public float pitch;
    }

    public static class Telescope implements BlockEntityRenderer<TelescopeBlockEntity, TelescopeState> {
        private final AnimatedPartsModel model = new AnimatedPartsModel(CozyModels.telescope().bakeRoot(), "holder", "holder/head");

        public Telescope(BlockEntityRendererProvider.Context context) {
        }

        @Override
        public TelescopeState createRenderState() {
            return new TelescopeState();
        }

        @Override
        public void extractRenderState(TelescopeBlockEntity entity, TelescopeState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
            BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPosition, breakProgress);
            state.facing = switch (entity.getBlockState().getValue(TelescopeBlock.FACING)) {
                case SOUTH -> 180;
                case WEST -> -90;
                case EAST -> 90;
                default -> 0;
            };
            state.yaw = entity.getYRot();
            state.pitch = entity.getPitch();
        }

        @Override
        public void submit(TelescopeState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
            poseStack.pushPose();
            poseStack.translate(0.5, 2.5, 0.5);
            poseStack.rotateDegrees(Axis.XP, 180);
            poseStack.rotateDegrees(Axis.YP, state.facing);
            AnimatedPartsModel.Pose pose = new AnimatedPartsModel.Pose(new float[][]{{0, state.yaw * DEG, 0}, {state.pitch * DEG, 0, 0}});
            collector.submitModel(this.model, pose, poseStack, RenderTypes.entityCutout(CozyTextures.telescope()), state.lightCoords, OverlayTexture.NO_OVERLAY, -1, null, 0);
            poseStack.popPose();
        }

        @Override
        public boolean shouldRenderOffScreen() {
            return true;
        }
    }
}
