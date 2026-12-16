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

        // ===== KIRI ATAS: Teks HUD =====
        int x = 4;
        int y = 4;
        int color = 0xFFFFFFFF;

        if (VyeModClient.showFps) {
            ctx.drawText(mc.textRenderer, "FPS: " + mc.getCurrentFps(), x, y, color, true);
            y += 10;
        }
        if (VyeModClient.showPing) {
            PlayerListEntry e = mc.getNetworkHandler() != null
                    ? mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()) : null;
            int ping = e != null ? e.getLatency() : -1;
            ctx.drawText(mc.textRenderer, "Ping: " + (ping >= 0 ? ping + "ms" : "N/A"), x, y, color, true);
            y += 10;
        }
        if (VyeModClient.showServerInfo) {
            ServerInfo si = mc.getCurrentServerEntry();
            String name = si != null ? si.name : (mc.isInSingleplayer() ? "Singleplayer" : "Unknown");
            ctx.drawText(mc.textRenderer, "Server: " + name, x, y, color, true);
            y += 10;
        }
        if (VyeModClient.showCoords) {
            ctx.drawText(mc.textRenderer, String.format("XYZ: %d, %d, %d",
                    mc.player.getBlockX(), mc.player.getBlockY(), mc.player.getBlockZ()), x, y, color, true);
            y += 10;
        }
        if (VyeModClient.showCps) {
            ctx.drawText(mc.textRenderer, "CPS: " + CpsHandler.getLeftCps() + " | " + CpsHandler.getRightCps(), x, y, color, true);
            y += 10;
        }
        if (VyeModClient.showFacing) {
            ctx.drawText(mc.textRenderer, "Facing: " + mc.player.getHorizontalFacing().getName(), x, y, color, true);
            y += 10;
        }
        if (VyeModClient.showTime) {
            ctx.drawText(mc.textRenderer, "Time: " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")), x, y, color, true);
            y += 10;
        }

        // ===== KEYSTROKES: di kanan teks HUD, masih kiri atas =====
        if (VyeModClient.showKeystrokes) {
            int kx = 130;
            int ky = 4;
            boolean W = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_W);
            boolean A = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_A);
            boolean S = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_S);
            boolean D = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_D);
            key(ctx, mc, "W", kx + 20, ky, W);
            key(ctx, mc, "A", kx, ky + 20, A);
            key(ctx, mc, "S", kx + 20, ky + 20, S);
            key(ctx, mc, "D", kx + 40, ky + 20, D);
        }

        // ===== POTION TIMER: kanan atas =====
        if (VyeModClient.potionTimer) {
            Collection<StatusEffectInstance> effects = mc.player.getStatusEffects();
            int py = 4;
            for (StatusEffectInstance ef : effects) {
                String name = ef.getEffectType().value().getName().getString();
                int sec = ef.getDuration() / 20;
                String s = name + " " + sec + "s";
                ctx.drawText(mc.textRenderer, s, screenW - mc.textRenderer.getWidth(s) - 24, py, 0xFFFFFF00, true);
                py += 10;
            }
        }

        // ===== ARMOR: di samping hotbar =====
        if (VyeModClient.armorStatus) {
            int hotbarY = screenH - 22;
            int ax = VyeModClient.armorLeft ? 4 : screenW - 90;
            for (ItemStack stack : mc.player.getArmorItems()) {
                if (!stack.isEmpty()) {
                    ctx.drawItem(stack, ax, hotbarY);
                    int max = stack.getMaxDamage();
                    int cur = max - stack.getDamage();
                    if (max > 0) {
                        String pct = (cur * 100 / max) + "%";
                        ctx.drawText(mc.textRenderer, pct, ax + 2, hotbarY + 18, 0xFFFFFFFF, true);
                    }
                    ax += 22;
                }
            }
        }
    }

    private void key(DrawContext ctx, MinecraftClient mc, String k, int x, int y, boolean p) {
        ctx.fill(x, y, x + 18, y + 18, p ? 0x80FFFFFF : 0x40000000);
        ctx.drawText(mc.textRenderer, k, x + 5, y + 5, 0xFFFFFFFF, true);
    }
          }
