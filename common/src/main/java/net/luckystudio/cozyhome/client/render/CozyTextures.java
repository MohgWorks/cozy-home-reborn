package net.luckystudio.cozyhome.client.render;

import net.luckystudio.cozyhome.CozyHome;
import net.luckystudio.cozyhome.item.ModItems;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Locale;

/** Texture lookups shared by the block entity renderers and the item renderers. */
public final class CozyTextures {
    public static final int DEFAULT_FABRIC_COLOR = -17170434;

    private CozyTextures() {
    }

    private static String name(Object type) {
        return ((Enum<?>) type).name().toLowerCase(Locale.ROOT);
    }

    public static Identifier chair(Object type, boolean triggered) {
        String name = name(type);
        if (name.equals("ominous")) {
            return CozyHome.id("textures/block/chair/ominous_chair_" + (triggered ? "active" : "inactive") + ".png");
        }
        return CozyHome.id("textures/block/chair/" + name + "_chair.png");
    }

    public static Identifier sofa(Object type) {
        return CozyHome.id("textures/block/sofa/" + name(type) + "_sofa.png");
    }

    public static Identifier wallClock(Object type) {
        String name = name(type);
        if (name.equals("ominous")) {
            return CozyHome.id("textures/block/wall_clock/ominous_wall_clock_inactive.png");
        }
        return CozyHome.id("textures/block/wall_clock/" + name + "_wall_clock.png");
    }

    public static Identifier grandfatherClock(Object type, boolean triggered) {
        String name = name(type);
        if (name.equals("ominous")) {
            return CozyHome.id("textures/block/grandfather_clock/ominous_grandfather_clock_" + (triggered ? "active" : "inactive") + ".png");
        }
        return CozyHome.id("textures/block/grandfather_clock/" + name + "_grandfather_clock.png");
    }

    public static Identifier telescope() {
        return CozyHome.id("textures/entity/telescope_head.png");
    }

    /** Cushion texture for a stored cushion stack, or null when there is none. */
    public static Identifier cushion(ItemStack stack) {
        if (stack.isEmpty()) return null;
        Item item = stack.getItem();
        if (item == ModItems.HAY_CUSHION) return CozyHome.id("textures/block/cushion/hay_cushion.png");
        if (item == ModItems.TRADER_CUSHION) return CozyHome.id("textures/block/cushion/trader_cushion.png");
        if (item == ModItems.CUSHION) return CozyHome.id("textures/block/cushion/cushion.png");
        return null;
    }
}
