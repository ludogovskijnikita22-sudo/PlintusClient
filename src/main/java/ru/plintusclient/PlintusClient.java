package ru.plintusclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.LiteralText;
import org.lwjgl.glfw.GLFW;

public class PlintusClient implements ClientModInitializer {
    private KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        ClientConfig.load();
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.plintusclient.open_gui", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, "category.plintusclient"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) client.openScreen(new PlintusClickScreen());
        });

        HudRenderCallback.EVENT.register((matrices, tickDelta) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!ClientConfig.hud || client.player == null || client.world == null) return;

            int x = 8, y = 8;
            int lines = (ClientConfig.showWatermark ? 1 : 0)
                    + (ClientConfig.showFps ? 1 : 0) + (ClientConfig.showCoords ? 1 : 0);
            if (lines == 0) return;
            int width = 176;
            net.minecraft.client.gui.DrawableHelper.fill(matrices, x-4, y-4, x+width, y+lines*12+4, 0xA91A2030);
            int row = 0;
            if (ClientConfig.showWatermark) {
                client.textRenderer.drawWithShadow(matrices, new LiteralText("P  PlintusClient"),
                        x, y + row++*12, 0xFFD8B4FE);
            }
            if (ClientConfig.showFps) {
                client.textRenderer.drawWithShadow(matrices,
                        new LiteralText("FPS: " + MinecraftClient.getCurrentFps()),
                        x, y + row++*12, 0xFFF3F4F6);
            }
            if (ClientConfig.showCoords) {
                String xyz = String.format("XYZ: %.1f  %.1f  %.1f",
                        client.player.getX(), client.player.getY(), client.player.getZ());
                client.textRenderer.drawWithShadow(matrices, new LiteralText(xyz),
                        x, y + row*12, 0xFFF3F4F6);
            }
        });
    }
}
