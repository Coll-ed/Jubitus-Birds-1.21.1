package com.jubitus.birds.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class BirdBehavior {
    // 鸟的基础飞行高度
    private static final double BASE_Y = 10.0;
    // 浮动幅度
    private static final double FLOAT_AMPLITUDE = 0.5;
    // 浮动速度
    private static final double FLOAT_SPEED = 0.05;
    // 水平移动速度
    private static final double MOVE_SPEED = 0.02;

    public static void tick(Entity bird) {
        // 计算浮动偏移
        double floatOffset = Math.sin(bird.tickCount * FLOAT_SPEED) * FLOAT_AMPLITUDE;

        // 水平圆形运动
        double angle = bird.tickCount * 0.02;
        double moveX = Math.cos(angle) * MOVE_SPEED;
        double moveZ = Math.sin(angle) * MOVE_SPEED;

        // 如果鸟还没设置初始高度，就设置一下
        if (bird.tickCount < 5) {
            bird.setPos(bird.getX(), BASE_Y, bird.getZ());
        }

        // 手动更新位置
        bird.setPos(
                bird.getX() + moveX,
                BASE_Y + floatOffset,
                bird.getZ() + moveZ
        );

        // 设置一个朝向（可选，让鸟面朝移动方向）
        Vec3 movement = new Vec3(moveX, 0, moveZ);
        if (movement.lengthSqr() > 0.0001) {
            float yaw = (float) Math.toDegrees(Math.atan2(moveZ, moveX)) - 90.0F;
            bird.setYRot(yaw);
            bird.yRotO = yaw;
        }
    }
}