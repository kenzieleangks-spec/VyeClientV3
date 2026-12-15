package com.vye78.vyemod;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ColorScreen extends Screen {

    private static final String[] NAMES = {
            "§cRed", "§aGreen", "§9Blue", "§eYellow",
            "§bCyan", "§dMagenta", "§fWhite", "§7Gray"
    };

    private static final int[] VALS = {
            0xFF0000, 0x00FF00, 0x0000FF, 0xFFFF00,
            0x00FFFF, 0xFF00FF, 0xFFFFFF, 0x808080
    };

    public ColorScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int sy = 50;

        for (int i = 0; i < NAMES.length; i++) {
            final int c = VALS[i];
            int x = cx - 160 + (i % 2) * 165;
            int y = sy + (i / 2) * 30;

            this.addDrawableChild(ButtonWidget.builder(
                    Text.literal(NAMES[i]),
                    btn -> {
                        VyeModClient.outlineColor = c;
                        VyeModClient.saveConfig();
                    }
            ).dimensions(x, y, 155, 20).build());
        }

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Back"),
                btn -> this.client.setScreen(new FeatureListScreen(Text.literal("VyeClientV3")))
        ).dimensions(cx - 50, sy + 140, 100, 20).build());
    }
}
