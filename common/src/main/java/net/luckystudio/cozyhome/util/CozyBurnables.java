package net.luckystudio.cozyhome.util;

import net.luckystudio.cozyhome.block.ModBlocks;
import net.minecraft.world.level.block.Block;


/** Fuel burn times and fire spread values (from the original ModFuels and ModFlammableBlocks). */
public final class CozyBurnables {
    private CozyBurnables() {
    }

    public interface FlammableSink {
        void add(Block block, int burnOdds, int igniteOdds);
    }

    /** Burn time in ticks by block id; applied as the cooking_fuel item component. */
    public static final java.util.Map<String, Integer> FUEL_TICKS = new java.util.HashMap<>();

    static {
        FUEL_TICKS.put("oak_table", 300);
        FUEL_TICKS.put("spruce_table", 300);
        FUEL_TICKS.put("birch_table", 300);
        FUEL_TICKS.put("jungle_table", 300);
        FUEL_TICKS.put("acacia_table", 300);
        FUEL_TICKS.put("dark_oak_table", 300);
        FUEL_TICKS.put("mangrove_table", 300);
        FUEL_TICKS.put("cherry_table", 300);
        FUEL_TICKS.put("bamboo_table", 300);
        FUEL_TICKS.put("oak_chair", 150);
        FUEL_TICKS.put("spruce_chair", 150);
        FUEL_TICKS.put("birch_chair", 150);
        FUEL_TICKS.put("jungle_chair", 150);
        FUEL_TICKS.put("acacia_chair", 150);
        FUEL_TICKS.put("dark_oak_chair", 150);
        FUEL_TICKS.put("mangrove_chair", 150);
        FUEL_TICKS.put("cherry_chair", 150);
        FUEL_TICKS.put("bamboo_chair", 150);
        FUEL_TICKS.put("oak_wall_clock", 60);
        FUEL_TICKS.put("spruce_wall_clock", 60);
        FUEL_TICKS.put("birch_wall_clock", 60);
        FUEL_TICKS.put("jungle_wall_clock", 60);
        FUEL_TICKS.put("acacia_wall_clock", 60);
        FUEL_TICKS.put("dark_oak_wall_clock", 60);
        FUEL_TICKS.put("mangrove_wall_clock", 60);
        FUEL_TICKS.put("cherry_wall_clock", 60);
        FUEL_TICKS.put("bamboo_wall_clock", 60);
        FUEL_TICKS.put("oak_grandfather_clock", 900);
        FUEL_TICKS.put("spruce_grandfather_clock", 900);
        FUEL_TICKS.put("birch_grandfather_clock", 900);
        FUEL_TICKS.put("jungle_grandfather_clock", 900);
        FUEL_TICKS.put("acacia_grandfather_clock", 900);
        FUEL_TICKS.put("dark_oak_grandfather_clock", 900);
        FUEL_TICKS.put("mangrove_grandfather_clock", 900);
        FUEL_TICKS.put("cherry_grandfather_clock", 900);
        FUEL_TICKS.put("bamboo_grandfather_clock", 900);
        FUEL_TICKS.put("oak_sofa", 600);
        FUEL_TICKS.put("spruce_sofa", 600);
        FUEL_TICKS.put("birch_sofa", 600);
        FUEL_TICKS.put("jungle_sofa", 600);
        FUEL_TICKS.put("acacia_sofa", 600);
        FUEL_TICKS.put("dark_oak_sofa", 600);
        FUEL_TICKS.put("mangrove_sofa", 600);
        FUEL_TICKS.put("cherry_sofa", 600);
        FUEL_TICKS.put("bamboo_sofa", 600);
        FUEL_TICKS.put("oak_desk", 300);
        FUEL_TICKS.put("spruce_desk", 300);
        FUEL_TICKS.put("birch_desk", 300);
        FUEL_TICKS.put("jungle_desk", 300);
        FUEL_TICKS.put("acacia_desk", 300);
        FUEL_TICKS.put("dark_oak_desk", 300);
        FUEL_TICKS.put("mangrove_desk", 300);
        FUEL_TICKS.put("cherry_desk", 300);
        FUEL_TICKS.put("bamboo_desk", 300);
        FUEL_TICKS.put("oak_drawer", 300);
        FUEL_TICKS.put("spruce_drawer", 300);
        FUEL_TICKS.put("birch_drawer", 300);
        FUEL_TICKS.put("jungle_drawer", 300);
        FUEL_TICKS.put("acacia_drawer", 300);
        FUEL_TICKS.put("dark_oak_drawer", 300);
        FUEL_TICKS.put("mangrove_drawer", 300);
        FUEL_TICKS.put("cherry_drawer", 300);
        FUEL_TICKS.put("bamboo_drawer", 300);
        FUEL_TICKS.put("oak_wall_mirror", 100);
        FUEL_TICKS.put("spruce_wall_mirror", 100);
        FUEL_TICKS.put("birch_wall_mirror", 100);
        FUEL_TICKS.put("jungle_wall_mirror", 100);
        FUEL_TICKS.put("acacia_wall_mirror", 100);
        FUEL_TICKS.put("dark_oak_wall_mirror", 100);
        FUEL_TICKS.put("mangrove_wall_mirror", 100);
        FUEL_TICKS.put("cherry_wall_mirror", 100);
        FUEL_TICKS.put("bamboo_wall_mirror", 100);
        FUEL_TICKS.put("oak_large_stump", 100);
        FUEL_TICKS.put("spruce_large_stump", 100);
        FUEL_TICKS.put("birch_large_stump", 100);
        FUEL_TICKS.put("jungle_large_stump", 100);
        FUEL_TICKS.put("acacia_large_stump", 100);
        FUEL_TICKS.put("dark_oak_large_stump", 100);
        FUEL_TICKS.put("mangrove_large_stump", 100);
        FUEL_TICKS.put("cherry_large_stump", 100);
        FUEL_TICKS.put("bamboo_large_stump", 100);
    }

    /** Adds the cooking fuel component when the block's item burns. */
    public static net.minecraft.world.item.Item.Properties fuel(String id, net.minecraft.world.item.Item.Properties properties) {
        Integer ticks = FUEL_TICKS.get(id);
        if (ticks == null) return properties;
        return properties.cookingFuel(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.CONTEXT_INT_PROVIDER,
                net.luckystudio.cozyhome.CozyHome.id("cooking/time_" + ticks)));
    }

    /** Registers fire spread values through FireBlock's own (private) setter. Mojang names are used at runtime on both loaders. */
    public static void registerFlammables() {
        try {
            java.lang.reflect.Method setFlammable = net.minecraft.world.level.block.FireBlock.class.getDeclaredMethod("setFlammable", Block.class, int.class, int.class);
            setFlammable.setAccessible(true);
            Object fire = net.minecraft.world.level.block.Blocks.FIRE;
            flammables((block, ignite, burn) -> {
                try {
                    setFlammable.invoke(fire, block, ignite, burn);
                } catch (ReflectiveOperationException e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (ReflectiveOperationException | RuntimeException e) {
            net.luckystudio.cozyhome.CozyHome.LOGGER.warn("Could not make Cozy Home furniture flammable", e);
        }
    }

    public static void flammables(FlammableSink sink) {
        sink.add(ModBlocks.OAK_COUNTER, 5, 20);
        sink.add(ModBlocks.SPRUCE_COUNTER, 5, 20);
        sink.add(ModBlocks.BIRCH_COUNTER, 5, 20);
        sink.add(ModBlocks.JUNGLE_COUNTER, 5, 20);
        sink.add(ModBlocks.ACACIA_COUNTER, 5, 20);
        sink.add(ModBlocks.DARK_OAK_COUNTER, 5, 20);
        sink.add(ModBlocks.MANGROVE_COUNTER, 5, 20);
        sink.add(ModBlocks.CHERRY_COUNTER, 5, 20);
        sink.add(ModBlocks.BAMBOO_COUNTER, 5, 20);
        sink.add(ModBlocks.OAK_STORAGE_COUNTER, 5, 20);
        sink.add(ModBlocks.SPRUCE_STORAGE_COUNTER, 5, 20);
        sink.add(ModBlocks.BIRCH_STORAGE_COUNTER, 5, 20);
        sink.add(ModBlocks.JUNGLE_STORAGE_COUNTER, 5, 20);
        sink.add(ModBlocks.ACACIA_STORAGE_COUNTER, 5, 20);
        sink.add(ModBlocks.DARK_OAK_STORAGE_COUNTER, 5, 20);
        sink.add(ModBlocks.MANGROVE_STORAGE_COUNTER, 5, 20);
        sink.add(ModBlocks.CHERRY_STORAGE_COUNTER, 5, 20);
        sink.add(ModBlocks.BAMBOO_STORAGE_COUNTER, 5, 20);
        sink.add(ModBlocks.OAK_SINK_COUNTER, 5, 20);
        sink.add(ModBlocks.SPRUCE_SINK_COUNTER, 5, 20);
        sink.add(ModBlocks.BIRCH_SINK_COUNTER, 5, 20);
        sink.add(ModBlocks.JUNGLE_SINK_COUNTER, 5, 20);
        sink.add(ModBlocks.ACACIA_SINK_COUNTER, 5, 20);
        sink.add(ModBlocks.DARK_OAK_SINK_COUNTER, 5, 20);
        sink.add(ModBlocks.MANGROVE_SINK_COUNTER, 5, 20);
        sink.add(ModBlocks.CHERRY_SINK_COUNTER, 5, 20);
        sink.add(ModBlocks.BAMBOO_SINK_COUNTER, 5, 20);
        sink.add(ModBlocks.OAK_TABLE, 5, 20);
        sink.add(ModBlocks.SPRUCE_TABLE, 5, 20);
        sink.add(ModBlocks.BIRCH_TABLE, 5, 20);
        sink.add(ModBlocks.JUNGLE_TABLE, 5, 20);
        sink.add(ModBlocks.ACACIA_TABLE, 5, 20);
        sink.add(ModBlocks.DARK_OAK_TABLE, 5, 20);
        sink.add(ModBlocks.MANGROVE_TABLE, 5, 20);
        sink.add(ModBlocks.CHERRY_TABLE, 5, 20);
        sink.add(ModBlocks.BAMBOO_TABLE, 5, 20);
        sink.add(ModBlocks.OAK_CHAIR, 5, 15);
        sink.add(ModBlocks.SPRUCE_CHAIR, 5, 15);
        sink.add(ModBlocks.BIRCH_CHAIR, 5, 15);
        sink.add(ModBlocks.JUNGLE_CHAIR, 5, 15);
        sink.add(ModBlocks.ACACIA_CHAIR, 5, 15);
        sink.add(ModBlocks.DARK_OAK_CHAIR, 5, 15);
        sink.add(ModBlocks.MANGROVE_CHAIR, 5, 15);
        sink.add(ModBlocks.CHERRY_CHAIR, 5, 15);
        sink.add(ModBlocks.BAMBOO_CHAIR, 5, 15);
        sink.add(ModBlocks.OAK_WALL_CLOCK, 5, 20);
        sink.add(ModBlocks.SPRUCE_WALL_CLOCK, 5, 20);
        sink.add(ModBlocks.BIRCH_WALL_CLOCK, 5, 20);
        sink.add(ModBlocks.JUNGLE_WALL_CLOCK, 5, 20);
        sink.add(ModBlocks.ACACIA_WALL_CLOCK, 5, 20);
        sink.add(ModBlocks.DARK_OAK_WALL_CLOCK, 5, 20);
        sink.add(ModBlocks.MANGROVE_WALL_CLOCK, 5, 20);
        sink.add(ModBlocks.CHERRY_WALL_CLOCK, 5, 20);
        sink.add(ModBlocks.BAMBOO_WALL_CLOCK, 5, 20);
        sink.add(ModBlocks.OAK_GRANDFATHER_CLOCK, 5, 20);
        sink.add(ModBlocks.SPRUCE_GRANDFATHER_CLOCK, 5, 20);
        sink.add(ModBlocks.BIRCH_GRANDFATHER_CLOCK, 5, 20);
        sink.add(ModBlocks.JUNGLE_GRANDFATHER_CLOCK, 5, 20);
        sink.add(ModBlocks.ACACIA_GRANDFATHER_CLOCK, 5, 20);
        sink.add(ModBlocks.DARK_OAK_GRANDFATHER_CLOCK, 5, 20);
        sink.add(ModBlocks.MANGROVE_GRANDFATHER_CLOCK, 5, 20);
        sink.add(ModBlocks.CHERRY_GRANDFATHER_CLOCK, 5, 20);
        sink.add(ModBlocks.BAMBOO_GRANDFATHER_CLOCK, 5, 20);
        sink.add(ModBlocks.OAK_SOFA, 5, 20);
        sink.add(ModBlocks.SPRUCE_SOFA, 5, 20);
        sink.add(ModBlocks.BIRCH_SOFA, 5, 20);
        sink.add(ModBlocks.JUNGLE_SOFA, 5, 20);
        sink.add(ModBlocks.ACACIA_SOFA, 5, 20);
        sink.add(ModBlocks.DARK_OAK_SOFA, 5, 20);
        sink.add(ModBlocks.MANGROVE_SOFA, 5, 20);
        sink.add(ModBlocks.CHERRY_SOFA, 5, 20);
        sink.add(ModBlocks.BAMBOO_SOFA, 5, 20);
        sink.add(ModBlocks.OAK_COUCH, 5, 20);
        sink.add(ModBlocks.SPRUCE_COUCH, 5, 20);
        sink.add(ModBlocks.BIRCH_COUCH, 5, 20);
        sink.add(ModBlocks.JUNGLE_COUCH, 5, 20);
        sink.add(ModBlocks.ACACIA_COUCH, 5, 20);
        sink.add(ModBlocks.DARK_OAK_COUCH, 5, 20);
        sink.add(ModBlocks.MANGROVE_COUCH, 5, 20);
        sink.add(ModBlocks.CHERRY_COUCH, 5, 20);
        sink.add(ModBlocks.BAMBOO_COUCH, 5, 20);
        sink.add(ModBlocks.OAK_DESK, 5, 20);
        sink.add(ModBlocks.SPRUCE_DESK, 5, 20);
        sink.add(ModBlocks.BIRCH_DESK, 5, 20);
        sink.add(ModBlocks.JUNGLE_DESK, 5, 20);
        sink.add(ModBlocks.ACACIA_DESK, 5, 20);
        sink.add(ModBlocks.DARK_OAK_DESK, 5, 20);
        sink.add(ModBlocks.MANGROVE_DESK, 5, 20);
        sink.add(ModBlocks.CHERRY_DESK, 5, 20);
        sink.add(ModBlocks.BAMBOO_DESK, 5, 20);
        sink.add(ModBlocks.OAK_DRAWER, 5, 20);
        sink.add(ModBlocks.SPRUCE_DRAWER, 5, 20);
        sink.add(ModBlocks.BIRCH_DRAWER, 5, 20);
        sink.add(ModBlocks.JUNGLE_DRAWER, 5, 20);
        sink.add(ModBlocks.ACACIA_DRAWER, 5, 20);
        sink.add(ModBlocks.DARK_OAK_DRAWER, 5, 20);
        sink.add(ModBlocks.MANGROVE_DRAWER, 5, 20);
        sink.add(ModBlocks.CHERRY_DRAWER, 5, 20);
        sink.add(ModBlocks.BAMBOO_DRAWER, 5, 20);
        sink.add(ModBlocks.OAK_WALL_MIRROR, 5, 20);
        sink.add(ModBlocks.SPRUCE_WALL_MIRROR, 5, 20);
        sink.add(ModBlocks.BIRCH_WALL_MIRROR, 5, 20);
        sink.add(ModBlocks.JUNGLE_WALL_MIRROR, 5, 20);
        sink.add(ModBlocks.ACACIA_WALL_MIRROR, 5, 20);
        sink.add(ModBlocks.DARK_OAK_WALL_MIRROR, 5, 20);
        sink.add(ModBlocks.MANGROVE_WALL_MIRROR, 5, 20);
        sink.add(ModBlocks.CHERRY_WALL_MIRROR, 5, 20);
        sink.add(ModBlocks.BAMBOO_WALL_MIRROR, 5, 20);
        sink.add(ModBlocks.OAK_LARGE_STUMP, 5, 20);
        sink.add(ModBlocks.SPRUCE_LARGE_STUMP, 5, 20);
        sink.add(ModBlocks.BIRCH_LARGE_STUMP, 5, 20);
        sink.add(ModBlocks.JUNGLE_LARGE_STUMP, 5, 20);
        sink.add(ModBlocks.ACACIA_LARGE_STUMP, 5, 20);
        sink.add(ModBlocks.DARK_OAK_LARGE_STUMP, 5, 20);
        sink.add(ModBlocks.MANGROVE_LARGE_STUMP, 5, 20);
        sink.add(ModBlocks.CHERRY_LARGE_STUMP, 5, 20);
        sink.add(ModBlocks.BAMBOO_LARGE_STUMP, 5, 20);
    }
}
