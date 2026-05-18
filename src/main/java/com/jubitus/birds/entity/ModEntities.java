package com.jubitus.birds.entity;

import com.jubitus.birds.JubitusBirds;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, JubitusBirds.MODID);

    public static final Supplier<EntityType<ClientBird>> CLIENT_BIRD =
            ENTITY_TYPES.register("client_bird",
                    () -> EntityType.Builder.of(ClientBird::new, MobCategory.MISC)
                            .sized(0.5F, 0.5F)
                            .clientTrackingRange(10)   // 新增：10个chunk追踪范围（约160格）
                            .updateInterval(1)          // 新增：每tick同步一次位置
                            .noSave()                   // 新增：不保存到磁盘，纯视觉效果
                            .build("client_bird"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}