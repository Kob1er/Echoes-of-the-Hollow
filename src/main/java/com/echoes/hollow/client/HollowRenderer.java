package com.echoes.hollow.client;

import com.echoes.hollow.EchoesMod;
import com.echoes.hollow.HollowEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class HollowRenderer extends MobEntityRenderer<HollowEntity, HollowShapeModel> {
    private final Identifier texture;
    private final float size;

    public HollowRenderer(EntityRendererFactory.Context context, EntityModelLayer layer, HollowShapes.Shape shape) {
        super(context, new HollowShapeModel(context.getPart(layer), shape.parts()), shape.shadow());
        this.size = shape.scale();
        this.texture = new Identifier(EchoesMod.MOD_ID, "textures/entity/" + shape.name() + ".png");
        RenderLayer eyes = RenderLayer.getEyes(
                new Identifier(EchoesMod.MOD_ID, "textures/entity/" + shape.name() + "_eyes.png"));
        this.addFeature(new EyesFeatureRenderer<HollowEntity, HollowShapeModel>(this) {
            @Override
            public RenderLayer getEyesTexture() {
                return eyes;
            }
        });
    }

    @Override
    protected void scale(HollowEntity entity, MatrixStack matrices, float amount) {
        matrices.scale(this.size, this.size, this.size);
    }

    @Override
    public Identifier getTexture(HollowEntity entity) {
        return this.texture;
    }
}
