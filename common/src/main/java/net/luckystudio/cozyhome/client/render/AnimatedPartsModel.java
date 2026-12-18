package net.luckystudio.cozyhome.client.render;

import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.rendertype.RenderTypes;

/**
 * A model whose named parts get rotations from the submitted state. Rendering is deferred in 26.4,
 * so poses must be applied in setupAnim rather than before submitting.
 */
public class AnimatedPartsModel extends Model<AnimatedPartsModel.Pose> {
    private final ModelPart[] parts;

    /** paths: each entry is a slash-separated child path from the root, e.g. "holder/head". */
    public AnimatedPartsModel(ModelPart root, String... paths) {
        super(root, RenderTypes::entityCutoutZOffset);
        this.parts = new ModelPart[paths.length];
        for (int i = 0; i < paths.length; i++) {
            ModelPart part = root;
            for (String name : paths[i].split("/")) {
                part = part.getChild(name);
            }
            this.parts[i] = part;
        }
    }

    @Override
    public void setupAnim(Pose pose) {
        super.setupAnim(pose);
        for (int i = 0; i < this.parts.length && i < pose.angles().length; i++) {
            float[] a = pose.angles()[i];
            this.parts[i].xRot += a[0];
            this.parts[i].yRot += a[1];
            this.parts[i].zRot += a[2];
        }
    }

    /** angles[i] = {xRot, yRot, zRot} added to part i, in radians. */
    public record Pose(float[][] angles) {
        public static Pose z(float... zRots) {
            float[][] a = new float[zRots.length][];
            for (int i = 0; i < zRots.length; i++) a[i] = new float[]{0, 0, zRots[i]};
            return new Pose(a);
        }
    }
}
