package com.echoes.hollow.client;

import com.echoes.hollow.EchoesBlocks;
import com.echoes.hollow.EchoesContent;
import com.echoes.hollow.EchoesMod;
import com.echoes.hollow.HollowEntity;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.entity.EntityType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import java.util.Map;

public class EchoesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HollowHud.init();

        Map<String, EntityType<? extends HollowEntity>> types = Map.of(
                "hollow", EchoesMod.HOLLOW,
                "crawler", EchoesContent.CRAWLER,
                "whisperer", EchoesContent.WHISPERER,
                "light_eater", EchoesContent.LIGHT_EATER,
                "hollow_fear", EchoesMod.HOLLOW_FEAR,
                "hollow_hunger", EchoesMod.HOLLOW_HUNGER,
                "nameless", EchoesMod.NAMELESS,
                "faceless", EchoesContent.FACELESS);

        for (HollowShapes.Shape shape : HollowShapes.ALL) {
            EntityModelLayer layer = new EntityModelLayer(new Identifier(EchoesMod.MOD_ID, shape.name()), "main");
            EntityModelLayerRegistry.registerModelLayer(layer, () -> shape.data().get());
            EntityRendererRegistry.register(types.get(shape.name()),
                    (net.minecraft.client.render.entity.EntityRendererFactory<HollowEntity>)
                            context -> new HollowRenderer(context, layer, shape));
        }

        BlockRenderLayerMap.INSTANCE.putBlock(EchoesBlocks.VOID_SCAR, RenderLayer.getCutout());

        // Чёрная вода: текстуры воды, окрашенные в чёрный
        FluidRenderHandlerRegistry.INSTANCE.register(EchoesBlocks.BLACK_WATER, EchoesBlocks.FLOWING_BLACK_WATER,
                new SimpleFluidRenderHandler(new Identifier("block/water_still"),
                        new Identifier("block/water_flow"), 0x140A1E));

        ItemTooltipCallback.EVENT.register((stack, context, lines) -> {
            if (stack.getNbt() != null && stack.getNbt().getBoolean("EchoMemory")) {
                lines.add(Text.translatable("tooltip.echoes.memory").formatted(Formatting.DARK_AQUA));
            }
        });
    }
}
