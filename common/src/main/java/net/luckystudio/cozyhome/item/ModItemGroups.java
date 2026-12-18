package net.luckystudio.cozyhome.item;

import net.luckystudio.cozyhome.CozyHome;
import net.luckystudio.cozyhome.block.ModBlocks;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ItemLike;
import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class ModItemGroups {
    public static final ResourceKey<CreativeModeTab> KEY = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(CozyHome.MOD_ID, "cozyhome"));
    public static final Component TITLE = Component.translatable("itemgroup.cozyhome.cozyhome");

    public static ItemStack icon() {
        return new ItemStack(ModBlocks.OAK_CHAIR);
    }

    /** Fills the Cozy Home creative tab. The loaders build the tab itself (CreativeModeTab.Output is not public in vanilla). */
    public static void addEntries(Consumer<ItemLike> entries) {

                        // Counters
                        entries.accept(ModBlocks.OAK_COUNTER);
                        entries.accept(ModBlocks.SPRUCE_COUNTER);
                        entries.accept(ModBlocks.BIRCH_COUNTER);
                        entries.accept(ModBlocks.JUNGLE_COUNTER);
                        entries.accept(ModBlocks.ACACIA_COUNTER);
                        entries.accept(ModBlocks.DARK_OAK_COUNTER);
                        entries.accept(ModBlocks.MANGROVE_COUNTER);
                        entries.accept(ModBlocks.CHERRY_COUNTER);
                        entries.accept(ModBlocks.BAMBOO_COUNTER);
                        entries.accept(ModBlocks.CRIMSON_COUNTER);
                        entries.accept(ModBlocks.WARPED_COUNTER);

                        // Storage Counters
                        entries.accept(ModBlocks.OAK_STORAGE_COUNTER);
                        entries.accept(ModBlocks.SPRUCE_STORAGE_COUNTER);
                        entries.accept(ModBlocks.BIRCH_STORAGE_COUNTER);
                        entries.accept(ModBlocks.JUNGLE_STORAGE_COUNTER);
                        entries.accept(ModBlocks.ACACIA_STORAGE_COUNTER);
                        entries.accept(ModBlocks.DARK_OAK_STORAGE_COUNTER);
                        entries.accept(ModBlocks.MANGROVE_STORAGE_COUNTER);
                        entries.accept(ModBlocks.CHERRY_STORAGE_COUNTER);
                        entries.accept(ModBlocks.BAMBOO_STORAGE_COUNTER);
                        entries.accept(ModBlocks.CRIMSON_STORAGE_COUNTER);
                        entries.accept(ModBlocks.WARPED_STORAGE_COUNTER);

                        // Sink Counters
                        entries.accept(ModBlocks.OAK_SINK_COUNTER);
                        entries.accept(ModBlocks.SPRUCE_SINK_COUNTER);
                        entries.accept(ModBlocks.BIRCH_SINK_COUNTER);
                        entries.accept(ModBlocks.JUNGLE_SINK_COUNTER);
                        entries.accept(ModBlocks.ACACIA_SINK_COUNTER);
                        entries.accept(ModBlocks.DARK_OAK_SINK_COUNTER);
                        entries.accept(ModBlocks.MANGROVE_SINK_COUNTER);
                        entries.accept(ModBlocks.CHERRY_SINK_COUNTER);
                        entries.accept(ModBlocks.BAMBOO_SINK_COUNTER);
                        entries.accept(ModBlocks.CRIMSON_SINK_COUNTER);
                        entries.accept(ModBlocks.WARPED_SINK_COUNTER);

                        // Tables
                        entries.accept(ModBlocks.OAK_TABLE);
                        entries.accept(ModBlocks.SPRUCE_TABLE);
                        entries.accept(ModBlocks.BIRCH_TABLE);
                        entries.accept(ModBlocks.JUNGLE_TABLE);
                        entries.accept(ModBlocks.ACACIA_TABLE);
                        entries.accept(ModBlocks.DARK_OAK_TABLE);
                        entries.accept(ModBlocks.MANGROVE_TABLE);
                        entries.accept(ModBlocks.CHERRY_TABLE);
                        entries.accept(ModBlocks.BAMBOO_TABLE);
                        entries.accept(ModBlocks.CRIMSON_TABLE);
                        entries.accept(ModBlocks.WARPED_TABLE);
                        entries.accept(ModBlocks.IRON_TABLE);
                        entries.accept(ModBlocks.GLASS_TABLE);
                        entries.accept(ModBlocks.UNDEAD_TABLE);
                        entries.accept(ModBlocks.OMINOUS_TABLE);

                        // Chairs
                        entries.accept(ModBlocks.OAK_CHAIR);
                        entries.accept(ModBlocks.SPRUCE_CHAIR);
                        entries.accept(ModBlocks.BIRCH_CHAIR);
                        entries.accept(ModBlocks.JUNGLE_CHAIR);
                        entries.accept(ModBlocks.ACACIA_CHAIR);
                        entries.accept(ModBlocks.DARK_OAK_CHAIR);
                        entries.accept(ModBlocks.MANGROVE_CHAIR);
                        entries.accept(ModBlocks.CHERRY_CHAIR);
                        entries.accept(ModBlocks.BAMBOO_CHAIR);
                        entries.accept(ModBlocks.CRIMSON_CHAIR);
                        entries.accept(ModBlocks.WARPED_CHAIR);
                        entries.accept(ModBlocks.IRON_CHAIR);
                        entries.accept(ModBlocks.GLASS_CHAIR);
                        entries.accept(ModBlocks.UNDEAD_CHAIR);
                        entries.accept(ModBlocks.OMINOUS_CHAIR);

                        // Wall Clocks
                        entries.accept(ModBlocks.OAK_WALL_CLOCK);
                        entries.accept(ModBlocks.SPRUCE_WALL_CLOCK);
                        entries.accept(ModBlocks.BIRCH_WALL_CLOCK);
                        entries.accept(ModBlocks.JUNGLE_WALL_CLOCK);
                        entries.accept(ModBlocks.ACACIA_WALL_CLOCK);
                        entries.accept(ModBlocks.DARK_OAK_WALL_CLOCK);
                        entries.accept(ModBlocks.MANGROVE_WALL_CLOCK);
                        entries.accept(ModBlocks.CHERRY_WALL_CLOCK);
                        entries.accept(ModBlocks.BAMBOO_WALL_CLOCK);
                        entries.accept(ModBlocks.CRIMSON_WALL_CLOCK);
                        entries.accept(ModBlocks.WARPED_WALL_CLOCK);
                        entries.accept(ModBlocks.IRON_WALL_CLOCK);
                        entries.accept(ModBlocks.GLASS_WALL_CLOCK);
                        entries.accept(ModBlocks.UNDEAD_WALL_CLOCK);
                        entries.accept(ModBlocks.OMINOUS_WALL_CLOCK);

                        // Grandfather Clocks
                        entries.accept(ModBlocks.OAK_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.SPRUCE_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.BIRCH_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.JUNGLE_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.ACACIA_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.DARK_OAK_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.MANGROVE_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.CHERRY_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.BAMBOO_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.CRIMSON_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.WARPED_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.IRON_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.GLASS_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.UNDEAD_GRANDFATHER_CLOCK);
                        entries.accept(ModBlocks.OMINOUS_GRANDFATHER_CLOCK);

                        // Lamps
                        entries.accept(ModBlocks.OAK_LAMP);
                        entries.accept(ModBlocks.SPRUCE_LAMP);
                        entries.accept(ModBlocks.BIRCH_LAMP);
                        entries.accept(ModBlocks.JUNGLE_LAMP);
                        entries.accept(ModBlocks.ACACIA_LAMP);
                        entries.accept(ModBlocks.DARK_OAK_LAMP);
                        entries.accept(ModBlocks.MANGROVE_LAMP);
                        entries.accept(ModBlocks.CHERRY_LAMP);
                        entries.accept(ModBlocks.BAMBOO_LAMP);
                        entries.accept(ModBlocks.CRIMSON_LAMP);
                        entries.accept(ModBlocks.WARPED_LAMP);
                        entries.accept(ModBlocks.IRON_LAMP);
                        entries.accept(ModBlocks.GLASS_LAMP);
                        entries.accept(ModBlocks.UNDEAD_LAMP);
                        entries.accept(ModBlocks.OMINOUS_LAMP);

                        // Sofas
                        entries.accept(ModBlocks.OAK_SOFA);
                        entries.accept(ModBlocks.SPRUCE_SOFA);
                        entries.accept(ModBlocks.BIRCH_SOFA);
                        entries.accept(ModBlocks.JUNGLE_SOFA);
                        entries.accept(ModBlocks.ACACIA_SOFA);
                        entries.accept(ModBlocks.DARK_OAK_SOFA);
                        entries.accept(ModBlocks.MANGROVE_SOFA);
                        entries.accept(ModBlocks.CHERRY_SOFA);
                        entries.accept(ModBlocks.BAMBOO_SOFA);
                        entries.accept(ModBlocks.CRIMSON_SOFA);
                        entries.accept(ModBlocks.WARPED_SOFA);

                        // Couches
                        entries.accept(ModBlocks.OAK_COUCH);
                        entries.accept(ModBlocks.SPRUCE_COUCH);
                        entries.accept(ModBlocks.BIRCH_COUCH);
                        entries.accept(ModBlocks.JUNGLE_COUCH);
                        entries.accept(ModBlocks.ACACIA_COUCH);
                        entries.accept(ModBlocks.DARK_OAK_COUCH);
                        entries.accept(ModBlocks.MANGROVE_COUCH);
                        entries.accept(ModBlocks.CHERRY_COUCH);
                        entries.accept(ModBlocks.BAMBOO_COUCH);
                        entries.accept(ModBlocks.CRIMSON_COUCH);
                        entries.accept(ModBlocks.WARPED_COUCH);

                        // Desks
                        entries.accept(ModBlocks.OAK_DESK);
                        entries.accept(ModBlocks.SPRUCE_DESK);
                        entries.accept(ModBlocks.BIRCH_DESK);
                        entries.accept(ModBlocks.JUNGLE_DESK);
                        entries.accept(ModBlocks.ACACIA_DESK);
                        entries.accept(ModBlocks.DARK_OAK_DESK);
                        entries.accept(ModBlocks.MANGROVE_DESK);
                        entries.accept(ModBlocks.CHERRY_DESK);
                        entries.accept(ModBlocks.BAMBOO_DESK);
                        entries.accept(ModBlocks.CRIMSON_DESK);
                        entries.accept(ModBlocks.WARPED_DESK);

                        // Drawer
                        entries.accept(ModBlocks.OAK_DRAWER);
                        entries.accept(ModBlocks.SPRUCE_DRAWER);
                        entries.accept(ModBlocks.BIRCH_DRAWER);
                        entries.accept(ModBlocks.JUNGLE_DRAWER);
                        entries.accept(ModBlocks.ACACIA_DRAWER);
                        entries.accept(ModBlocks.DARK_OAK_DRAWER);
                        entries.accept(ModBlocks.MANGROVE_DRAWER);
                        entries.accept(ModBlocks.CHERRY_DRAWER);
                        entries.accept(ModBlocks.BAMBOO_DRAWER);
                        entries.accept(ModBlocks.CRIMSON_DRAWER);
                        entries.accept(ModBlocks.WARPED_DRAWER);

                        // Wall Mirrors
                        entries.accept(ModBlocks.OAK_WALL_MIRROR);
                        entries.accept(ModBlocks.SPRUCE_WALL_MIRROR);
                        entries.accept(ModBlocks.BIRCH_WALL_MIRROR);
                        entries.accept(ModBlocks.JUNGLE_WALL_MIRROR);
                        entries.accept(ModBlocks.ACACIA_WALL_MIRROR);
                        entries.accept(ModBlocks.DARK_OAK_WALL_MIRROR);
                        entries.accept(ModBlocks.MANGROVE_WALL_MIRROR);
                        entries.accept(ModBlocks.CHERRY_WALL_MIRROR);
                        entries.accept(ModBlocks.BAMBOO_WALL_MIRROR);
                        entries.accept(ModBlocks.CRIMSON_WALL_MIRROR);
                        entries.accept(ModBlocks.WARPED_WALL_MIRROR);

                        // SINKS
                        entries.accept(ModBlocks.STONE_BRICK_SINK);
                        entries.accept(ModBlocks.MOSSY_STONE_BRICK_SINK);
                        entries.accept(ModBlocks.GRANITE_SINK);
                        entries.accept(ModBlocks.DIORITE_SINK);
                        entries.accept(ModBlocks.ANDESITE_SINK);
                        entries.accept(ModBlocks.DEEPSLATE_SINK);
                        entries.accept(ModBlocks.CALCITE_SINK);
                        entries.accept(ModBlocks.TUFF_SINK);
                        entries.accept(ModBlocks.BRICK_SINK);
                        entries.accept(ModBlocks.MUD_SINK);
                        entries.accept(ModBlocks.SANDSTONE_SINK);
                        entries.accept(ModBlocks.RED_SANDSTONE_SINK);
                        entries.accept(ModBlocks.PRISMARINE_SINK);
                        entries.accept(ModBlocks.NETHER_BRICK_SINK);
                        entries.accept(ModBlocks.RED_NETHER_BRICK_SINK);
                        entries.accept(ModBlocks.BLACKSTONE_SINK);
                        entries.accept(ModBlocks.ENDSTONE_SINK);
                        entries.accept(ModBlocks.PURPUR_SINK);
                        entries.accept(ModBlocks.IRON_SINK);
                        entries.accept(ModBlocks.GOLD_SINK);

                        // BATHTUBS
                        entries.accept(ModBlocks.STONE_BRICK_BATHTUB);
                        entries.accept(ModBlocks.MOSSY_STONE_BRICK_BATHTUB);
                        entries.accept(ModBlocks.GRANITE_BATHTUB);
                        entries.accept(ModBlocks.DIORITE_BATHTUB);
                        entries.accept(ModBlocks.ANDESITE_BATHTUB);
                        entries.accept(ModBlocks.DEEPSLATE_BATHTUB);
                        entries.accept(ModBlocks.CALCITE_BATHTUB);
                        entries.accept(ModBlocks.TUFF_BATHTUB);
                        entries.accept(ModBlocks.BRICK_BATHTUB);
                        entries.accept(ModBlocks.MUD_BATHTUB);
                        entries.accept(ModBlocks.SANDSTONE_BATHTUB);
                        entries.accept(ModBlocks.RED_SANDSTONE_BATHTUB);
                        entries.accept(ModBlocks.PRISMARINE_BATHTUB);
                        entries.accept(ModBlocks.NETHER_BRICK_BATHTUB);
                        entries.accept(ModBlocks.RED_NETHER_BRICK_BATHTUB);
                        entries.accept(ModBlocks.BLACKSTONE_BATHTUB);
                        entries.accept(ModBlocks.ENDSTONE_BATHTUB);
                        entries.accept(ModBlocks.PURPUR_BATHTUB);
                        entries.accept(ModBlocks.IRON_BATHTUB);
                        entries.accept(ModBlocks.GOLD_BATHTUB);

                        // LARGE STUMPS
                        entries.accept(ModBlocks.OAK_LARGE_STUMP);
                        entries.accept(ModBlocks.SPRUCE_LARGE_STUMP);
                        entries.accept(ModBlocks.BIRCH_LARGE_STUMP);
                        entries.accept(ModBlocks.JUNGLE_LARGE_STUMP);
                        entries.accept(ModBlocks.ACACIA_LARGE_STUMP);
                        entries.accept(ModBlocks.DARK_OAK_LARGE_STUMP);
                        entries.accept(ModBlocks.MANGROVE_LARGE_STUMP);
                        entries.accept(ModBlocks.CHERRY_LARGE_STUMP);
                        entries.accept(ModBlocks.BAMBOO_LARGE_STUMP);
                        entries.accept(ModBlocks.CRIMSON_LARGE_STUMP);
                        entries.accept(ModBlocks.WARPED_LARGE_STUMP);

                        // FOUNTAINS
                        entries.accept(ModBlocks.STONE_BRICK_FOUNTAIN);
                        entries.accept(ModBlocks.MOSSY_STONE_BRICK_FOUNTAIN);
                        entries.accept(ModBlocks.GRANITE_FOUNTAIN);
                        entries.accept(ModBlocks.DIORITE_FOUNTAIN);
                        entries.accept(ModBlocks.ANDESITE_FOUNTAIN);
                        entries.accept(ModBlocks.DEEPSLATE_FOUNTAIN);
                        entries.accept(ModBlocks.CALCITE_FOUNTAIN);
                        entries.accept(ModBlocks.TUFF_FOUNTAIN);
                        entries.accept(ModBlocks.BRICK_FOUNTAIN);
                        entries.accept(ModBlocks.MUD_FOUNTAIN);
                        entries.accept(ModBlocks.SANDSTONE_FOUNTAIN);
                        entries.accept(ModBlocks.RED_SANDSTONE_FOUNTAIN);
                        entries.accept(ModBlocks.PRISMARINE_FOUNTAIN);
                        entries.accept(ModBlocks.NETHER_BRICK_FOUNTAIN);
                        entries.accept(ModBlocks.RED_NETHER_BRICK_FOUNTAIN);
                        entries.accept(ModBlocks.BLACKSTONE_FOUNTAIN);
                        entries.accept(ModBlocks.ENDSTONE_FOUNTAIN);
                        entries.accept(ModBlocks.PURPUR_FOUNTAIN);

                        // FOUNTAIN SPROUTS
                        entries.accept(ModBlocks.STONE_BRICK_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.MOSSY_STONE_BRICK_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.GRANITE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.DIORITE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.ANDESITE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.DEEPSLATE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.CALCITE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.TUFF_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.BRICK_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.MUD_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.SANDSTONE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.RED_SANDSTONE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.PRISMARINE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.NETHER_BRICK_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.RED_NETHER_BRICK_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.BLACKSTONE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.ENDSTONE_FOUNTAIN_SPOUT);
                        entries.accept(ModBlocks.PURPUR_FOUNTAIN_SPOUT);
//
                        // CHIMNEYS
                        entries.accept(ModBlocks.STONE_BRICK_CHIMNEY);
                        entries.accept(ModBlocks.MOSSY_STONE_BRICK_CHIMNEY);
                        entries.accept(ModBlocks.GRANITE_CHIMNEY);
                        entries.accept(ModBlocks.DIORITE_CHIMNEY);
                        entries.accept(ModBlocks.ANDESITE_CHIMNEY);
                        entries.accept(ModBlocks.DEEPSLATE_CHIMNEY);
                        entries.accept(ModBlocks.CALCITE_CHIMNEY);
                        entries.accept(ModBlocks.TUFF_CHIMNEY);
                        entries.accept(ModBlocks.BRICK_CHIMNEY);
                        entries.accept(ModBlocks.MUD_CHIMNEY);
                        entries.accept(ModBlocks.SANDSTONE_CHIMNEY);
                        entries.accept(ModBlocks.RED_SANDSTONE_CHIMNEY);
                        entries.accept(ModBlocks.PRISMARINE_CHIMNEY);
                        entries.accept(ModBlocks.NETHER_BRICK_CHIMNEY);
                        entries.accept(ModBlocks.RED_NETHER_BRICK_CHIMNEY);
                        entries.accept(ModBlocks.BLACKSTONE_CHIMNEY);
                        entries.accept(ModBlocks.ENDSTONE_CHIMNEY);
                        entries.accept(ModBlocks.PURPUR_CHIMNEY);
                        entries.accept(ModBlocks.IRON_CHIMNEY);
                        entries.accept(ModBlocks.GOLD_CHIMNEY);

                        // Misc. Blocks/Items
                        entries.accept(ModBlocks.TELESCOPE);
                        entries.accept(ModItems.PAINT_BRUSH);
                        entries.accept(ModItems.CUSHION);
                        entries.accept(ModItems.HAY_CUSHION);
                        entries.accept(ModItems.TRADER_CUSHION);
                    }
}
