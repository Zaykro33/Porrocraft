package dev.zaykro.porrocraft.block;

import dev.zaykro.porrocraft.screen.NeblinaShopScreenHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class NeblinaLaptopBlock extends Block {
    public NeblinaLaptopBlock(Settings settings) { super(settings); }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            player.openHandledScreen(new SimpleNamedScreenHandlerFactory(
                (syncId, inventory, user) -> new NeblinaShopScreenHandler(syncId, inventory),
                Text.literal("PorroCraft Store")
            ));
        }
        return ActionResult.success(world.isClient);
    }
}
