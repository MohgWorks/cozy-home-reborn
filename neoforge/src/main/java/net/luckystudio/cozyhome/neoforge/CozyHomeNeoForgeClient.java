package net.luckystudio.cozyhome.neoforge;

import net.luckystudio.cozyhome.CozyHome;
import net.luckystudio.cozyhome.client.CozyHomeClient;
import net.luckystudio.cozyhome.client.CozyTints;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = CozyHome.MOD_ID, dist = Dist.CLIENT)
public class CozyHomeNeoForgeClient {
    public CozyHomeNeoForgeClient(IEventBus modBus) {
        modBus.addListener((RegisterEvent event) -> {
            register(event, ClientRegistries.BLOCK_ENTITY_RENDERER, CozyHomeClient::registerBlockEntityRenderers);
            register(event, ClientRegistries.ENTITY_RENDERER, CozyHomeClient::registerEntityRenderers);
            register(event, ClientRegistries.MENU_SCREEN, CozyHomeClient::registerMenuScreens);
            register(event, ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, CozyHomeClient::registerSpecialModelRenderers);
        });
        modBus.addListener((RegisterColorHandlersEvent.BlockTintSources event) -> CozyTints.register(event::register));
    }

    private static <T> void register(RegisterEvent event, ResourceKey<? extends Registry<T>> key, java.util.function.Consumer<CozyHomeClient.Registrar<T>> body) {
        if (event.getRegistryKey().equals(key)) {
            body.accept((id, value) -> event.register(key, id, () -> value));
        }
    }
}
