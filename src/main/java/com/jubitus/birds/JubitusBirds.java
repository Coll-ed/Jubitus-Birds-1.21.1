package com.jubitus.birds;

import com.jubitus.birds.entity.ModEntities;
import com.jubitus.birds.event.ClientModEvents;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(JubitusBirds.MODID)
public class JubitusBirds {
    public static final String MODID = "jubitusbirds";
    private static final Logger LOGGER = LogUtils.getLogger();

    public JubitusBirds(IEventBus modEventBus) {
        LOGGER.info("🐦 Jubitus Birds 开始加载！");
        ModEntities.register(modEventBus);
        modEventBus.addListener(ClientModEvents::registerRenderers);
    }
}