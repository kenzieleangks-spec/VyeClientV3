package com.vye78.vyemod;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;

public class BlockOutlineHandler {

    public static void register() {
        WorldRenderEvents.BEFORE_BLOCK_OUTLINE.register((ctx, hit) -> {
            if (!VyeModClient.blockOutline) return true;
            if (hit == null || hit.getType() != HitResult.Type.BLOCK) return true;

            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null) return true;

            BlockHitResult bh = (BlockHitResult) hit;
            Box box = new Box(bh.getBlockPos()).expand(0.002);

            int c = VyeModClient.outlineColor;
            float r = ((c >> 16) & 0xFF) / 255f;
            float g = ((c >> 8) & 0xFF) / 255f;
            float b = (c & 0xFF) / 255f;

            MatrixStack m = ctx.matrixStack();
            VertexConsumerProvider vcp = ctx.consumers();
            if (m == null || vcp == null) return true;

            VertexConsumer vc = vcp.getBuffer(RenderLayer.getLines());
            draw(vc, m, box, r, g, b);
            return false;
        });
    }

    private static void draw(VertexConsumer vc, MatrixStack m, Box box, float r, float g, float b) {
        float x1 = (float) box.minX, y1 = (float) box.minY, z1 = (float) box.minZ;
        float x2 = (float) box.maxX, y2 = (float) box.maxY, z2 = (float) box.maxZ;

        l(vc, m, x1, y1, z1, x2, y1, z1, r, g, b);
        l(vc, m, x2, y1, z1, x2, y1, z2, r, g, b);
        l(vc, m, x2, y1, z2, x1, y1, z2, r, g, b);
        l(vc, m, x1, y1, z2, x1, y1, z1, r, g, b);

        l(vc, m, x1, y2, z1, x2, y2, z1, r, g, b);
        l(vc, m, x2, y2, z1, x2, y2, z2, r, g, b);
        l(vc, m, x2, y2, z2, x1, y2, z2, r, g, b);
        l(vc, m, x1, y2, z2, x1, y2, z1, r, g, b);

        l(vc, m, x1, y1, z1, x1, y2, z1, r, g, b);
        l(vc, m, x2, y1, z1, x2, y2, z1, r, g, b);
        l(vc, m, x2, y1, z2, x2, y2, z2, r, g, b);
        l(vc, m, x1, y1, z2, x1, y2, z2, r, g, b);
    }

    private static void l(VertexConsumer vc, MatrixStack m, float x1, float y1, float z1,
                          float x2, float y2, float z2, float r, float g, float b) {
        vc.vertex(m.peek().getPositionMatrix(), x1, y1, z1).color(r, g, b, 1f).normal(0, 1, 0);
        vc.vertex(m.peek().getPositionMatrix(), x2, y2, z2).color(r, g, b, 1f).normal(0, 1, 0);
    }
}
