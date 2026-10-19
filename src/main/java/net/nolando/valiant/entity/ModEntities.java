package net.nolando.valiant.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nolando.valiant.Valiant;
import net.nolando.valiant.entity.mobs.clown.ClownEntity;
import net.nolando.valiant.entity.mobs.commonmage.CommonMageEntity;
import net.nolando.valiant.entity.mobs.shadowmage.ShadowMageEntity;
import net.nolando.valiant.entity.mobs.shadowwarrior.ShadowWarriorEntity;
import net.nolando.valiant.entity.mobs.arcanezombie.ArcaneZombieEntity;

public class ModEntities {
    private static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, Valiant.MOD_ID);

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }

    public static final DeferredHolder<EntityType<?>, EntityType<ClownEntity>> CLOWN =
            ENTITIES.register("clown", () -> EntityType.Builder.of(ClownEntity::new, MobCategory.MONSTER)
                    .sized(.6f, 1.8f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(Valiant.MOD_ID, "clown").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<ArcaneZombieEntity>> ARCANEZOMBIE =
            ENTITIES.register("arcanezombie", () -> EntityType.Builder.of(ArcaneZombieEntity::new, MobCategory.MONSTER)
                    .sized(.6f, 1.95f)
                    .build(ResourceLocation.fromNamespaceAndPath(Valiant.MOD_ID, "arcanezombie").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<ShadowMageEntity>> SHADOWMAGE =
            ENTITIES.register("shadowmage", () -> EntityType.Builder.<ShadowMageEntity>of(ShadowMageEntity::new, MobCategory.MISC)
                    .sized(.6f, 1.8f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(Valiant.MOD_ID, "shadowmage").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<ShadowWarriorEntity>> SHADOWWARRIOR =
            ENTITIES.register("shadowwarrior", () -> EntityType.Builder.<ShadowWarriorEntity>of(ShadowWarriorEntity::new, MobCategory.MISC)
                    .sized(.6f, 1.8f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(Valiant.MOD_ID, "shadowwarrior").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<CommonMageEntity>> COMMONMAGE =
            ENTITIES.register("commonmage", () -> EntityType.Builder.<CommonMageEntity>of(CommonMageEntity::new, MobCategory.MISC)
                    .sized(.6f, 1.8f)
                    .clientTrackingRange(64)
                    .build(ResourceLocation.fromNamespaceAndPath(Valiant.MOD_ID, "commonmage").toString()));
}
