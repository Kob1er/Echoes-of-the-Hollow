package com.echoes.hollow.client;

import com.echoes.hollow.EchoesMod;
import com.echoes.hollow.HollowEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.util.Identifier;

public class HollowRenderer extends BipedEntityRenderer<HollowEntity, BipedEntityModel<HollowEntity>> {
    private static final Identifier TEXTURE = new Identifier(EchoesMod.MOD_ID, "textures/entity/hollow.png");
    private static final RenderLayer EYES =
            RenderLayer.getEyes(new Identifier(EchoesMod.MOD_ID, "textures/entity/hollow_eyes.png"));

    public HollowRenderer(EntityRendererFactory.Context context) {
        super(context, new BipedEntityModel<>(context.getPart(EntityModelLayers.ZOMBIE)), 0.5F);
        // Светящиеся в темноте глаза
        this.addFeature(new EyesFeatureRenderer<HollowEntity, BipedEntityModel<HollowEntity>>(this) {
            @Override
            public RenderLayer getEyesTexture() {
                return EYES;
            }
        });
    }

    @Override
    public Identifier getTexture(HollowEntity entity) {
        return TEXTURE;
    }
}
