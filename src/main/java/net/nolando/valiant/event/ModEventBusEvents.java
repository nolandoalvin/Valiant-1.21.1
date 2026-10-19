package net.nolando.valiant.event;

import io.redspace.ironsspellbooks.api.util.Utils;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.nolando.valiant.Valiant;
import net.nolando.valiant.entity.ModEntities;
import net.nolando.valiant.entity.mobs.clown.ClownEntity;
import net.nolando.valiant.entity.mobs.commonmage.CommonMageEntity;
import net.nolando.valiant.entity.mobs.shadowmage.ShadowMageEntity;
import net.nolando.valiant.entity.mobs.shadowwarrior.ShadowWarriorEntity;
import net.nolando.valiant.entity.mobs.arcanezombie.ArcaneZombieEntity;

@EventBusSubscriber(modid = Valiant.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {

    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.CLOWN.get(), ClownEntity.prepareAttributes().build());
        event.put(ModEntities.SHADOWMAGE.get(), ShadowMageEntity.prepareAttributes().build());
        event.put(ModEntities.SHADOWWARRIOR.get(), ShadowWarriorEntity.prepareAttributes().build());
        event.put(ModEntities.ARCANEZOMBIE.get(), ArcaneZombieEntity.prepareAttributes().build());
        event.put(ModEntities.COMMONMAGE.get(), CommonMageEntity.prepareAttributes().build());
    }

    @SubscribeEvent
    public static void spawnPlacements(RegisterSpawnPlacementsEvent event) {
         event.register(ModEntities.ARCANEZOMBIE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (type, serverLevelAccessor, spawnType, blockPos, random) -> Utils.checkMonsterSpawnRules(serverLevelAccessor, spawnType, blockPos, random), RegisterSpawnPlacementsEvent.Operation.OR);
    }


}


