package com.example.shaderloader;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ShaderLoaderClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("shaderloader");
    private static KeyBinding openKey;

    @Override
    public void onInitializeClient() {
        ShaderPackManager.init();
        LOGGER.info("Shader folder: {}", ShaderPackManager.getPackDir());

        openKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.shaderloader.open", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K,
                KeyBinding.Category.create(Identifier.of("shaderloader", "main"))));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openKey.wasPressed()) {
                client.setScreen(new ShaderPackScreen(client.currentScreen));
            }
        });

        ShaderRenderer.onPackChanged(ShaderPackManager.getActivePath());
    }
}
