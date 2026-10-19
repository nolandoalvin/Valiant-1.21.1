package net.nolando.valiant.event;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.nolando.valiant.Valiant;
import net.nolando.valiant.entity.ModEntities;
import net.nolando.valiant.entity.mobs.clown.ClownRenderer;
import net.nolando.valiant.entity.mobs.commonmage.CommonMageRenderer;
import net.nolando.valiant.entity.mobs.shadowmage.ShadowMageRenderer;
import net.nolando.valiant.entity.mobs.shadowwarrior.ShadowWarriorRenderer;
import net.nolando.valiant.entity.mobs.arcanezombie.ArcaneZombieEntity;
import net.nolando.valiant.entity.mobs.arcanezombie.ArcaneZombieRenderer;

@EventBusSubscriber(modid = Valiant.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void rendererRegister(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.CLOWN.get(), ClownRenderer::new);
        event.registerEntityRenderer(ModEntities.SHADOWMAGE.get(), ShadowMageRenderer::new);
        event.registerEntityRenderer(ModEntities.SHADOWWARRIOR.get(), ShadowWarriorRenderer::new);
        event.registerEntityRenderer(ModEntities.ARCANEZOMBIE.get(), ArcaneZombieRenderer::new);
        event.registerEntityRenderer(ModEntities.COMMONMAGE.get(), CommonMageRenderer::new);

    }
}