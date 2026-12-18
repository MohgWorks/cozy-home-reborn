package net.luckystudio.cozyhome.screen;

import java.util.function.BiFunction;
import net.luckystudio.cozyhome.CozyHome;
import net.luckystudio.cozyhome.block.custom.counters.StorageCounterScreenHandler;
import net.luckystudio.cozyhome.block.custom.drawers.DrawerScreenHandler;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public final class ModMenuTypes {
    /** Loaders set this: vanilla's MenuType constructor isn't public in common code. */
    public interface Factory {
        <T extends AbstractContainerMenu> MenuType<T> create(BiFunction<Integer, Inventory, T> constructor);
    }

    public static Factory factory;
    public static MenuType<StorageCounterScreenHandler> STORAGE_COUNTER;
    public static MenuType<DrawerScreenHandler> DRAWER;

    private ModMenuTypes() {}

    public static void register() {
        STORAGE_COUNTER = Registry.register(BuiltInRegistries.MENU, CozyHome.id("storage_counter"), factory.create(StorageCounterScreenHandler::new));
        DRAWER = Registry.register(BuiltInRegistries.MENU, CozyHome.id("drawer"), factory.create(DrawerScreenHandler::new));
    }
}
