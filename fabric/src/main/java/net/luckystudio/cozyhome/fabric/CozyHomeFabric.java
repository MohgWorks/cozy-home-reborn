package net.luckystudio.cozyhome.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.luckystudio.cozyhome.CozyHome;
import net.luckystudio.cozyhome.item.ModItemGroups;
import net.luckystudio.cozyhome.screen.ModMenuTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public class CozyHomeFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ModMenuTypes.factory = new ModMenuTypes.Factory() {
            @Override
            public <T extends net.minecraft.world.inventory.AbstractContainerMenu> MenuType<T> create(java.util.function.BiFunction<Integer, net.minecraft.world.entity.player.Inventory, T> constructor) {
                return new MenuType<>(constructor::apply, FeatureFlags.VANILLA_SET);
            }
        };
        CozyHome.register();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ModItemGroups.KEY, FabricCreativeModeTab.builder()
                .title(ModItemGroups.TITLE)
                .icon(ModItemGroups::icon)
                .displayItems((parameters, output) -> ModItemGroups.addEntries(output::accept))
                .build());
    }
}
