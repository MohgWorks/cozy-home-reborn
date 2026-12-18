package net.luckystudio.cozyhome.util;

import net.luckystudio.cozyhome.CozyHome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.Identifier;

public class ModTags {

// We can just add a folder in our workspace and input all the information into the json but the whole point of making TagKeys is so we can reference them in the code.

    public static class Blocks {

        public static final TagKey<Block> DYEABLE = tag("dyeable");

        private static TagKey<Block> tag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CozyHome.MOD_ID, name));
        }
    }

    public static class Items {

        private static TagKey<Item> tag(String name) {
            return  TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CozyHome.MOD_ID, name));
        }
    }
}
