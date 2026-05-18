package com.jubitus.birds.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class ClientBird extends Entity {

    public ClientBird(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        // 无需同步数据
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        // 无需存储额外数据
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        // 无需存储额外数据
    }
}