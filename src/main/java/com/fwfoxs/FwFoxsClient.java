package com.fwfoxs;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.util.math.Box;
import org.lwjgl.glfw.GLFW;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class FwFoxsClient implements ClientModInitializer {
    // Kılıca dönme süresi: 8 saniye // FILL: istersen değiştir
    private static final long SWORD_DURATION_MS = 8000L;

    public static boolean nauqMid = true;
    public static final Map<UUID, Long> SWORDED = new ConcurrentHashMap<>();

    private static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.fwfoxs.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_U, "category.fwfoxs"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new FwFoxsScreen());
                }
            }

            if (client.world == null || client.player == null) {
                SWORDED.clear();
                return;
            }

            long now = System.currentTimeMillis();

            if (nauqMid) {
                for (Entity entity : client.world.getEntities()) {
                    if (!(entity instanceof FireworkRocketEntity rocket)) continue;

                    Box box = rocket.getBoundingBox().expand(0.3);
                    for (PlayerEntity player : client.world.getEntitiesByClass(
                            PlayerEntity.class, box, p -> p != client.player)) {
                        SWORDED.put(player.getUuid(), now + SWORD_DURATION_MS);
                    }
                }
            }

            SWORDED.values().removeIf(expire -> expire < now);
        });
    }

    public static boolean isSworded(PlayerEntity player) {
        Long expire = SWORDED.get(player.getUuid());
        return expire != null && expire > System.currentTimeMillis();
    }
}
