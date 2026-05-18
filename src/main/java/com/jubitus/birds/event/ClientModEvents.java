package com.jubitus.birds.event;

import com.jubitus.birds.JubitusBirds;
import com.jubitus.birds.entity.ModEntities;
import com.jubitus.birds.render.ClientBirdRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = JubitusBirds.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.CLIENT_BIRD.get(), ClientBirdRenderer::new);
    }
}