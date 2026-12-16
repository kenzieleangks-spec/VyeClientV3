package com.vye78.vyemod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BoostScreen extends Screen {

    private static Integer oldRD, oldSD, oldMaxFps;

    public BoostScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = 40;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§c§lTURBO FPS BOOST"),
                btn -> turboBoost()
        ).dimensions(cx - 120, y, 240, 26).build());
        y += 32;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§eBoost Ringan"),
                btn -> lightBoost()
        ).dimensions(cx - 120, y, 240, 22).build());
        y += 28;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§aRestore Setting"),
                btn -> restore()
        ).dimensions(cx - 120, y, 240, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Back"),
                btn -> this.client.setScreen(new FeatureListScreen(Text.literal("VyeClientV3")))
        ).dimensions(cx - 50, this.height - 30, 100, 20).build());
    }

    private void saveOld() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (oldRD == null) {
            oldRD = mc.options.getViewDistance().getValue();
            oldSD = mc.options.getSimulationDistance().getValue();
            oldMaxFps = mc.options.getMaxFps().getValue();
        }
    }

    private void turboBoost() {
        apply(2, 2, 30, "TURBO BOOST");
    }

    private void lightBoost() {
        apply(6, 6, 120, "BOOST RINGAN");
    }

    private void apply(int rd, int sd, int fps, String name) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null) return;
        saveOld();

        mc.options.getViewDistance().setValue(rd);
        mc.options.getSimulationDistance().setValue(sd);
        mc.options.getMaxFps().setValue(fps);
        mc.options.write();

        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§c[VyeClientV3] §f" + name + " aktif! RD " + rd + " / SD " + sd + " / FPS " + fps), false);
        }
    }

    private void restore() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null || oldRD == null) return;

        mc.options.getViewDistance().setValue(oldRD);
        mc.options.getSimulationDistance().setValue(oldSD);
        mc.options.getMaxFps().setValue(oldMaxFps);
        mc.options.write();

        oldRD = null;
        oldSD = null;
        oldMaxFps = null;

        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§a[VyeClientV3] §fSetting dikembalikan."), false);
        }
    }
}
