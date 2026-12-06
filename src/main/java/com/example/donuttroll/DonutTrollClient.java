package com.example.donuttroll;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public final class DonutTrollClient implements ClientModInitializer {
    private static KeyMapping openNotice;

    @Override
    public void onInitializeClient() {
        openNotice = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.donut_troll.open_notice",
                GLFW.GLFW_KEY_K,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openNotice.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new FakeNoticeScreen());
                }
            }
        });
    }

    private static final class FakeNoticeScreen extends Screen {
        private FakeNoticeScreen() {
            super(Component.literal("Server Notice"));
        }

        @Override
        protected void init() {
            int centerX = this.width / 2;
            int centerY = this.height / 2;
            this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                    Component.literal("Close"), button -> Minecraft.getInstance().setScreen(null)
            ).bounds(centerX - 50, centerY + 48, 100, 20).build());
        }

        @Override
        public void render(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float delta) {
            this.renderBackground(graphics, mouseX, mouseY, delta);
            int cx = this.width / 2;
            int cy = this.height / 2;
            graphics.fill(cx - 155, cy - 85, cx + 155, cy + 78, 0xF0202020);
            graphics.renderOutline(cx - 155, cy - 85, 310, 163, 0xFFB52B2B);
            graphics.drawCenteredString(this.font, Component.literal("DONUTSMP • SERVER NOTICE"), cx, cy - 65, 0xFFFF5555);
            graphics.drawCenteredString(this.font, Component.literal("Connection status: SUSPICIOUS"), cx, cy - 28, 0xFFFFFFFF);
            graphics.drawCenteredString(this.font, Component.literal("This is a LOCAL prank screen."), cx, cy - 5, 0xFFFFD36A);
            graphics.drawCenteredString(this.font, Component.literal("No message was sent to DonutSMP."), cx, cy + 15, 0xFFBDBDBD);
            super.render(graphics, mouseX, mouseY, delta);
        }

        @Override
        public boolean shouldPause() {
            return false;
        }
    }
}
