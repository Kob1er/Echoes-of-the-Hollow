package com.echoes.hollow.client;

import com.echoes.hollow.Hollowness;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

/** Шкала Пустотности и выцветающий мир. */
public final class HollowHud {
    private static int value = 0;

    public static void init() {
        ClientPlayNetworking.registerGlobalReceiver(Hollowness.SYNC, (client, handler, buf, sender) -> {
            int received = buf.readInt();
            client.execute(() -> value = received);
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> value = 0);

        HudRenderCallback.EVENT.register((context, tickDelta) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (value <= 0 || client.options.hudHidden) return;

            // Чем выше Пустотность, тем серее мир
            if (value > 50) {
                int alpha = (value - 50) * 2;
                context.fill(0, 0, context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                        (alpha << 24) | 0x707078);
            }
            context.drawTextWithShadow(client.textRenderer,
                    Text.translatable("hud.echoes.hollowness", value), 8, 8, 0xC8A8F0);
            context.fill(8, 20, 110, 26, 0xC0000000);
            context.fill(9, 21, 9 + value, 25, 0xFF8A5CC0);
        });
    }
}
