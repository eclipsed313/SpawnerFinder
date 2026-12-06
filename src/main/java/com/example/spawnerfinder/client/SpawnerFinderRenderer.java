package com.example.spawnerfinder.client;

import com.example.spawnerfinder.SpawnerFinder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(modid = SpawnerFinder.MODID, value = Dist.CLIENT)
public final class SpawnerFinderRenderer {
    private SpawnerFinderRenderer() {}

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS
                || !SpawnerFinderClient.isEnabled()
                || event.getPoseStack() == null) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;

        PoseStack pose = event.getPoseStack();
        Vec3 camera = event.getCamera().getPosition();
        pose.pushPose();
        pose.translate(-camera.x, -camera.y, -camera.z);

        VertexConsumer lines = mc.renderBuffers().bufferSource().getBuffer(RenderType.lines());
        for (BlockPos pos : SpawnerFinderClient.foundSpawners()) {
            double distance = mc.player.distanceToSqr(
                    pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
            if (distance > 128.0 * 128.0) continue;
            AABB box = new AABB(pos).inflate(0.035);
            LevelRenderer.renderLineBox(pose, lines, box, 1.0F, 0.25F, 0.05F, 1.0F);
        }
        pose.popPose();
        mc.renderBuffers().bufferSource().endBatch(RenderType.lines());
    }
}
