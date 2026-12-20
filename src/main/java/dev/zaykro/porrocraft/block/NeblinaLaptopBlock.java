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

public class NeblinaLaptopBlock extends Block {
    public NeblinaLaptopBlock(Settings settings) { super(settings); }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player,
                                 Hand hand, BlockHitResult hit) {
        if (world.isClient) return ActionResult.SUCCESS;
        ItemStack held = player.getMainHandStack();
        player.sendMessage(Text.literal("§bPORROCRAFT STORE §7| Semillas de Neblina: §e5 monedas"), false);
        player.sendMessage(Text.literal("§7Pedidos: no tienes pedidos activos."), false);
        if (hand == Hand.MAIN_HAND && held.isOf(PorroCraft.NEBLINA_COIN) && held.getCount() >= 5) {
            held.decrement(5);
            player.giveItemStack(new ItemStack(PorroCraft.NEBLINA_SEEDS));
            player.sendMessage(Text.literal("§aCompra realizada: 1 paquete de semillas de Neblina."), false);
        } else {
            player.sendMessage(Text.literal("§7Para comprar, sostén al menos 5 monedas de PorroCraft en la mano."), false);
        }
        return ActionResult.SUCCESS;
    }
}
