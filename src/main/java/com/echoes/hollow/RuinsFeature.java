package com.echoes.hollow;

import com.mojang.serialization.Codec;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.LootableContainerBlockEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/** Древние руины: готовый алтарь и сундук. */
public class RuinsFeature extends Feature<DefaultFeatureConfig> {
    public RuinsFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    // Обрушенная башня
    private boolean tower(StructureWorldAccess world, BlockPos origin, Random random) {
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                int distance = x * x + z * z;
                if (distance > 10) continue;
                world.setBlockState(origin.add(x, -1, z), Blocks.COBBLED_DEEPSLATE.getDefaultState(), 2);
                if (distance >= 7) {
                    int height = 1 + random.nextInt(6);
                    for (int y = 0; y < height; y++) {
                        world.setBlockState(origin.add(x, y, z), Blocks.CRACKED_STONE_BRICKS.getDefaultState(), 2);
                    }
                }
            }
        }
        placeChest(world, origin, random);
        return true;
    }

    // Круг древних печатей со светильником
    private boolean sealCircle(StructureWorldAccess world, BlockPos origin, Random random) {
        int[][] ring = {{4, 0}, {-4, 0}, {0, 4}, {0, -4}, {3, 3}, {-3, 3}, {3, -3}, {-3, -3}};
        for (int[] point : ring) {
            int height = 1 + random.nextInt(3);
            for (int y = -1; y < height; y++) {
                world.setBlockState(origin.add(point[0], y, point[1]),
                        EchoesContent.ANCIENT_STONE.getDefaultState(), 2);
            }
        }
        world.setBlockState(origin, EchoesContent.MEMORY_LANTERN.getDefaultState(), 2);
        placeChest(world, origin.add(1, 0, 0), random);
        return true;
    }

    private void placeChest(StructureWorldAccess world, BlockPos pos, Random random) {
        world.setBlockState(pos, Blocks.CHEST.getDefaultState(), 2);
        LootableContainerBlockEntity.setLootTable(world, random, pos,
                new Identifier(EchoesMod.MOD_ID, "chests/ruins"));
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();
        if (!world.getBlockState(origin.down()).isOpaque()) return false;

        int variant = random.nextInt(3);
        if (variant == 1) return tower(world, origin, random);
        if (variant == 2) return sealCircle(world, origin, random);

        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                world.setBlockState(origin.add(x, -1, z), random.nextBoolean()
                        ? Blocks.MOSSY_STONE_BRICKS.getDefaultState()
                        : Blocks.CRACKED_STONE_BRICKS.getDefaultState(), 2);
                for (int y = 0; y <= 2; y++) {
                    world.setBlockState(origin.add(x, y, z), Blocks.AIR.getDefaultState(), 2);
                }
            }
        }
        for (int x = -2; x <= 2; x += 4) {
            for (int z = -2; z <= 2; z += 4) {
                world.setBlockState(origin.add(x, 0, z), EchoesContent.ANCIENT_STONE.getDefaultState(), 2);
            }
        }
        world.setBlockState(origin, EchoesBlocks.HOLLOW_ALTAR.getDefaultState(), 2);

        BlockPos chest = origin.add(0, 0, 2);
        world.setBlockState(chest, Blocks.CHEST.getDefaultState(), 2);
        LootableContainerBlockEntity.setLootTable(world, random, chest,
                new Identifier(EchoesMod.MOD_ID, "chests/ruins"));
        return true;
    }
}
