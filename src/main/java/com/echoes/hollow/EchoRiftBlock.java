package com.echoes.hollow;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

public class EchoRiftBlock extends Block {
    public static final RegistryKey<World> ECHO =
            RegistryKey.of(RegistryKeys.WORLD, new Identifier(EchoesMod.MOD_ID, "echo"));

    public EchoRiftBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity user,
                              Hand hand, BlockHitResult hit) {
        if (hand != Hand.MAIN_HAND) return ActionResult.PASS;
        if (!(user instanceof ServerPlayerEntity player)) return ActionResult.SUCCESS;

        boolean toEcho = !world.getRegistryKey().equals(ECHO);
        ServerWorld target = player.getServer().getWorld(toEcho ? ECHO : World.OVERWORLD);
        if (target == null) return ActionResult.SUCCESS;

        int x = pos.getX();
        int z = pos.getZ();
        target.getChunk(x >> 4, z >> 4); // сначала создаём местность
        int y = target.getTopY(Heightmap.Type.MOTION_BLOCKING, x, z);

        // Не даём упасть в воду или лаву
        if (!target.getFluidState(new BlockPos(x, y - 1, z)).isEmpty()) {
            for (int dx = -1; dx <= 2; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    target.setBlockState(new BlockPos(x + dx, y - 1, z + dz), Blocks.OBSIDIAN.getDefaultState());
                }
            }
        }

        // Обратный разрыв в Эхо
        if (toEcho) {
            target.getChunk((x + 1) >> 4, z >> 4);
            int riftY = target.getTopY(Heightmap.Type.MOTION_BLOCKING, x + 1, z);
            if (!target.getBlockState(new BlockPos(x + 1, riftY - 1, z)).isOf(this)) {
                target.setBlockState(new BlockPos(x + 1, riftY, z), this.getDefaultState());
            }
        }

        player.teleport(target, x + 0.5, y, z + 0.5, player.getYaw(), player.getPitch());
        HollownessState.get(player.getServer()).add(player.getUuid(), 10);
        target.playSound(null, new BlockPos(x, y, z), SoundEvents.BLOCK_PORTAL_TRAVEL,
                SoundCategory.PLAYERS, 0.3F, 0.6F);
        return ActionResult.SUCCESS;
    }
}
