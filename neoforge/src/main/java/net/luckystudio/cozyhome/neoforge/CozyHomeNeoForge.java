package net.luckystudio.cozyhome.neoforge;

import net.luckystudio.cozyhome.CozyHome;
import net.luckystudio.cozyhome.item.ModItemGroups;
import net.luckystudio.cozyhome.screen.ModMenuTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.function.BiFunction;

@Mod(CozyHome.MOD_ID)
public class CozyHomeNeoForge {
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CozyHome.MOD_ID);

    public CozyHomeNeoForge(IEventBus modBus) {
        ModMenuTypes.factory = new ModMenuTypes.Factory() {
            @Override
            public <T extends AbstractContainerMenu> MenuType<T> create(BiFunction<Integer, Inventory, T> constructor) {
                return new MenuType<>(constructor::apply, FeatureFlags.VANILLA_SET);
            }
        };
        // The shared code registers straight into the vanilla registries, which are open while RegisterEvent runs.
        modBus.addListener(EventPriority.HIGHEST, (RegisterEvent event) -> CozyHome.register());

        TABS.register(ModItemGroups.KEY.identifier().getPath(), () -> CreativeModeTab.builder()
                .title(ModItemGroups.TITLE)
                .icon(ModItemGroups::icon)
                .displayItems((parameters, output) -> ModItemGroups.addEntries(output::accept))
                .build());
        TABS.register(modBus);
    }
}
