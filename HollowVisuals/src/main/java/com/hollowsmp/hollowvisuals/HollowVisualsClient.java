package com.hollowsmp.hollowvisuals;

import com.hollowsmp.hollowvisuals.config.HollowConfig;
import com.hollowsmp.hollowvisuals.gui.HollowConfigScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class HollowVisualsClient implements ClientModInitializer {
    public static final String MOD_ID = "hollowvisuals";
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        HollowConfig.load();
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.hollowvisuals.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.hollowvisuals"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new HollowConfigScreen(null));
                }
            }
        });
    }
}
