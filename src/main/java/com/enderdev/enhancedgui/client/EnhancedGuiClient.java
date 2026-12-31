package com.enderdev.enhancedgui.client;

import com.enderdev.enhancedgui.ModConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import org.lwjgl.glfw.GLFW;

public class EnhancedGuiClient implements ClientModInitializer {
    public static KeyMapping openGuiKey;

    @Override
    public void onInitializeClient() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.enhancedgui.openGui",
                GLFW.GLFW_KEY_H,
                Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.consumeClick()) {
                client.setScreen(new EnhancedGuiScreen());
            }
        });

        HighlightRenderer.init();

    }

    public static ModConfig config() {
        return ModConfig.get();
    }
}
