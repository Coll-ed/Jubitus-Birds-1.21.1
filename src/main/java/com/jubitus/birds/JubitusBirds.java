package com.jubitus.birds;

import com.jubitus.birds.entity.ModEntities;
import com.jubitus.birds.event.ClientModEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(JubitusBirds.MODID)
public class JubitusBirds {
    public static final String MODID = "jubitusbirds";

    public JubitusBirds(IEventBus modEventBus) {
        ModEntities.register(modEventBus);
        modEventBus.addListener(ClientModEvents::registerRenderers);
    }
}