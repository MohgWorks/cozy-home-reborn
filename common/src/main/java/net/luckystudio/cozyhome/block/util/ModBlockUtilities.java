package net.luckystudio.cozyhome.block.util;

import net.luckystudio.cozyhome.block.util.enums.ContainsBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

import java.util.List;
import java.util.function.ToIntFunction;

public class ModBlockUtilities {

    // Returning a light level if the block contain LAVA
    public static ToIntFunction<BlockState> createLightLevelFromContainsBlockState(int litLevel) {
        return state -> state.getValue(ModProperties.CONTAINS) == ContainsBlock.LAVA ? litLevel : 0;
    }

    public static void tryMelt(BlockState state, Level world, BlockPos pos, BlockState getMeltedState) {
        if (world.getBrightness(LightLayer.BLOCK, pos) > 11 - state.getLightDampening()) {
            if (world.environmentAttributes().getValue(net.minecraft.world.attribute.EnvironmentAttributes.WATER_EVAPORATES, pos)) {
                world.removeBlock(pos, false);
            } else {
                world.setBlockAndUpdate(pos, getMeltedState);
                world.neighborChanged(pos, getMeltedState.getBlock(), null);
            }
        }
    }

    public static void tryFreezeWater(BlockState state, ServerLevel world, BlockPos pos, BlockState getFrozenState) {
        // Check if the block is water
        Biome biome = world.getBiome(pos).value();
        if (world.getBrightness(LightLayer.BLOCK, pos) <= 11 - state.getLightDampening() && biome.coldEnoughToSnow(pos, world.getSeaLevel())) {
            if (world.environmentAttributes().getValue(net.minecraft.world.attribute.EnvironmentAttributes.WATER_EVAPORATES, pos)) {
                world.removeBlock(pos, false);
            } else {
                world.setBlockAndUpdate(pos, getFrozenState);
                world.neighborChanged(pos, getFrozenState.getBlock(), null);
            }
        }
    }


    public static boolean isEntityObstructing(Level world, BlockPos pos) {
        AABB box = new AABB(pos);
        List<Entity> entitiesBelow = world.getEntitiesOfClass(Entity.class, box, entity -> true);
        return !entitiesBelow.isEmpty();
    }

    public static boolean canPlaceBelow(Level world, BlockPos pos) {
        return pos.below().getY() > world.getMinY() + 1 && world.getBlockState(pos.below()).canBeReplaced();
    }


    /** Server-side damage helper (Entity.damage was replaced by hurtServer, which needs a ServerLevel). */
    public static void hurt(Entity entity, Level level, net.minecraft.world.damagesource.DamageSource source, float amount) {
        if (level instanceof ServerLevel serverLevel) {
            entity.hurtServer(serverLevel, source, amount);
        }
    }
}
