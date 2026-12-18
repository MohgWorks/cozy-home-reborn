package net.luckystudio.cozyhome.client.render;

import net.minecraft.client.model.geom.PartNames;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Mesh definitions of the original Cozy Home entity-style models (by LuckyOwl and DipChip). */
public final class CozyModels {
    private CozyModels() {
    }

    public static LayerDefinition chair() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();
        PartDefinition chair = modelPartData.addOrReplaceChild("chair", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition back = chair.addOrReplaceChild("back", CubeListBuilder.create().texOffs(28, 0).addBox(-6.0F, -16.0F, 1.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(4.0F, -14.0F, 0.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(8, 0).addBox(4.0F, -14.0F, 0.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.25F))
                .texOffs(0, 0).mirror().addBox(-6.0F, -14.0F, 0.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(8, 0).mirror().addBox(-6.0F, -14.0F, 0.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offsetAndRotation(0.0F, -10.0F, 4.0F, -0.1309F, 0.0F, 0.0F));

        PartDefinition seat = chair.addOrReplaceChild("seat", CubeListBuilder.create().texOffs(16, 16).addBox(-6.0F, 0.0F, -11.0F, 12.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, 5.0F));

        PartDefinition south_east_leg_outer_r1 = seat.addOrReplaceChild("south_east_leg_outer_r1", CubeListBuilder.create().texOffs(8, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.25F))
                .texOffs(0, 16).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0F, 2.0F, 0.0F, 0.0436F, 0.0F, 0.0436F));

        PartDefinition south_west_leg_outer_r1 = seat.addOrReplaceChild("south_west_leg_outer_r1", CubeListBuilder.create().texOffs(8, 16).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.25F)).mirror(false)
                .texOffs(0, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0436F, 0.0F, -0.0436F));

        PartDefinition north_west_leg_outer_r1 = seat.addOrReplaceChild("north_west_leg_outer_r1", CubeListBuilder.create().texOffs(8, 16).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.25F)).mirror(false)
                .texOffs(0, 16).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, 2.0F, -10.0F, -0.0436F, -0.0019F, -0.0436F));

        PartDefinition north_east_leg_outer_r1 = seat.addOrReplaceChild("north_east_leg_outer_r1", CubeListBuilder.create().texOffs(8, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.25F))
                .texOffs(0, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 2.0F, -10.0F, -0.0436F, 0.0F, 0.0436F));

        PartDefinition bb_main = modelPartData.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition west_cover_r1 = bb_main.addOrReplaceChild("west_cover_r1", CubeListBuilder.create().texOffs(20, 20).addBox(0.0F, 0.0F, -5.0F, 0.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -8.0F, 0.0F, 0.0F, 0.0F, -0.0436F));

        PartDefinition east_cover_r1 = bb_main.addOrReplaceChild("east_cover_r1", CubeListBuilder.create().texOffs(20, 20).addBox(-10.0F, 0.0F, -5.0F, 0.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0436F));

        PartDefinition back_cover_r1 = bb_main.addOrReplaceChild("back_cover_r1", CubeListBuilder.create().texOffs(40, 30).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0F, 5.0F, 0.0436F, 0.0F, 0.0F));

        PartDefinition front_cover_r1 = bb_main.addOrReplaceChild("front_cover_r1", CubeListBuilder.create().texOffs(0, 30).addBox(-5.0F, 0.0F, 0.0F, 10.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0F, -5.0F, -0.0436F, 0.0F, 0.0F));
        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition cushion() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition bb_main = modelPartData.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -11.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(-12, 11).addBox(-6.0F, -10.01F, -6.0F, 12.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition front_r1 = bb_main.addOrReplaceChild("front_r1", CubeListBuilder.create().texOffs(0, 23).addBox(-6.0F, 0.0F, 0.0F, 12.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, -6.0F, -0.0436F, 0.0F, 0.0F));

		PartDefinition east_r1 = bb_main.addOrReplaceChild("east_r1", CubeListBuilder.create().texOffs(0, 21).addBox(0.0F, 0.0F, -6.0F, 0.0F, 10.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -10.0F, 0.0F, 0.0F, 0.0F, 0.0436F));

		PartDefinition west_r1 = bb_main.addOrReplaceChild("west_r1", CubeListBuilder.create().texOffs(0, 21).addBox(0.0F, 0.0F, -6.0F, 0.0F, 10.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -10.0F, 0.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition south_r1 = bb_main.addOrReplaceChild("south_r1", CubeListBuilder.create().texOffs(0, 43).addBox(-6.0F, 0.0F, 0.0F, 12.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, 6.0F, 0.0436F, 0.0F, 0.0F));
		return LayerDefinition.create(modelData, 64, 64);
	}

    public static LayerDefinition sofa() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition dyeable = modelPartData.addOrReplaceChild("dyeable", CubeListBuilder.create().texOffs(48, 0).addBox(-7.0F, -3.0F, -16.0F, 14.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 19.0F, 7.0F));

		PartDefinition left_arm_r1 = dyeable.addOrReplaceChild("left_arm_r1", CubeListBuilder.create().texOffs(44, 14).addBox(-3.0F, -5.0F, -9.0F, 6.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, -5.0F, -8.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition right_arm_r1 = dyeable.addOrReplaceChild("right_arm_r1", CubeListBuilder.create().texOffs(44, 14).mirror().addBox(-3.0F, -5.0F, -9.0F, 6.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-9.0F, -5.0F, -8.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition head_r1 = dyeable.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -26.5F, -4.5F, 16.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(0, 16).addBox(-8.0F, -18.5F, -2.5F, 16.0F, 21.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, -0.5F, -0.1309F, 0.0F, 0.0F));

		PartDefinition frame = modelPartData.addOrReplaceChild("frame", CubeListBuilder.create().texOffs(54, 38).mirror().addBox(-27.0F, -10.0F, -9.0F, 3.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(54, 38).addBox(-10.0F, -10.0F, -9.0F, 3.0F, 8.0F, 16.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).mirror().addBox(-24.0F, -2.0F, -7.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(0, 0).addBox(-12.0F, -2.0F, -7.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-12.0F, -2.0F, 5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).mirror().addBox(-24.0F, -2.0F, 5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(0, 43).addBox(-24.0F, -7.0F, -9.0F, 14.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(17.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = frame.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 61).addBox(-8.0F, 2.5F, -2.5F, 16.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, -5.5F, 6.5F, -0.1309F, 0.0F, 0.0F));
		return LayerDefinition.create(modelData, 128, 128);
	}

    public static LayerDefinition sofaCushion() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition bb_main = modelPartData.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(40, 0).addBox(-5.0F, -10.0F, -1.0F, 10.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0F, 2.0F, -0.2618F, 0.0F, 0.0F));
		return LayerDefinition.create(modelData, 64, 64);
	}

    public static LayerDefinition couchCushion() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition bb_main = modelPartData.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(40, 0).addBox(-5.0F, -10.0F, -1.0F, 10.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0F, 1.0F, -0.3927F, 0.0F, 0.0F));
		return LayerDefinition.create(modelData, 64, 64);
	}

    public static LayerDefinition wallClock() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition hour_hand = modelPartData.addOrReplaceChild("hour_hand", CubeListBuilder.create().texOffs(28, 3).addBox(-0.5F, -2.5F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 16.0F, 7.16F));

		PartDefinition minute_hand = modelPartData.addOrReplaceChild("minute_hand", CubeListBuilder.create().texOffs(26, 2).addBox(-0.5F, -3.5F, -0.17F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 16.0F, 7.0F));

		PartDefinition bb_main = modelPartData.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -14.0F, 7.0F, 12.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(26, 0).addBox(-0.5F, -8.5F, 6.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 13).addBox(-4.0F, -12.0F, 7.4F, 8.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 21).addBox(-3.5F, -11.5F, 7.3F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(15, 14).addBox(-4.0F, -4.0F, 7.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(18, 14).addBox(4.0F, -12.0F, 7.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 14).addBox(-4.0F, -12.0F, 7.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 28).addBox(-6.0F, -16.0F, 7.0F, 12.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 30).addBox(-6.0F, -2.0F, 7.0F, 12.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(24, 16).addBox(-8.0F, -16.0F, 7.0F, 2.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(28, 16).mirror().addBox(6.0F, -16.0F, 7.0F, 2.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition frame_top_r1 = bb_main.addOrReplaceChild("frame_top_r1", CubeListBuilder.create().texOffs(15, 13).addBox(-4.0F, 0.0F, -0.5F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.0F, 7.5F, 0.0F, 0.0F, -3.1416F));
		return LayerDefinition.create(modelData, 32, 32);
	}

    public static LayerDefinition grandfatherClock() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition main = modelPartData.addOrReplaceChild("main", CubeListBuilder.create().texOffs(56, 95).addBox(-5.0F, -15.0F, 2.5F, 10.0F, 8.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(56, 73).addBox(-7.0F, -15.0F, 0.5F, 14.0F, 8.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-7.0F, -7.0F, 0.5F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(42, 11).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 73).addBox(-7.0F, 7.0F, 0.5F, 14.0F, 28.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(27, 44).addBox(-6.0F, 7.0F, 12.5F, 12.0F, 28.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(53, 35).addBox(5.0F, 7.0F, 2.5F, 1.0F, 28.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(75, 35).addBox(-6.0F, 7.0F, 2.5F, 1.0F, 28.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(0, 44).addBox(-6.0F, 7.0F, 1.5F, 12.0F, 28.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 28).addBox(-7.0F, 35.0F, 0.5F, 14.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(97, 45).addBox(-4.0F, 10.0F, 1.5F, 8.0F, 22.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(42, 0).addBox(-4.5F, -4.5F, 0.4F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 9).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(68, 14).addBox(-1.0F, -1.0F, 0.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(78, 14).addBox(-1.0F, 3.0F, 6.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(68, 0).addBox(-3.0F, -3.0F, 4.5F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -13.0F, -7.5F));

		PartDefinition min_hand = modelPartData.addOrReplaceChild("min_hand", CubeListBuilder.create().texOffs(48, 9).addBox(-0.5F, -4.5F, 0.0F, 1.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -13.0F, -7.5F));

		PartDefinition hour_hand = modelPartData.addOrReplaceChild("hour_hand", CubeListBuilder.create().texOffs(50, 10).addBox(-0.5F, -3.5F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -13.0F, -7.5F));

		PartDefinition pendulum = modelPartData.addOrReplaceChild("pendulum", CubeListBuilder.create().texOffs(60, 0).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 20.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 0.0F));
		return LayerDefinition.create(modelData, 128, 128);
	}

    public static LayerDefinition telescope() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition holder = modelPartData.addOrReplaceChild("holder", CubeListBuilder.create().texOffs(0, 29).addBox(-3.0F, -2.5F, -1.5F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(16, 19).addBox(-1.5F, 0.5F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 19.0F, 0.0F));

		PartDefinition head = holder.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 16).addBox(-1.5F, -5.5F, -10.2F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-2.5F, -6.5F, -0.3F, 5.0F, 5.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(21, -10).addBox(0.0F, -2.5F, -4.8F, 0.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.5F, -0.2F));
		return LayerDefinition.create(modelData, 64, 64);
	}
}
