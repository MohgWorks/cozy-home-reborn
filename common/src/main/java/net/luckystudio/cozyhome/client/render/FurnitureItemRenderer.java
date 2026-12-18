package net.luckystudio.cozyhome.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.luckystudio.cozyhome.util.ModColorHandler;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

/** Item renderer for furniture drawn with entity-style models: chairs, sofas and wall clocks. */
public class FurnitureItemRenderer implements SpecialModelRenderer<Integer> {
    private final Kind kind;
    private final Identifier texture;
    private final ModelPart model;
    private final @Nullable AnimatedPartsModel clockModel;

    public FurnitureItemRenderer(Kind kind, Identifier texture) {
        this.kind = kind;
        this.texture = texture;
        this.model = switch (kind) {
            case CHAIR -> CozyModels.chair().bakeRoot();
            case SOFA -> CozyModels.sofa().bakeRoot();
            case WALL_CLOCK -> CozyModels.wallClock().bakeRoot();
        };
        this.clockModel = kind == Kind.WALL_CLOCK ? new AnimatedPartsModel(this.model, "hour_hand", "minute_hand") : null;
    }

    @Override
    public @Nullable Integer extractArgument(ItemStack stack) {
        return this.kind == Kind.SOFA ? ModColorHandler.getItemColor(stack, CozyTextures.DEFAULT_FABRIC_COLOR) : null;
    }

    private void applyTransform(PoseStack poseStack) {
        if (this.kind == Kind.WALL_CLOCK) {
            poseStack.translate(0.5, 1.5, 0.5);
            poseStack.rotateDegrees(Axis.XP, 180);
        } else {
            poseStack.translate(0.5, 1.125, 0.5);
            poseStack.rotateDegrees(Axis.XP, 180);
            poseStack.scale(0.85F, 0.85F, 0.85F);
        }
    }

    @Override
    public void submit(@Nullable Integer color, PoseStack poseStack, SubmitNodeCollector collector, int light, int overlay, boolean hasFoil, int outlineColor) {
        poseStack.pushPose();
        applyTransform(poseStack);
        switch (this.kind) {
            case CHAIR -> collector.submitModelPart(this.model, poseStack, RenderTypes.entityCutoutZOffset(this.texture), light, overlay, null, -1, outlineColor);
            case SOFA -> {
                collector.submitModelPart(this.model.getChild("frame"), poseStack, RenderTypes.entityCutoutZOffset(this.texture), light, overlay, null, -1, outlineColor);
                collector.submitModelPart(this.model.getChild("dyeable"), poseStack, RenderTypes.entityCutout(this.texture), light, overlay, null,
                        color == null ? CozyTextures.DEFAULT_FABRIC_COLOR : color, outlineColor);
            }
            case WALL_CLOCK -> collector.submitModel(this.clockModel, AnimatedPartsModel.Pose.z(0, 0), poseStack,
                    RenderTypes.entityCutoutZOffset(this.texture), light, overlay, -1, null, outlineColor);
        }
        poseStack.popPose();
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        PoseStack poseStack = new PoseStack();
        applyTransform(poseStack);
        this.model.getExtentsForGui(poseStack, output);
    }

    public enum Kind implements StringRepresentable {
        CHAIR("chair"), SOFA("sofa"), WALL_CLOCK("wall_clock");

        public static final Codec<Kind> CODEC = StringRepresentable.fromEnum(Kind::values);
        private final String name;

        Kind(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }
    }

    public record Unbaked(Kind kind, Identifier texture) implements SpecialModelRenderer.Unbaked<Integer> {
        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                Kind.CODEC.fieldOf("kind").forGetter(Unbaked::kind),
                Identifier.CODEC.fieldOf("texture").forGetter(Unbaked::texture)
        ).apply(i, Unbaked::new));

        @Override
        public SpecialModelRenderer<Integer> bake(SpecialModelRenderer.BakingContext context) {
            return new FurnitureItemRenderer(this.kind, this.texture);
        }

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
