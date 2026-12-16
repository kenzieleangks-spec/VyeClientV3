package com.vye78.vyemod;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import org.lwjgl.glfw.GLFW;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;

public class HudRenderer implements HudRenderCallback {

    @Override
    public void onHudRender(DrawContext ctx, RenderTickCounter counter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        int screenW = mc.getWindow().getScaledWidth();
        int screenH = mc.getWindow().getScaledHeight();
        int y = 4;
        int color = 0xFFFFFFFF;

        // FPS
        if (VyeModClient.showFps) {
            String s = "FPS: " + mc.getCurrentFps();
            ctx.drawText(mc.textRenderer, s, screenW - mc.textRenderer.getWidth(s) - 4, y, color, true);
            y += 10;
        }

        // Ping
        if (VyeModClient.showPing) {
            PlayerListEntry e = mc.getNetworkHandler() != null
                    ? mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()) : null;
            int ping = e != null ? e.getLatency() : -1;
            String s = "Ping: " + (ping >= 0 ? ping + "ms" : "N/A");
            ctx.drawText(mc.textRenderer, s, screenW - mc.textRenderer.getWidth(s) - 4, y, color, true);
            y += 10;
        }

        // Server Info
        if (VyeModClient.showServerInfo) {
            ServerInfo si = mc.getCurrentServerEntry();
            String serverName = si != null ? si.name : (mc.isInSingleplayer() ? "Singleplayer" : "Unknown");
            String s = "Server: " + serverName;
            ctx.drawText(mc.textRenderer, s, screenW - mc.textRenderer.getWidth(s) - 4, y, color, true);
            y += 10;
        }

        // Coords
        if (VyeModClient.showCoords) {
            String s = String.format("XYZ: %d, %d, %d",
                    mc.player.getBlockX(), mc.player.getBlockY(), mc.player.getBlockZ());
            ctx.drawText(mc.textRenderer, s, screenW - mc.textRenderer.getWidth(s) - 4, y, color, true);
            y += 10;
        }

        // CPS
        if (VyeModClient.showCps) {
            String s = "CPS: " + CpsHandler.getLeftCps() + " | " + CpsHandler.getRightCps();
            ctx.drawText(mc.textRenderer, s, screenW - mc.textRenderer.getWidth(s) - 4, y, color, true);
            y += 10;
        }

        // Facing
        if (VyeModClient.showFacing) {
            String s = "Facing: " + mc.player.getHorizontalFacing().getName();
            ctx.drawText(mc.textRenderer, s, screenW - mc.textRenderer.getWidth(s) - 4, y, color, true);
            y += 10;
        }

        // Time
        if (VyeModClient.showTime) {
            String s = "Time: " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            ctx.drawText(mc.textRenderer, s, screenW - mc.textRenderer.getWidth(s) - 4, y, color, true);
            y += 10;
        }

        // Potion Timer
        if (VyeModClient.potionTimer) {
            Collection<StatusEffectInstance> effects = mc.player.getStatusEffects();
            for (StatusEffectInstance ef : effects) {
                String name = ef.getEffectType().value().getName().getString();
                int sec = ef.getDuration() / 20;
                String s = name + " " + sec + "s";
                ctx.drawText(mc.textRenderer, s, screenW - mc.textRenderer.getWidth(s) - 4, y, 0xFFFFFF00, true);
                y += 10;
            }
        }

        // Armor Status (kiri atas)
if (VyeModClient.armorStatus) {
    int ay = 4;
    int ax = 4;
    for (ItemStack stack : mc.player.getArmorItems()) {
        if (!stack.isEmpty()) {
            ctx.drawItem(stack, ax, ay);
            int max = stack.getMaxDamage();
            int cur = max - stack.getDamage();
            if (max > 0) {
                String dur = cur + "/" + max;
                ctx.drawText(mc.textRenderer, dur, ax, ay + 16, 0xFFFFFFFF, true);
            }
            ax += 30;
        }
    }
}

        // Keystrokes (kiri bawah)
        if (VyeModClient.showKeystrokes) {
            int kx = 6;
            int ky = screenH - 70;
            boolean W = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_W);
            boolean A = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_A);
            boolean S = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_S);
            boolean D = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_D);
            key(ctx, mc, "W", kx + 20, ky, W);
            key(ctx, mc, "A", kx, ky + 20, A);
            key(ctx, mc, "S", kx + 20, ky + 20, S);
            key(ctx, mc, "D", kx + 40, ky + 20, D);
        }
    }

    private void key(DrawContext ctx, MinecraftClient mc, String k, int x, int y, boolean p) {
        ctx.fill(x, y, x + 18, y + 18, p ? 0x80FFFFFF : 0x40000000);
        ctx.drawText(mc.textRenderer, k, x + 5, y + 5, 0xFFFFFFFF, true);
    }
}
