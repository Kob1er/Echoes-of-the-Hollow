package com.echoes.hollow.client;

import com.echoes.hollow.HollowEntity;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class HollowShapeModel extends SinglePartEntityModel<HollowEntity> {
    private final ModelPart root;
    private final HollowShapes.Part[] parts;

    public HollowShapeModel(ModelPart root, HollowShapes.Part[] parts) {
        this.root = root;
        this.parts = parts;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void setAngles(HollowEntity entity, float limbAngle, float limbDistance, float progress,
                          float headYaw, float headPitch) {
        float walk = MathHelper.cos(limbAngle * 0.6662F) * limbDistance;
        float attack = MathHelper.sin(this.handSwingProgress * MathHelper.PI) * 1.6F;
        float breathe = MathHelper.sin(progress * 0.08F);

        for (HollowShapes.Part info : this.parts) {
            ModelPart part = this.root.getChild(info.name());
            part.resetTransform();
            switch (info.anim()) {
                case HEAD -> {
                    part.yaw = headYaw * MathHelper.RADIANS_PER_DEGREE;
                    part.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
                }
                case LEG_A -> part.pitch = walk * 1.2F;
                case LEG_B -> part.pitch = -walk * 1.2F;
                case ARM_A -> {
                    part.pitch = -walk - attack;
                    part.roll = 0.08F + breathe * 0.05F;
                }
                case ARM_B -> {
                    part.pitch = walk - attack;
                    part.roll = -0.08F - breathe * 0.05F;
                }
                case SPIDER_A, SPIDER_B -> {
                    float side = part.pivotX < 0 ? -1.0F : 1.0F;
                    float step = info.anim() == HollowShapes.Anim.SPIDER_A ? 1.0F : -1.0F;
                    part.roll = side * 0.55F;
                    part.yaw = MathHelper.cos(limbAngle * 1.3F) * 0.6F * limbDistance * step;
                }
                case SWAY -> {
                    part.pitch = MathHelper.sin(progress * 0.09F) * 0.12F + limbDistance * 0.4F;
                    part.pivotY += breathe;
                }
                case JAW -> part.pitch = 0.25F + MathHelper.sin(progress * 0.2F) * 0.2F + attack * 0.4F;
                default -> {
                }
            }
        }
    }
}
