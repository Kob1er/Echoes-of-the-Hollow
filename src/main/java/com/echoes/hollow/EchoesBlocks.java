package com.echoes.hollow;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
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
