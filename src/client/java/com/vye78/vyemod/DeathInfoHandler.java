package com.vye78.vyemod;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.text.Text;

public class DeathInfoHandler {
    private static boolean wasDead = false;

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            boolean dead = client.player.isDead();
            if (dead && !wasDead && VyeModClient.deathInfo) {
                client.player.sendMessage(Text.literal("§c[VyeClientV3] §fMati di §eXYZ: "
                        + client.player.getBlockX() + ", " + client.player.getBlockY() + ", " + client.player.getBlockZ()), false);
            }
            wasDead = dead;
        });
    }
}
