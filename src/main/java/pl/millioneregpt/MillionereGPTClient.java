package pl.millioneregpt;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class MillionereGPTClient implements ClientModInitializer {
    private static KeyBinding openDashboardKey;

    @Override
    public void onInitializeClient() {
        openDashboardKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.millioneregpt.open_dashboard",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_M,
                "category.millioneregpt"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openDashboardKey.wasPressed()) {
                if (client.player != null) {
                    client.setScreen(new MillionereDashboardScreen());
                }
            }
        });
    }

    private static final class MillionereDashboardScreen extends Screen {
        protected MillionereDashboardScreen() {
            super(Text.literal("Millionere GPT"));
        }

        @Override
        public void render(DrawContext context, int mouseX, int mouseY, float delta) {
            renderBackground(context, mouseX, mouseY, delta);

            int centerX = this.width / 2;
            int centerY = this.height / 2;
            int panelWidth = 280;
            int panelHeight = 160;
            int left = centerX - panelWidth / 2;
            int top = centerY - panelHeight / 2;

            context.fill(left, top, left + panelWidth, top + panelHeight, 0xEE171326);
            context.drawBorder(left, top, panelWidth, panelHeight, 0xFF8B5CF6);

            context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("MILLIONERE GPT"),
                    centerX, top + 16, 0xFFD8B4FE);
            context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Cel: 1 000 000$"),
                    centerX, top + 48, 0xFFFFFFFF);
            context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Status: panel uruchomiony"),
                    centerX, top + 74, 0xFFB7F7C5);
            context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Analiza postepow: w przygotowaniu"),
                    centerX, top + 100, 0xFFD1D5DB);
            context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("ESC - zamknij"),
                    centerX, top + 136, 0xFF9CA3AF);

            super.render(context, mouseX, mouseY, delta);
        }

        @Override
        public boolean shouldPause() {
            return false;
        }
    }
}
