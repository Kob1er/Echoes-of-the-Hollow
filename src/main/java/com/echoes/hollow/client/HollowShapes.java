package com.echoes.hollow.client;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import java.util.List;
import java.util.function.Supplier;

/** Формы всех Полых. */
public final class HollowShapes {
    public enum Anim { NONE, HEAD, LEG_A, LEG_B, ARM_A, ARM_B, SPIDER_A, SPIDER_B, SWAY, JAW }

    public record Part(String name, Anim anim) {}

    public record Shape(String name, Supplier<TexturedModelData> data, float scale, float shadow, Part[] parts) {}

    private static TexturedModelData hollow() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("head", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-3.0F, -8.0F, -3.0F, 6.0F, 8.0F, 6.0F),
                ModelTransform.pivot(0.0F, 2.0F, 0.0F));
        root.addChild("body", ModelPartBuilder.create().uv(24, 0)
                .cuboid(-3.0F, 0.0F, -2.0F, 6.0F, 11.0F, 4.0F),
                ModelTransform.pivot(0.0F, 2.0F, 0.0F));
        root.addChild("arm_r", ModelPartBuilder.create().uv(44, 0)
                .cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 16.0F, 2.0F),
                ModelTransform.pivot(-4.0F, 3.0F, 0.0F));
        root.addChild("arm_l", ModelPartBuilder.create().uv(52, 0)
                .cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 16.0F, 2.0F),
                ModelTransform.pivot(4.0F, 3.0F, 0.0F));
        root.addChild("leg_r", ModelPartBuilder.create().uv(60, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F),
                ModelTransform.pivot(-2.0F, 13.0F, 0.0F));
        root.addChild("leg_l", ModelPartBuilder.create().uv(68, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F),
                ModelTransform.pivot(2.0F, 13.0F, 0.0F));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData crawler() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-4.0F, -3.0F, -6.0F, 8.0F, 5.0F, 12.0F),
                ModelTransform.pivot(0.0F, 18.0F, 0.0F));
        root.addChild("head", ModelPartBuilder.create().uv(40, 0)
                .cuboid(-3.0F, -3.0F, -5.0F, 6.0F, 5.0F, 5.0F),
                ModelTransform.pivot(0.0F, 18.0F, -6.0F));
        root.addChild("leg0", ModelPartBuilder.create().uv(62, 0)
                .cuboid(-10.0F, 0.0F, -1.0F, 10.0F, 2.0F, 2.0F),
                ModelTransform.pivot(-4.0F, 18.0F, -4.0F));
        root.addChild("leg1", ModelPartBuilder.create().uv(86, 0)
                .cuboid(0.0F, 0.0F, -1.0F, 10.0F, 2.0F, 2.0F),
                ModelTransform.pivot(4.0F, 18.0F, -4.0F));
        root.addChild("leg2", ModelPartBuilder.create().uv(0, 17)
                .cuboid(-10.0F, 0.0F, -1.0F, 10.0F, 2.0F, 2.0F),
                ModelTransform.pivot(-4.0F, 18.0F, 0.0F));
        root.addChild("leg3", ModelPartBuilder.create().uv(24, 17)
                .cuboid(0.0F, 0.0F, -1.0F, 10.0F, 2.0F, 2.0F),
                ModelTransform.pivot(4.0F, 18.0F, 0.0F));
        root.addChild("leg4", ModelPartBuilder.create().uv(48, 17)
                .cuboid(-10.0F, 0.0F, -1.0F, 10.0F, 2.0F, 2.0F),
                ModelTransform.pivot(-4.0F, 18.0F, 4.0F));
        root.addChild("leg5", ModelPartBuilder.create().uv(72, 17)
                .cuboid(0.0F, 0.0F, -1.0F, 10.0F, 2.0F, 2.0F),
                ModelTransform.pivot(4.0F, 18.0F, 4.0F));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData whisperer() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("head", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-5.0F, -9.0F, -4.0F, 10.0F, 9.0F, 8.0F),
                ModelTransform.pivot(0.0F, 4.0F, 0.0F));
        root.addChild("jaw", ModelPartBuilder.create().uv(36, 0)
                .cuboid(-3.0F, 0.0F, -4.0F, 6.0F, 2.0F, 5.0F),
                ModelTransform.pivot(0.0F, 3.0F, -1.0F));
        root.addChild("robe", ModelPartBuilder.create().uv(58, 0)
                .cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 9.0F, 4.0F),
                ModelTransform.pivot(0.0F, 5.0F, 0.0F));
        root.addChild("tail", ModelPartBuilder.create().uv(82, 0)
                .cuboid(-3.0F, 0.0F, -1.0F, 6.0F, 7.0F, 2.0F),
                ModelTransform.pivot(0.0F, 14.0F, 0.0F));
        root.addChild("arm_r", ModelPartBuilder.create().uv(98, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                ModelTransform.pivot(-5.0F, 6.0F, 0.0F));
        root.addChild("arm_l", ModelPartBuilder.create().uv(106, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                ModelTransform.pivot(5.0F, 6.0F, 0.0F));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData light_eater() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("head", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-6.0F, -10.0F, -5.0F, 12.0F, 10.0F, 10.0F),
                ModelTransform.pivot(0.0F, 7.0F, 0.0F));
        root.addChild("body", ModelPartBuilder.create().uv(44, 0)
                .cuboid(-5.0F, 0.0F, -2.0F, 10.0F, 9.0F, 4.0F),
                ModelTransform.pivot(0.0F, 7.0F, 0.0F));
        root.addChild("arm_r", ModelPartBuilder.create().uv(72, 0)
                .cuboid(-1.5F, -1.0F, -1.0F, 3.0F, 14.0F, 2.0F),
                ModelTransform.pivot(-6.5F, 8.0F, 0.0F));
        root.addChild("arm_l", ModelPartBuilder.create().uv(82, 0)
                .cuboid(-1.5F, -1.0F, -1.0F, 3.0F, 14.0F, 2.0F),
                ModelTransform.pivot(6.5F, 8.0F, 0.0F));
        root.addChild("leg_r", ModelPartBuilder.create().uv(92, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F),
                ModelTransform.pivot(-2.0F, 16.0F, 0.0F));
        root.addChild("leg_l", ModelPartBuilder.create().uv(100, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F),
                ModelTransform.pivot(2.0F, 16.0F, 0.0F));
        root.addChild("jaw", ModelPartBuilder.create().uv(0, 20)
                .cuboid(-5.0F, 0.0F, -6.0F, 10.0F, 3.0F, 8.0F),
                ModelTransform.pivot(0.0F, 7.0F, -2.0F));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData hollow_fear() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("head", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));
        root.addChild("body", ModelPartBuilder.create().uv(32, 0)
                .cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));
        root.addChild("arm_r", ModelPartBuilder.create().uv(56, 0)
                .cuboid(-1.5F, -1.0F, -1.0F, 3.0F, 20.0F, 2.0F),
                ModelTransform.pivot(-5.5F, 1.0F, 0.0F));
        root.addChild("arm_l", ModelPartBuilder.create().uv(66, 0)
                .cuboid(-1.5F, -1.0F, -1.0F, 3.0F, 20.0F, 2.0F),
                ModelTransform.pivot(5.5F, 1.0F, 0.0F));
        root.addChild("leg_r", ModelPartBuilder.create().uv(76, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                ModelTransform.pivot(-2.0F, 12.0F, 0.0F));
        root.addChild("leg_l", ModelPartBuilder.create().uv(84, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                ModelTransform.pivot(2.0F, 12.0F, 0.0F));
        root.addChild("horn_r", ModelPartBuilder.create().uv(92, 0)
                .cuboid(-2.0F, -14.0F, -1.0F, 2.0F, 8.0F, 2.0F),
                ModelTransform.pivot(-4.0F, 0.0F, 0.0F));
        root.addChild("horn_l", ModelPartBuilder.create().uv(100, 0)
                .cuboid(0.0F, -14.0F, -1.0F, 2.0F, 8.0F, 2.0F),
                ModelTransform.pivot(4.0F, 0.0F, 0.0F));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData hollow_hunger() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("head", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-4.0F, -6.0F, -4.0F, 8.0F, 6.0F, 8.0F),
                ModelTransform.pivot(0.0F, 4.0F, 0.0F));
        root.addChild("body", ModelPartBuilder.create().uv(32, 0)
                .cuboid(-7.0F, 0.0F, -2.0F, 14.0F, 13.0F, 4.0F),
                ModelTransform.pivot(0.0F, 4.0F, 0.0F));
        root.addChild("arm_r", ModelPartBuilder.create().uv(68, 0)
                .cuboid(-2.0F, -1.0F, -1.0F, 4.0F, 17.0F, 2.0F),
                ModelTransform.pivot(-9.0F, 5.0F, 0.0F));
        root.addChild("arm_l", ModelPartBuilder.create().uv(80, 0)
                .cuboid(-2.0F, -1.0F, -1.0F, 4.0F, 17.0F, 2.0F),
                ModelTransform.pivot(9.0F, 5.0F, 0.0F));
        root.addChild("leg_r", ModelPartBuilder.create().uv(92, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F),
                ModelTransform.pivot(-2.0F, 17.0F, 0.0F));
        root.addChild("leg_l", ModelPartBuilder.create().uv(100, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F),
                ModelTransform.pivot(2.0F, 17.0F, 0.0F));
        root.addChild("jaw", ModelPartBuilder.create().uv(0, 19)
                .cuboid(-6.0F, 0.0F, -6.0F, 12.0F, 4.0F, 8.0F),
                ModelTransform.pivot(0.0F, 4.0F, -3.0F));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData nameless() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("head", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F),
                ModelTransform.pivot(0.0F, -2.0F, 0.0F));
        root.addChild("body", ModelPartBuilder.create().uv(24, 0)
                .cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 14.0F, 4.0F),
                ModelTransform.pivot(0.0F, -2.0F, 0.0F));
        root.addChild("arm_r", ModelPartBuilder.create().uv(48, 0)
                .cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 22.0F, 2.0F),
                ModelTransform.pivot(-5.0F, -1.0F, 0.0F));
        root.addChild("arm_l", ModelPartBuilder.create().uv(56, 0)
                .cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 22.0F, 2.0F),
                ModelTransform.pivot(5.0F, -1.0F, 0.0F));
        root.addChild("leg_r", ModelPartBuilder.create().uv(64, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                ModelTransform.pivot(-2.0F, 12.0F, 0.0F));
        root.addChild("leg_l", ModelPartBuilder.create().uv(72, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                ModelTransform.pivot(2.0F, 12.0F, 0.0F));
        root.addChild("halo", ModelPartBuilder.create().uv(80, 0)
                .cuboid(-7.0F, -1.0F, 0.0F, 14.0F, 2.0F, 1.0F),
                ModelTransform.pivot(0.0F, -12.0F, 0.0F));
        root.addChild("cape", ModelPartBuilder.create().uv(0, 24)
                .cuboid(-7.0F, 0.0F, 0.0F, 14.0F, 22.0F, 1.0F),
                ModelTransform.pivot(0.0F, -2.0F, 3.0F));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData faceless() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("head", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-4.5F, -11.0F, -4.0F, 9.0F, 11.0F, 8.0F),
                ModelTransform.pivot(0.0F, -2.0F, 0.0F));
        root.addChild("body", ModelPartBuilder.create().uv(34, 0)
                .cuboid(-3.5F, 0.0F, -2.0F, 7.0F, 13.0F, 4.0F),
                ModelTransform.pivot(0.0F, -2.0F, 0.0F));
        root.addChild("arm_r", ModelPartBuilder.create().uv(56, 0)
                .cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F),
                ModelTransform.pivot(-4.5F, -1.0F, 0.0F));
        root.addChild("arm_l", ModelPartBuilder.create().uv(64, 0)
                .cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F),
                ModelTransform.pivot(4.5F, -1.0F, 0.0F));
        root.addChild("leg_r", ModelPartBuilder.create().uv(72, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 2.0F),
                ModelTransform.pivot(-2.0F, 11.0F, 0.0F));
        root.addChild("leg_l", ModelPartBuilder.create().uv(80, 0)
                .cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 2.0F),
                ModelTransform.pivot(2.0F, 11.0F, 0.0F));
        root.addChild("arm2_r", ModelPartBuilder.create().uv(88, 0)
                .cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 14.0F, 2.0F),
                ModelTransform.pivot(-5.0F, 4.0F, 1.0F));
        root.addChild("arm2_l", ModelPartBuilder.create().uv(96, 0)
                .cuboid(0.0F, 0.0F, -1.0F, 2.0F, 14.0F, 2.0F),
                ModelTransform.pivot(5.0F, 4.0F, 1.0F));
        return TexturedModelData.of(data, 128, 128);
    }

    public static final List<Shape> ALL = List.of(
        new Shape("hollow", HollowShapes::hollow, 1.0F, 0.4F, new Part[]{new Part("head", Anim.HEAD), new Part("body", Anim.NONE), new Part("arm_r", Anim.ARM_A), new Part("arm_l", Anim.ARM_B), new Part("leg_r", Anim.LEG_A), new Part("leg_l", Anim.LEG_B)}),
        new Shape("crawler", HollowShapes::crawler, 1.0F, 0.6F, new Part[]{new Part("body", Anim.NONE), new Part("head", Anim.HEAD), new Part("leg0", Anim.SPIDER_A), new Part("leg1", Anim.SPIDER_B), new Part("leg2", Anim.SPIDER_B), new Part("leg3", Anim.SPIDER_A), new Part("leg4", Anim.SPIDER_A), new Part("leg5", Anim.SPIDER_B)}),
        new Shape("whisperer", HollowShapes::whisperer, 1.0F, 0.3F, new Part[]{new Part("head", Anim.HEAD), new Part("jaw", Anim.JAW), new Part("robe", Anim.SWAY), new Part("tail", Anim.SWAY), new Part("arm_r", Anim.SWAY), new Part("arm_l", Anim.SWAY)}),
        new Shape("light_eater", HollowShapes::light_eater, 1.0F, 0.6F, new Part[]{new Part("head", Anim.HEAD), new Part("body", Anim.NONE), new Part("arm_r", Anim.ARM_A), new Part("arm_l", Anim.ARM_B), new Part("leg_r", Anim.LEG_A), new Part("leg_l", Anim.LEG_B), new Part("jaw", Anim.JAW)}),
        new Shape("hollow_fear", HollowShapes::hollow_fear, 1.5F, 0.8F, new Part[]{new Part("head", Anim.HEAD), new Part("body", Anim.NONE), new Part("arm_r", Anim.ARM_A), new Part("arm_l", Anim.ARM_B), new Part("leg_r", Anim.LEG_A), new Part("leg_l", Anim.LEG_B), new Part("horn_r", Anim.NONE), new Part("horn_l", Anim.NONE)}),
        new Shape("hollow_hunger", HollowShapes::hollow_hunger, 1.6F, 1.0F, new Part[]{new Part("head", Anim.HEAD), new Part("body", Anim.NONE), new Part("arm_r", Anim.ARM_A), new Part("arm_l", Anim.ARM_B), new Part("leg_r", Anim.LEG_A), new Part("leg_l", Anim.LEG_B), new Part("jaw", Anim.JAW)}),
        new Shape("nameless", HollowShapes::nameless, 1.5F, 0.8F, new Part[]{new Part("head", Anim.HEAD), new Part("body", Anim.NONE), new Part("arm_r", Anim.ARM_A), new Part("arm_l", Anim.ARM_B), new Part("leg_r", Anim.LEG_A), new Part("leg_l", Anim.LEG_B), new Part("halo", Anim.SWAY), new Part("cape", Anim.SWAY)}),
        new Shape("faceless", HollowShapes::faceless, 1.5F, 0.8F, new Part[]{new Part("head", Anim.HEAD), new Part("body", Anim.NONE), new Part("arm_r", Anim.ARM_A), new Part("arm_l", Anim.ARM_B), new Part("leg_r", Anim.LEG_A), new Part("leg_l", Anim.LEG_B), new Part("arm2_r", Anim.ARM_B), new Part("arm2_l", Anim.ARM_A)}));
}
