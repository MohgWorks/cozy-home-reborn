package net.luckystudio.cozyhome.client;

import net.luckystudio.cozyhome.CozyHome;
import net.luckystudio.cozyhome.block.util.ModBlockEntityTypes;
import net.luckystudio.cozyhome.client.render.ClockAndTelescopeRenderers;
import net.luckystudio.cozyhome.client.render.FurnitureItemRenderer;
import net.luckystudio.cozyhome.client.render.SeatBlockEntityRenderers;
import net.luckystudio.cozyhome.client.screen.DrawerScreen;
import net.luckystudio.cozyhome.client.screen.StorageCounterScreen;
import net.luckystudio.cozyhome.entity.ModEntities;
import net.luckystudio.cozyhome.screen.ModMenuTypes;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntityType;

/** Client registrations shared by both loaders. Each loader passes callbacks that write into the client registries. */
public final class CozyHomeClient {
    private CozyHomeClient() {
    }

    public interface Registrar<T> {
        void register(Identifier id, T value);
    }

    private static Identifier key(BlockEntityType<?> type) {
        return BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type);
    }

    private static <T extends net.minecraft.world.level.block.entity.BlockEntity, S extends net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState> BlockEntityRendererProvider<?, ?> ber(BlockEntityRendererProvider<T, S> provider) {
        return provider;
    }

    public static void registerBlockEntityRenderers(Registrar<BlockEntityRendererProvider<?, ?>> r) {
        r.register(key(ModBlockEntityTypes.CHAIR_BLOCK_ENTITY), ber(SeatBlockEntityRenderers.Chair::new));
        r.register(key(ModBlockEntityTypes.SOFA_BLOCK_ENTITY), ber(SeatBlockEntityRenderers.Sofa::new));
        r.register(key(ModBlockEntityTypes.COUCH_BLOCK_ENTITY), ber(SeatBlockEntityRenderers.Couch::new));
        r.register(key(ModBlockEntityTypes.WALL_CLOCK_BLOCK_ENTITY), ber(ClockAndTelescopeRenderers.WallClock::new));
        r.register(key(ModBlockEntityTypes.GRANDFATHER_CLOCK_BLOCK_ENTITY), ber(ClockAndTelescopeRenderers.GrandfatherClock::new));
        r.register(key(ModBlockEntityTypes.TELESCOPE_BLOCK_ENTITY), ber(ClockAndTelescopeRenderers.Telescope::new));
    }

    public static void registerEntityRenderers(Registrar<EntityRendererProvider<?>> r) {
        EntityRendererProvider<net.luckystudio.cozyhome.entity.custom.SeatEntity> seat = NoopRenderer::new;
        r.register(BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.SEAT_ENTITY), seat);
    }

    public static void registerMenuScreens(Registrar<MenuScreens.ScreenConstructor<?, ?>> r) {
        MenuScreens.ScreenConstructor<net.luckystudio.cozyhome.block.custom.drawers.DrawerScreenHandler, DrawerScreen> drawer = DrawerScreen::new;
        MenuScreens.ScreenConstructor<net.luckystudio.cozyhome.block.custom.counters.StorageCounterScreenHandler, StorageCounterScreen> counter = StorageCounterScreen::new;
        r.register(menuKey(ModMenuTypes.DRAWER), drawer);
        r.register(menuKey(ModMenuTypes.STORAGE_COUNTER), counter);
    }

    private static Identifier menuKey(MenuType<?> type) {
        return BuiltInRegistries.MENU.getKey(type);
    }

    public static void registerSpecialModelRenderers(Registrar<com.mojang.serialization.MapCodec<? extends net.minecraft.client.renderer.special.SpecialModelRenderer.Unbaked<?>>> r) {
        r.register(CozyHome.id("furniture"), FurnitureItemRenderer.Unbaked.MAP_CODEC);
    }
}
