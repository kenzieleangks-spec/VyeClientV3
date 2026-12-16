package com.vye78.vyemod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.List;

public class VyeModClient implements ClientModInitializer {

    public static final KeyBinding OPEN_GUI = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.vyemod.open_gui", InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT, "category.vyemod"));

    public static final KeyBinding ZOOM_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.vyemod.zoom", InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_C, "category.vyemod"));

    public static boolean showFps = true, showPing = true, showCoords = true,
            showCps = true, showKeystrokes = true, showFacing = true, showTime = true,
            nightVision = false, blockOutline = true, deathInfo = true,
            armorStatus = true, potionTimer = true, zoomEnabled = true,
            showServerInfo = true, armorLeft = true;

    public static int outlineColor = 0x00FFFF;
    private static File configFile;
    private static int originalFov = -1;

    @Override
    public void onInitializeClient() {
        configFile = new File(MinecraftClient.getInstance().runDirectory, "config/vyemod.txt");
        loadConfig();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_GUI.wasPressed()) {
                if (client.currentScreen == null && client.player != null)
                    client.setScreen(new FeatureListScreen(Text.literal("VyeClientV3")));
            }

            if (client.player != null) {
                CpsHandler.onTick(client.options.attackKey.isPressed(), client.options.useKey.isPressed());

                if (nightVision) {
                    client.player.addStatusEffect(new StatusEffectInstance(
                            StatusEffects.NIGHT_VISION, 300, 0, false, false, false));
                }
            }

            if (zoomEnabled && client.options != null) {
                if (ZOOM_KEY.isPressed()) {
                    if (originalFov == -1) originalFov = client.options.getFov().getValue();
                    client.options.getFov().setValue(30);
                } else if (originalFov != -1) {
                    client.options.getFov().setValue(originalFov);
                    originalFov = -1;
                }
            }
        });

        HudRenderCallback.EVENT.register(new HudRenderer());
        DeathInfoHandler.register();
        BlockOutlineHandler.register();
    }

    public static void saveConfig() {
        try {
            if (configFile == null) return;
            configFile.getParentFile().mkdirs();
            try (FileWriter fw = new FileWriter(configFile)) {
                fw.write("showFps=" + showFps + "\nshowPing=" + showPing + "\nshowCoords=" + showCoords + "\n");
                fw.write("showCps=" + showCps + "\nshowKeystrokes=" + showKeystrokes + "\nshowFacing=" + showFacing + "\n");
                fw.write("showTime=" + showTime + "\nnightVision=" + nightVision + "\nblockOutline=" + blockOutline + "\n");
                fw.write("deathInfo=" + deathInfo + "\narmorStatus=" + armorStatus + "\npotionTimer=" + potionTimer + "\n");
                fw.write("zoomEnabled=" + zoomEnabled + "\nshowServerInfo=" + showServerInfo + "\n");
                fw.write("armorLeft=" + armorLeft + "\noutlineColor=" + outlineColor + "\n");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void loadConfig() {
        try {
            if (configFile == null || !configFile.exists()) return;
            List<String> lines = Files.readAllLines(configFile.toPath());
            for (String line : lines) {
                String[] p = line.split("=", 2);
                if (p.length < 2) continue;
                String k = p[0].trim(), v = p[1].trim();
                switch (k) {
                    case "showFps" -> showFps = Boolean.parseBoolean(v);
                    case "showPing" -> showPing = Boolean.parseBoolean(v);
                    case "showCoords" -> showCoords = Boolean.parseBoolean(v);
                    case "showCps" -> showCps = Boolean.parseBoolean(v);
                    case "showKeystrokes" -> showKeystrokes = Boolean.parseBoolean(v);
                    case "showFacing" -> showFacing = Boolean.parseBoolean(v);
                    case "showTime" -> showTime = Boolean.parseBoolean(v);
                    case "nightVision" -> nightVision = Boolean.parseBoolean(v);
                    case "blockOutline" -> blockOutline = Boolean.parseBoolean(v);
                    case "deathInfo" -> deathInfo = Boolean.parseBoolean(v);
                    case "armorStatus" -> armorStatus = Boolean.parseBoolean(v);
                    case "potionTimer" -> potionTimer = Boolean.parseBoolean(v);
                    case "zoomEnabled" -> zoomEnabled = Boolean.parseBoolean(v);
                    case "showServerInfo" -> showServerInfo = Boolean.parseBoolean(v);
                    case "armorLeft" -> armorLeft = Boolean.parseBoolean(v);
                    case "outlineColor" -> outlineColor = Integer.parseInt(v);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}
