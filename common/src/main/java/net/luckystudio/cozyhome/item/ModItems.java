package net.luckystudio.cozyhome.item;

import net.luckystudio.cozyhome.CozyHome;
import net.luckystudio.cozyhome.item.custom.CushionItem;
import net.luckystudio.cozyhome.item.custom.DyeableCushionItem;
import net.luckystudio.cozyhome.item.custom.PaintBrushItem;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Rarity;

public class ModItems {

    // Register Items Here
    public static final Item PAINT_BRUSH = registerItem("paint_brush", new PaintBrushItem(new Item.Properties().setId(key("paint_brush"))));
    public static final Item CUSHION = registerItem("cushion", new DyeableCushionItem(new Item.Properties().setId(key("cushion"))));
    public static final Item HAY_CUSHION = registerItem("hay_cushion", new CushionItem(new Item.Properties().setId(key("hay_cushion"))));
    public static final Item TRADER_CUSHION = registerItem("trader_cushion", new CushionItem(new Item.Properties().setId(key("trader_cushion")).rarity(Rarity.UNCOMMON)));

    // Helper Method to register items
    private static net.minecraft.resources.ResourceKey<Item> key(String name) {
        return net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, Identifier.fromNamespaceAndPath(CozyHome.MOD_ID, name));
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(CozyHome.MOD_ID, name), item);
    }

    public static void registerModItems() {
        CozyHome.LOGGER.info("Registering Mod Items for " + CozyHome.MOD_ID);
    }
}
