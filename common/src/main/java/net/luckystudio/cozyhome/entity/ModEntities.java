package net.luckystudio.cozyhome.entity;

import net.luckystudio.cozyhome.entity.custom.SeatEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

public class ModEntities {
    private static final ResourceKey<EntityType<?>> SEAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("cozyhome", "seat"));
    public static EntityType<SeatEntity> SEAT_ENTITY;

    public static void registerModEntities() {
        SEAT_ENTITY = Registry.register(BuiltInRegistries.ENTITY_TYPE, SEAT_KEY,
                EntityType.Builder.<SeatEntity>of(SeatEntity::new, MobCategory.MISC).sized(1f, 1f).noSummon().noLootTable().clientTrackingRange(10).build(SEAT_KEY));
    }
}
