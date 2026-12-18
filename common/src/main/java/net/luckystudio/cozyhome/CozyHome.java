package net.luckystudio.cozyhome;

import com.mojang.logging.LogUtils;
import net.luckystudio.cozyhome.block.ModBlocks;
import net.luckystudio.cozyhome.block.util.ModBlockEntityTypes;
import net.luckystudio.cozyhome.components.ModDataComponents;
import net.luckystudio.cozyhome.entity.ModEntities;
import net.luckystudio.cozyhome.item.ModItems;
import net.luckystudio.cozyhome.screen.ModMenuTypes;
import net.luckystudio.cozyhome.util.ModSoundEvents;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;

public final class CozyHome {
    public static final String MOD_ID = "cozyhome";
    public static final Logger LOGGER = LogUtils.getLogger();
    private static boolean registered;

    private CozyHome() {}

    /**
     * Registers everything. Fabric calls this from its initializer; NeoForge calls it from the
     * first RegisterEvent, while the registries are open.
     */
    public static void register() {
        if (registered) return;
        registered = true;
        ModSoundEvents.registerSounds();
        ModDataComponents.registerModDataComponents();
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModEntities.registerModEntities();
        ModBlockEntityTypes.registerBlockEntities();
        ModMenuTypes.register();
        net.luckystudio.cozyhome.util.CozyBurnables.registerFlammables();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
