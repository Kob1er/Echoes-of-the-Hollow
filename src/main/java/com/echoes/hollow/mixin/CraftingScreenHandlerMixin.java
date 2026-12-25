package com.echoes.hollow.mixin;

import com.echoes.hollow.HollownessState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Забытый рецепт не даёт результата на верстаке
@Mixin(CraftingScreenHandler.class)
public class CraftingScreenHandlerMixin {
    @Inject(method = "updateResult", at = @At("TAIL"))
    private static void echoes$forgottenRecipe(ScreenHandler handler, World world, PlayerEntity player,
                                               RecipeInputInventory input, CraftingResultInventory result,
                                               CallbackInfo ci) {
        if (player instanceof ServerPlayerEntity serverPlayer
                && result.getStack(0).isOf(Items.DIAMOND_PICKAXE)
                && HollownessState.get(serverPlayer.getServer()).hasForgotten(serverPlayer.getUuid())) {
            result.setStack(0, ItemStack.EMPTY);
            handler.setPreviousTrackedSlot(0, ItemStack.EMPTY);
            serverPlayer.networkHandler.sendPacket(new ScreenHandlerSlotUpdateS2CPacket(
                    handler.syncId, handler.nextRevision(), 0, ItemStack.EMPTY));
        }
    }
}
