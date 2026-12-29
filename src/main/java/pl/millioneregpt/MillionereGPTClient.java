package pl.millioneregpt;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.glfw.GLFW;

public final class MillionereGPTClient implements ClientModInitializer {
    private static KeyMapping openDashboardKey;

    @Override
    public void onInitializeClient() {
        openDashboardKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.millioneregpt.open_dashboard",
                GLFW.GLFW_KEY_M,
                "category.millioneregpt"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openDashboardKey.consumeClick()) {
                if (client.player != null) {
                    client.setScreen(new MillionereDashboardScreen());
                }
            }
        });
    }

    private static final class MillionereDashboardScreen extends Screen {
        protected MillionereDashboardScreen() {
            super(Component.literal("Millionere GPT"));
        }

        @Override
        public void render(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float delta) {
            renderBackground(graphics, mouseX, mouseY, delta);

            int centerX = this.width / 2;
            int centerY = this.height / 2;
            int panelWidth = 260;
            int panelHeight = 150;
            int left = centerX - panelWidth / 2;
            int top = centerY - panelHeight / 2;

            graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xEE171326);
            graphics.renderOutline(left, top, panelWidth, panelHeight, 0xFF8B5CF6);

            graphics.drawCenteredString(this.font, "MILLIONERE GPT", centerX, top + 14, 0xFFD8B4FE);
            graphics.drawCenteredString(this.font, "Cel: 1 000 000$", centerX, top + 43, 0xFFFFFFFF);
            graphics.drawCenteredString(this.font, "Status: panel uruchomiony", centerX, top + 67, 0xFFB7F7C5);
            graphics.drawCenteredString(this.font, "Analiza postepow: w przygotowaniu", centerX, top + 91, 0xFFD1D5DB);
            graphics.drawCenteredString(this.font, "ESC - zamknij", centerX, top + 125, 0xFF9CA3AF);

            super.render(graphics, mouseX, mouseY, delta);
        }

        @Override
        public boolean isPauseScreen() {
            return false;
        }
    }
}
