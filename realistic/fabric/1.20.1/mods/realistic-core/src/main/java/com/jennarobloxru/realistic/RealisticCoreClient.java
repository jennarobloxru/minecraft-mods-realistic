package com.jennarobloxru.realistic;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/**
 * Entry point for original Minecraft Realistic client features.
 */
public final class RealisticCoreClient implements ClientModInitializer {
    private static KeyBinding cinematicToggle;
    private static boolean cinematicMode;

    @Override
    public void onInitializeClient() {
        cinematicToggle = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.realistic_core.toggle_cinematic",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "category.realistic_core"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(RealisticCoreClient::onEndClientTick);
    }

    private static void onEndClientTick(MinecraftClient client) {
        while (cinematicToggle.wasPressed()) {
            cinematicMode = !cinematicMode;
            client.options.hudHidden = cinematicMode;

            if (client.player != null) {
                client.player.sendMessage(
                        Text.translatable(cinematicMode
                                ? "message.realistic_core.cinematic_on"
                                : "message.realistic_core.cinematic_off"),
                        true
                );
            }
        }
    }
}
