package com.vye78.vyemod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GraphicsMode;
import net.minecraft.client.option.ParticleStatus;
import net.minecraft.text.Text;

public class BoostScreen extends Screen {

    private static Integer oldRD, oldSD, oldMaxFps, oldGM, oldPT, oldClouds;
    private static Boolean oldShadows;

    public BoostScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = 35;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§c§lTURBO FPS BOOST §7(MAX)"),
                btn -> turboBoost()
        ).dimensions(cx - 130, y, 260, 26).build());
        y += 32;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§eBoost Ringan"),
                btn -> lightBoost()
        ).dimensions(cx - 130, y, 260, 22).build());
        y += 28;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§aRestore Setting"),
                btn -> restore()
        ).dimensions(cx - 130, y, 260, 20).build());
        y += 28;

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
            oldGM = mc.options.getGraphicsMode().getValue();
            oldPT = mc.options.getParticles().getValue();
            oldClouds = mc.options.getCloudRenderMode().getValue();
            oldShadows = mc.options.getEntityShadows().getValue();
        }
    }

    private void turboBoost() {
        apply(2, 2, 30, GraphicsMode.FAST, ParticleStatus.MINIMAL, CloudRenderMode.OFF, false, "TURBO BOOST");
    }

    private void lightBoost() {
        apply(6, 6, 120, GraphicsMode.FAST, ParticleStatus.DECREASED, CloudRenderMode.FAST, true, "BOOST RINGAN");
    }

    private void apply(int rd, int sd, int fps, GraphicsMode gm, ParticleStatus pt,
                       CloudRenderMode clouds, boolean shadows, String name) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null) return;
        saveOld();

        mc.options.getViewDistance().setValue(rd);
        mc.options.getSimulationDistance().setValue(sd);
        mc.options.getMaxFps().setValue(fps);
        mc.options.getGraphicsMode().setValue(gm);
        mc.options.getParticles().setValue(pt);
        mc.options.getCloudRenderMode().setValue(clouds);
        mc.options.getEntityShadows().setValue(shadows);
        mc.options.write();

        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§c[VyeClientV3] §f" + name + " aktif! Semua grafik berat dimatikan."), false);
        }
    }

    private void restore() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null || oldRD == null) return;

        mc.options.getViewDistance().setValue(oldRD);
        mc.options.getSimulationDistance().setValue(oldSD);
        mc.options.getMaxFps().setValue(oldMaxFps);
        mc.options.getGraphicsMode().setValue(GraphicsMode.byId(oldGM));
        mc.options.getParticles().setValue(ParticleStatus.byId(oldPT));
        mc.options.getCloudRenderMode().setValue(CloudRenderMode.byId(oldClouds));
        mc.options.getEntityShadows().setValue(oldShadows);
        mc.options.write();

        oldRD = null; oldSD = null; oldMaxFps = null;
        oldGM = null; oldPT = null; oldClouds = null; oldShadows = null;

        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§a[VyeClientV3] §fSetting dikembalikan."), false);
        }
    }
}
