package com.vye78.vyemod;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BoostScreen extends Screen {

    private static Integer oldRD, oldSD, oldGM, oldPT;
    private static Boolean oldCL, oldES;

    public BoostScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = 35;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§c§lKILL LAG §7(Cepatkan FPS)"),
                btn -> killLag()
        ).dimensions(cx - 120, y, 240, 24).build());
        y += 32;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§aRestore Setting"),
                btn -> restore()
        ).dimensions(cx - 120, y, 240, 20).build());
        y += 32;

        String[] mods = {"sodium", "immediatelyfast", "entityculling", "lithium", "ferritecore", "moreculling", "renderscale", "scalablelux"};
        String[] names = {"Sodium", "ImmediatelyFast", "Entity Culling", "Lithium", "FerriteCore", "MoreCulling", "RenderScale", "ScalableLux"};

        for (int i = 0; i < mods.length; i++) {
            boolean installed = FabricLoader.getInstance().isModLoaded(mods[i]);
            String status = installed ? "§aTerpasang" : "§cTidak Ada";
            this.addDrawableChild(ButtonWidget.builder(
                    Text.literal(names[i] + ": " + status),
                    btn -> {}
            ).dimensions(cx - 120, y, 240, 18).build());
            y += 20;
        }

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Back"),
                btn -> this.client.setScreen(new FeatureListScreen(Text.literal("VyeClientV3")))
        ).dimensions(cx - 50, this.height - 30, 100, 20).build());
    }

    private void killLag() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null) return;

        if (oldRD == null) {
            oldRD = mc.options.getViewDistance().getValue();
            oldSD = mc.options.getSimulationDistance().getValue();
            oldCL = mc.options.getClouds().getValue();
            oldES = mc.options.getEntityShadows().getValue();
            oldGM = mc.options.getGraphicsMode().getValue();
            oldPT = mc.options.getParticles().getValue();
        }

        mc.options.getViewDistance().setValue(4);
        mc.options.getSimulationDistance().setValue(4);
        mc.options.getClouds().setValue(net.minecraft.client.option.CloudRenderMode.OFF);
        mc.options.getEntityShadows().setValue(false);
        mc.options.getGraphicsMode().setValue(net.minecraft.client.option.GraphicsMode.FAST);
        mc.options.getParticles().setValue(net.minecraft.client.option.ParticleStatus.MINIMAL);
        mc.options.write();

        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§c[VyeClientV3] §fKill Lag aktif!"), false);
        }
    }

    private void restore() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null || oldRD == null) return;

        mc.options.getViewDistance().setValue(oldRD);
        mc.options.getSimulationDistance().setValue(oldSD);
        mc.options.getClouds().setValue(net.minecraft.client.option.CloudRenderMode.byId(oldCL ? 1 : 0));
        mc.options.getEntityShadows().setValue(oldES);
        mc.options.getGraphicsMode().setValue(net.minecraft.client.option.GraphicsMode.byId(oldGM));
        mc.options.getParticles().setValue(net.minecraft.client.option.ParticleStatus.byId(oldPT));
        mc.options.write();

        oldRD = null; oldSD = null; oldCL = null; oldES = null; oldGM = null; oldPT = null;

        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§a[VyeClientV3] §fSetting dikembalikan."), false);
        }
    }
}
