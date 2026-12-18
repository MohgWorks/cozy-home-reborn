package net.luckystudio.cozyhome.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.luckystudio.cozyhome.client.CozyHomeClient;
import net.luckystudio.cozyhome.client.CozyTints;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;

public class CozyHomeFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CozyHomeClient.registerBlockEntityRenderers((id, value) -> Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, id, value));
        CozyHomeClient.registerEntityRenderers((id, value) -> Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, id, value));
        CozyHomeClient.registerMenuScreens((id, value) -> Registry.register(BuiltInClientRegistries.MENU_SCREEN, id, value));
        CozyHomeClient.registerSpecialModelRenderers((id, value) -> Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, id, value));
        CozyTints.register(BlockColorRegistry::register);
    }
}
