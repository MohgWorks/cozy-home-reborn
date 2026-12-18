package net.luckystudio.cozyhome.client;

import net.luckystudio.cozyhome.CozyHome;
import net.luckystudio.cozyhome.block.custom.lamps.AbstractLampBlock;
import net.luckystudio.cozyhome.block.custom.seatable.couches.CouchBlock;
import net.luckystudio.cozyhome.block.util.ModProperties;
import net.luckystudio.cozyhome.block.util.enums.ContainsBlock;
import net.luckystudio.cozyhome.client.render.CozyTextures;
import net.luckystudio.cozyhome.util.ModColorHandler;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;

/** Block tints: water colour for blocks holding liquid, dye colour for couches and lamps. */
public final class CozyTints {
    private CozyTints() {
    }

    /** Liquid tint: biome water colour when the block holds water. */
    public static final BlockTintSource CONTAINS_WATER = new BlockTintSource() {
        @Override
        public int color(BlockState state) {
            return CozyTextures.DEFAULT_FABRIC_COLOR;
        }

        @Override
        public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
            if (state.hasProperty(ModProperties.CONTAINS) && state.getValue(ModProperties.CONTAINS) == ContainsBlock.WATER) {
                return BiomeColors.getAverageWaterColor(level, pos);
            }
            return CozyTextures.DEFAULT_FABRIC_COLOR;
        }

        @Override
        public Set<Property<?>> relevantProperties() {
            return Set.of(ModProperties.CONTAINS);
        }
    };

    /** Dyed furniture tint, read from the block entity's dyed colour component. */
    public static final BlockTintSource DYED_BLOCK_ENTITY = new BlockTintSource() {
        @Override
        public int color(BlockState state) {
            return CozyTextures.DEFAULT_FABRIC_COLOR;
        }

        @Override
        public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
            return ModColorHandler.getBlockColor(level.getBlockEntity(pos), CozyTextures.DEFAULT_FABRIC_COLOR);
        }
    };

    public static void register(BiConsumer<List<BlockTintSource>, Block[]> registrar) {
        List<Block> liquid = new ArrayList<>();
        List<Block> dyed = new ArrayList<>();
        for (Block block : BuiltInRegistries.BLOCK) {
            if (!BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals(CozyHome.MOD_ID)) continue;
            if (block.defaultBlockState().hasProperty(ModProperties.CONTAINS)) liquid.add(block);
            if (block instanceof CouchBlock || block instanceof AbstractLampBlock) dyed.add(block);
        }
        registrar.accept(List.of(CONTAINS_WATER), liquid.toArray(Block[]::new));
        registrar.accept(List.of(DYED_BLOCK_ENTITY), dyed.toArray(Block[]::new));
    }
}
