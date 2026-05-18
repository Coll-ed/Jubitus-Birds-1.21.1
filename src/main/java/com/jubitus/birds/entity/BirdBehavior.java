package com.jubitus.birds.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class BirdBehavior {
    // 浮动幅度
    private static final double FLOAT_AMPLITUDE = 0.3;
    // 浮动速度
    private static final double FLOAT_SPEED = 0.05;
    // 水平移动速度（降低，避免快速跨chunk）
    private static final double MOVE_SPEED = 0.01;

    public static void tick(Entity bird) {
        // 如果鸟还没设置初始高度，保持其生成位置
        if (bird.tickCount < 5) {
            // 不强制设置Y=10，保持召唤位置
        }

        // 计算浮动偏移
        double floatOffset = Math.sin(bird.tickCount * FLOAT_SPEED) * FLOAT_AMPLITUDE;

        // 水平圆形运动（减速）
        double angle = bird.tickCount * 0.01;
        double moveX = Math.cos(angle) * MOVE_SPEED;
        double moveZ = Math.sin(angle) * MOVE_SPEED;

        // 在原始Y基础上浮动，不强制固定高度
        double currentY = bird.getY();
        double baseY = bird.tickCount < 5 ? currentY : currentY - floatOffset; // 以当前Y为基础

        // 手动更新位置
        bird.setPos(
                bird.getX() + moveX,
                baseY + floatOffset,
                bird.getZ() + moveZ
        );

        // 设置朝向
        Vec3 movement = new Vec3(moveX, 0, moveZ);
        if (movement.lengthSqr() > 0.0001) {
            float yaw = (float) Math.toDegrees(Math.atan2(moveZ, moveX)) - 90.0F;
            bird.setYRot(yaw);
            bird.yRotO = yaw;
        }
    }
}