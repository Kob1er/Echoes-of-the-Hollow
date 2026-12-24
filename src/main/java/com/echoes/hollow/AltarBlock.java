package com.echoes.hollow;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;

public class AltarBlock extends Block {
    private static final int SHARDS = 4;
    private static final int LEVELS = 5;

    public AltarBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player,
                              Hand hand, BlockHitResult hit) {
        if (hand != Hand.MAIN_HAND) return ActionResult.PASS;
        if (!(world instanceof ServerWorld serverWorld)) return ActionResult.SUCCESS;

        ItemStack stack = player.getStackInHand(hand);
        boolean creative = player.getAbilities().creativeMode;

        if (!hasPillars(world, pos)) return fail(player, "pillars");
        if (world.getLightLevel(pos.up()) > 7) return fail(player, "light");
        // Отсечённая память в руке призывает Полого Страха
        if (stack.isOf(EchoesMod.SEVERED_MEMORY)) {
            if (world.getDifficulty() == Difficulty.PEACEFUL) return fail(player, "peaceful");
            if (!world.getEntitiesByClass(HollowFearEntity.class, new Box(pos).expand(48),
                    boss -> boss.isAlive()).isEmpty()) return fail(player, "already");
            if (!creative) stack.decrement(1);
            EchoesMod.HOLLOW_FEAR.spawn(serverWorld, pos.up(), SpawnReason.TRIGGERED);
            world.playSound(null, pos, SoundEvents.ENTITY_ELDER_GUARDIAN_CURSE, SoundCategory.HOSTILE, 1.0F, 0.4F);
            player.sendMessage(Text.translatable("ritual.echoes.fear"), false);
            return ActionResult.SUCCESS;
        }

        if (!stack.isOf(EchoesMod.HOLLOW_SHARD) || stack.getCount() < SHARDS) return fail(player, "shards");
        if (!creative && player.experienceLevel < LEVELS) return fail(player, "levels");

        // Жертва
        if (!creative) {
            stack.decrement(SHARDS);
            player.addExperienceLevels(-LEVELS);
        }
        HollownessState.get(serverWorld.getServer()).add(player.getUuid(), 20);
        player.getInventory().offerOrDrop(new ItemStack(EchoesMod.SEVERED_MEMORY));

        serverWorld.spawnParticles(ParticleTypes.SCULK_SOUL, pos.getX() + 0.5, pos.getY() + 1.2,
                pos.getZ() + 0.5, 40, 0.6, 0.6, 0.6, 0.03);
        world.playSound(null, pos, SoundEvents.ENTITY_ELDER_GUARDIAN_CURSE, SoundCategory.BLOCKS, 0.8F, 0.6F);
        player.sendMessage(Text.translatable("ritual.echoes.done"), false);
        return ActionResult.SUCCESS;
    }

    private static ActionResult fail(PlayerEntity player, String reason) {
        player.sendMessage(Text.translatable("ritual.echoes." + reason), false);
        return ActionResult.SUCCESS;
    }

    // Четыре столба из пустотного камня по диагоналям, в двух блоках от алтаря
    private static boolean hasPillars(World world, BlockPos pos) {
        for (int x = -2; x <= 2; x += 4) {
            for (int z = -2; z <= 2; z += 4) {
                if (!world.getBlockState(pos.add(x, 0, z)).isOf(EchoesBlocks.HOLLOW_STONE)) return false;
            }
        }
        return true;
    }
}
