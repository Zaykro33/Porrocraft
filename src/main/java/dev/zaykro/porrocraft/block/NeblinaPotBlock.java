package dev.zaykro.porrocraft.block;

import dev.zaykro.porrocraft.PorroCraft;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class NeblinaPotBlock extends Block {
    public static final BooleanProperty PLANTED = BooleanProperty.of("planted");
    public static final IntProperty AGE = IntProperty.of("age", 0, 3);

    public NeblinaPotBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState().with(PLANTED, false).with(AGE, 0));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(PLANTED, AGE);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        ItemStack held = player.getMainHandStack();
        if (!state.get(PLANTED) && held.isOf(PorroCraft.NEBLINA_SEEDS)) {
            if (!world.isClient) {
                world.setBlockState(pos, state.with(PLANTED, true).with(AGE, 0));
                if (!player.getAbilities().creativeMode) held.decrement(1);
                player.sendMessage(net.minecraft.text.Text.literal("Neblina plantada. Coloca la lámpara UV en un bloque contiguo para acelerar su crecimiento."), true);
            }
            return ActionResult.success(world.isClient);
        }
        if (state.get(PLANTED) && state.get(AGE) >= 3) {
            if (!world.isClient) {
                player.giveItemStack(new ItemStack(PorroCraft.NEBLINA_HARVEST, 2));
                world.setBlockState(pos, state.with(PLANTED, false).with(AGE, 0));
                player.sendMessage(net.minecraft.text.Text.literal("Has recogido la cosecha de Neblina."), true);
            }
            return ActionResult.success(world.isClient);
        }
        return ActionResult.PASS;
    }

    private boolean hasNearbyLamp(World world, BlockPos pos) {
        return world.getBlockState(pos.north()).isOf(PorroCraft.UV_LAMP)
            || world.getBlockState(pos.south()).isOf(PorroCraft.UV_LAMP)
            || world.getBlockState(pos.east()).isOf(PorroCraft.UV_LAMP)
            || world.getBlockState(pos.west()).isOf(PorroCraft.UV_LAMP);
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (state.get(PLANTED) && state.get(AGE) < 3 && hasNearbyLamp(world, pos)) {
            world.setBlockState(pos, state.with(AGE, state.get(AGE) + 1));
        }
    }
}
