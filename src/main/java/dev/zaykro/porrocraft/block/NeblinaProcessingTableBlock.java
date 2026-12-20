package dev.zaykro.porrocraft.block;

import dev.zaykro.porrocraft.PorroCraft;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class NeblinaProcessingTableBlock extends Block {
    public NeblinaProcessingTableBlock(Settings settings) { super(settings); }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player,
                                 Hand hand, BlockHitResult hit) {
        ItemStack held = player.getStackInHand(hand);
        if (!held.isOf(PorroCraft.NEBLINA_HARVEST)) {
            if (!world.isClient) player.sendMessage(Text.literal("Sostén una cosecha de Neblina y vuelve a usar la mesa."), true);
            return ActionResult.success(world.isClient);
        }
        if (!world.isClient) {
            if (!player.getAbilities().creativeMode) held.decrement(1);
            player.giveItemStack(new ItemStack(PorroCraft.NEBLINA_CIGARETTE));
            player.sendMessage(Text.literal("Has creado un cigarrillo ficticio de Neblina."), true);
        }
        return ActionResult.success(world.isClient);
    }
}
