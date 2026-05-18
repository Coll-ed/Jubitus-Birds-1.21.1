package com.jubitus.birds.render;

import com.jubitus.birds.JubitusBirds;
import com.jubitus.birds.entity.ClientBird;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.ParrotModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class ClientBirdRenderer extends EntityRenderer<ClientBird> {

    private static final ResourceLocation PARROT_TEXTURE =
            ResourceLocation.withDefaultNamespace("textures/entity/parrot/parrot_red_blue.png");
    private final ParrotModel model;

    public ClientBirdRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new ParrotModel(context.bakeLayer(ModelLayers.PARROT));
    }

    @Override
    public void render(ClientBird entity, float entityYaw, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(1.2F, 1.2F, 1.2F);

        // 因为 ParrotModel.setupAnim 需要 Parrot 实体，但我们的是 ClientBird，直接跳过动画调用，手动控制模型姿态
        this.model.root().getAllParts().forEach(part -> {
            part.resetPose();
        });

        VertexConsumer vertexConsumer = buffer.getBuffer(this.model.renderType(PARROT_TEXTURE));
        this.model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(ClientBird entity) {
        return PARROT_TEXTURE;
    }
}