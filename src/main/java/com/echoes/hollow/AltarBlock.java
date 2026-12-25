package com.echoes.hollow;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.item.Items;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ArmorItem;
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
        // Забвение: кирка в обмен на знание, как её сделать
        if (stack.isOf(Items.DIAMOND_PICKAXE)) {
            HollownessState data = HollownessState.get(serverWorld.getServer());
            if (data.hasForgotten(player.getUuid())) return fail(player, "forgotten");
            data.setForgotten(player.getUuid(), true);
            data.add(player.getUuid(), 20);
            if (!creative) stack.decrement(1);
            player.getInventory().offerOrDrop(new ItemStack(EchoesMod.OBLIVION_PICKAXE));
            return fail(player, "forget");
        }

        // Вспомнить: присесть и нажать пустой рукой
        if (stack.isEmpty() && player.isSneaking()) {
            HollownessState data = HollownessState.get(serverWorld.getServer());
            if (!data.hasForgotten(player.getUuid())) return fail(player, "nothing");
            data.setForgotten(player.getUuid(), false);
            data.add(player.getUuid(), 20);
            player.damage(player.getDamageSources().magic(), 10.0F);
            return fail(player, "remember");
        }

        // Вплести память: броня в основной руке, память во второй
        if (stack.getItem() instanceof ArmorItem && player.getOffHandStack().isOf(EchoesMod.SEVERED_MEMORY)) {
            if (MemoryInfusion.has(stack)) return fail(player, "infused");
            stack.getOrCreateNbt().putBoolean("EchoMemory", true);
            if (!creative) player.getOffHandStack().decrement(1);
            HollownessState.get(serverWorld.getServer()).add(player.getUuid(), 10);
            return fail(player, "infuse");
        }

        // Выбор пути, один раз и навсегда
        if (stack.isOf(EchoesMod.GREAT_SEAL) || stack.isOf(EchoesMod.HOLLOW_HEART)) {
            HollownessState data = HollownessState.get(serverWorld.getServer());
            if (data.getPath(player.getUuid()) != HollownessState.NONE) return fail(player, "chosen");
            boolean light = stack.isOf(EchoesMod.GREAT_SEAL);
            data.setPath(player.getUuid(), light ? HollownessState.LIGHT : HollownessState.DARK);
            data.set(player.getUuid(), light ? 0 : 100);
            if (!creative) stack.decrement(1);
            world.playSound(null, pos, EchoesSounds.RITUAL, SoundCategory.BLOCKS, 1.0F,
                    light ? 1.4F : 0.3F);
            player.sendMessage(Text.translatable(light ? "ritual.echoes.light_path" : "ritual.echoes.dark_path"), false);
            return ActionResult.SUCCESS;
        }

        // Приношение призывает босса
        EntityType<? extends HollowBossEntity> boss = null;
        if (stack.isOf(EchoesMod.SEVERED_MEMORY)) boss = EchoesMod.HOLLOW_FEAR;
        else if (stack.isOf(Items.GOLDEN_APPLE)) boss = EchoesMod.HOLLOW_HUNGER;
        else if (stack.isOf(EchoesMod.ECHO_RESIDUE)) boss = EchoesMod.NAMELESS;
        else if (stack.isOf(Items.GLASS_PANE)) boss = EchoesContent.FACELESS;
        if (boss != null) {
            if (world.getDifficulty() == Difficulty.PEACEFUL) return fail(player, "peaceful");
            if (!world.getEntitiesByClass(HollowBossEntity.class, new Box(pos).expand(48),
                    other -> other.isAlive()).isEmpty()) return fail(player, "already");
            if (!creative) stack.decrement(1);
            boss.spawn(serverWorld, pos.up(), SpawnReason.TRIGGERED);
            world.playSound(null, pos, EchoesSounds.RITUAL, SoundCategory.HOSTILE, 1.0F, 0.4F);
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
        world.playSound(null, pos, EchoesSounds.RITUAL, SoundCategory.BLOCKS, 0.8F, 0.6F);
        player.sendMessage(Text.translatable("ritual.echoes.done"), false);
        return ActionResult.SUCCESS;
    }

    private static ActionResult fail(PlayerEntity player, String reason) {
        player.sendMessage(Text.translatable("ritual.echoes." + reason), false);
        return ActionResult.SUCCESS;
    }

    // Четыре столба из пустотного камня по диагоналям, в двух блоках от алтаря
    static boolean hasPillars(World world, BlockPos pos) {
        for (int x = -2; x <= 2; x += 4) {
            for (int z = -2; z <= 2; z += 4) {
                BlockState pillar = world.getBlockState(pos.add(x, 0, z));
                if (!pillar.isOf(EchoesBlocks.HOLLOW_STONE)
                        && !pillar.isOf(EchoesContent.ANCIENT_STONE)) return false;
            }
        }
        return true;
    }
}
