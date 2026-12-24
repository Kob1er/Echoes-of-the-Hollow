package com.echoes.hollow.client;

import com.echoes.hollow.EchoesMod;
import com.echoes.hollow.HollowEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class HollowFearRenderer extends HollowRenderer {
    private static final Identifier TEXTURE = new Identifier(EchoesMod.MOD_ID, "textures/entity/hollow_fear.png");

    public HollowFearRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.shadowRadius = 0.8F;
    }

    @Override
    protected void scale(HollowEntity entity, MatrixStack matrices, float amount) {
        matrices.scale(1.5F, 1.5F, 1.5F);
    }

    @Override
    public Identifier getTexture(HollowEntity entity) {
        return TEXTURE;
    }
}
