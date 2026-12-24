package com.echoes.hollow.client;

import com.echoes.hollow.EchoesMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class EchoesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(EchoesMod.HOLLOW, HollowRenderer::new);
        EntityRendererRegistry.register(EchoesMod.HOLLOW_FEAR, HollowFearRenderer::new);
    }
}
