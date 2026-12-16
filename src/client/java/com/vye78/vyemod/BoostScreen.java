package com.vye78.vyemod;

import net.fabricmc.loader.api.FabricLoader;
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
        int y = 30;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§c§lFIX LAG / FPS BOOST"),
                btn -> fixLag()
        ).dimensions(cx - 120, y, 240, 24).build());
        y += 30;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§aRestore Setting"),
                btn -> restore()
        ).dimensions(cx - 120, y, 240, 20).build());
        y += 30;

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

    private void fixLag() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null) return;

        if (oldRD == null) {
            oldRD = mc.options.getViewDistance().getValue();
            oldSD = mc.options.getSimulationDistance().getValue();
            oldMaxFps = mc.options.getMaxFps().getValue();
        }

        // Turunin setting grafis berat langsung
        mc.options.getViewDistance().setValue(4);
        mc.options.getSimulationDistance().setValue(4);
        mc.options.getMaxFps().setValue(60);

        mc.options.write();

        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§c[VyeClientV3] §fFIX LAG aktif! Render 4, Simulasi 4, FPS 60."), false);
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
