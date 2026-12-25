package com.echoes.hollow;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class EchoPickaxeItem extends PickaxeItem {
    public EchoPickaxeItem(ToolMaterial material, int attackDamage, float attackSpeed, Settings settings) {
        super(material, attackDamage, attackSpeed, settings);
    }

    // Иногда добывает «эхо» руды: дроп выпадает ещё раз
    @Override
    public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
        if (world instanceof ServerWorld serverWorld && isOre(state)
                && EnchantmentHelper.getLevel(Enchantments.SILK_TOUCH, stack) == 0
                && miner.getRandom().nextInt(4) == 0) {
            Block.dropStacks(state, serverWorld, pos, null, miner, stack);
        }
        // Иногда реальность не выдерживает: на этом месте навсегда остаётся шрам
        if (!world.isClient && (isOre(state) || state.isIn(BlockTags.BASE_STONE_OVERWORLD))
                && miner.getRandom().nextInt(20) == 0) {
            world.setBlockState(pos, EchoesBlocks.VOID_SCAR.getDefaultState());
        }
        return super.postMine(stack, world, state, pos, miner);
    }

    private static boolean isOre(BlockState state) {
        return state.isIn(BlockTags.COAL_ORES) || state.isIn(BlockTags.IRON_ORES)
                || state.isIn(BlockTags.COPPER_ORES) || state.isIn(BlockTags.GOLD_ORES)
                || state.isIn(BlockTags.DIAMOND_ORES) || state.isIn(BlockTags.EMERALD_ORES)
                || state.isIn(BlockTags.LAPIS_ORES) || state.isIn(BlockTags.REDSTONE_ORES);
    }
}
