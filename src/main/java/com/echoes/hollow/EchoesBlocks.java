package com.echoes.hollow;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.FluidBlock;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public final class EchoesBlocks {
    public static final Block HOLLOW_SOIL = register("hollow_soil", new CorruptedBlock(
            AbstractBlock.Settings.create().strength(0.6F).sounds(BlockSoundGroup.SOUL_SOIL).ticksRandomly()));
    public static final Block HOLLOW_STONE = register("hollow_stone", new CorruptedBlock(
            AbstractBlock.Settings.create().strength(1.5F, 6.0F).requiresTool()
                    .sounds(BlockSoundGroup.DEEPSLATE).ticksRandomly()));
    public static final Block SEAL_ANCHOR = register("seal_anchor", new SealAnchorBlock(
            AbstractBlock.Settings.create().strength(2.0F, 8.0F)
                    .sounds(BlockSoundGroup.STONE).luminance(state -> 10)));

    public static final Block HOLLOW_ALTAR = register("hollow_altar", new AltarBlock(
            AbstractBlock.Settings.create().strength(3.0F, 8.0F).sounds(BlockSoundGroup.DEEPSLATE)));

    public static final Block ECHO_RIFT = register("echo_rift", new EchoRiftBlock(
            AbstractBlock.Settings.create().strength(3.0F, 1200.0F)
                    .sounds(BlockSoundGroup.AMETHYST_BLOCK).luminance(state -> 7)));
    public static final Block ECHO_ORE = register("echo_ore", new Block(
            AbstractBlock.Settings.create().strength(4.0F, 3.0F).requiresTool()
                    .sounds(BlockSoundGroup.DEEPSLATE).luminance(state -> 4)));

    public static final FlowableFluid BLACK_WATER = Registry.register(Registries.FLUID,
            new Identifier(EchoesMod.MOD_ID, "black_water"), new BlackWaterFluid.Still());
    public static final FlowableFluid FLOWING_BLACK_WATER = Registry.register(Registries.FLUID,
            new Identifier(EchoesMod.MOD_ID, "flowing_black_water"), new BlackWaterFluid.Flowing());
    public static final Block BLACK_WATER_BLOCK = Registry.register(Registries.BLOCK,
            new Identifier(EchoesMod.MOD_ID, "black_water"), new FluidBlock(BLACK_WATER,
                    AbstractBlock.Settings.create().replaceable().noCollision().strength(100.0F)
                            .dropsNothing().liquid()) {});
    // Шрам пустоты: место, где блок исчез навсегда
    public static final Block VOID_SCAR = register("void_scar", new Block(
            AbstractBlock.Settings.create().strength(-1.0F, 3600000.0F).noCollision().nonOpaque().dropsNothing()));

    private static Block register(String name, Block block) {
        Identifier id = new Identifier(EchoesMod.MOD_ID, name);
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        return block;
    }

    public static void init() {
        // Вызов нужен, чтобы блоки зарегистрировались
    }
}
