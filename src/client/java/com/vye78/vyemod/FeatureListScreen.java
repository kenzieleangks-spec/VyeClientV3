package com.vye78.vyemod;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class FeatureListScreen extends Screen {

    public FeatureListScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int sy = 20;
        int gap = 22;

        // Kolom Kiri: HUD
        addToggle(cx - 155, sy, "FPS", VyeModClient.showFps, v -> VyeModClient.showFps = v);
        addToggle(cx - 155, sy + gap, "Ping", VyeModClient.showPing, v -> VyeModClient.showPing = v);
        addToggle(cx - 155, sy + gap * 2, "Coords", VyeModClient.showCoords, v -> VyeModClient.showCoords = v);
        addToggle(cx - 155, sy + gap * 3, "CPS", VyeModClient.showCps, v -> VyeModClient.showCps = v);
        addToggle(cx - 155, sy + gap * 4, "Keystrokes", VyeModClient.showKeystrokes, v -> VyeModClient.showKeystrokes = v);
        addToggle(cx - 155, sy + gap * 5, "Facing", VyeModClient.showFacing, v -> VyeModClient.showFacing = v);
        addToggle(cx - 155, sy + gap * 6, "Time", VyeModClient.showTime, v -> VyeModClient.showTime = v);
        addToggle(cx - 155, sy + gap * 7, "Armor", VyeModClient.armorStatus, v -> VyeModClient.armorStatus = v);
        addToggle(cx - 155, sy + gap * 8, "Potion", VyeModClient.potionTimer, v -> VyeModClient.potionTimer = v);

        // Kolom Kanan: Utility
        addToggle(cx + 5, sy, "Night Vision", VyeModClient.nightVision, v -> VyeModClient.nightVision = v);
        addToggle(cx + 5, sy + gap, "Block Outline", VyeModClient.blockOutline, v -> VyeModClient.blockOutline = v);
        addToggle(cx + 5, sy + gap * 2, "Death Info", VyeModClient.deathInfo, v -> VyeModClient.deathInfo = v);
        addToggle(cx + 5, sy + gap * 3, "Server Info", VyeModClient.showServerInfo, v -> VyeModClient.showServerInfo = v);
        addToggle(cx + 5, sy + gap * 4, "Zoom (C)", VyeModClient.zoomEnabled, v -> VyeModClient.zoomEnabled = v);

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§6FPS Boost"),
                btn -> this.client.setScreen(new BoostScreen(Text.literal("FPS Boost")))
        ).dimensions(cx + 5, sy + gap * 5, 150, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("§bWarna Outline"),
                btn -> this.client.setScreen(new ColorScreen(Text.literal("Block Outline Color")))
        ).dimensions(cx + 5, sy + gap * 6, 150, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Close"),
                btn -> {
                    VyeModClient.saveConfig();
                    this.close();
                }
        ).dimensions(cx - 50, this.height - 30, 100, 20).build());
    }

    private void addToggle(int x, int y, String name, boolean current, java.util.function.Consumer<Boolean> setter) {
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal(name + ": " + (current ? "§aON" : "§cOFF")),
                btn -> {
                    boolean nv = !getCurrent(name);
                    setter.accept(nv);
                    btn.setMessage(Text.literal(name + ": " + (nv ? "§aON" : "§cOFF")));
                    VyeModClient.saveConfig();
                }
        ).dimensions(x, y, 150, 20).build());
    }

    private boolean getCurrent(String name) {
        return switch (name) {
            case "FPS" -> VyeModClient.showFps;
            case "Ping" -> VyeModClient.showPing;
            case "Coords" -> VyeModClient.showCoords;
            case "CPS" -> VyeModClient.showCps;
            case "Keystrokes" -> VyeModClient.showKeystrokes;
            case "Facing" -> VyeModClient.showFacing;
            case "Time" -> VyeModClient.showTime;
            case "Armor" -> VyeModClient.armorStatus;
            case "Potion" -> VyeModClient.potionTimer;
            case "Night Vision" -> VyeModClient.nightVision;
            case "Block Outline" -> VyeModClient.blockOutline;
            case "Death Info" -> VyeModClient.deathInfo;
            case "Server Info" -> VyeModClient.showServerInfo;
            case "Zoom (C)" -> VyeModClient.zoomEnabled;
            default -> false;
        };
    }
}
