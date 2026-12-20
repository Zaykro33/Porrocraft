package dev.zaykro.porrocraft.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class NeblinaCigaretteItem extends Item {
    public NeblinaCigaretteItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 20 * 35, 0));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 20 * 25, 1));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 20 * 25, 1));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 20 * 12, 0));
            world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.PLAYERS, 0.8f, 0.7f);
            if (!user.getAbilities().creativeMode) stack.decrement(1);
        } else {
            for (int i = 0; i < 18; i++) {
                double x = user.getX() + (world.random.nextDouble() - 0.5) * 1.8;
                double y = user.getY() + world.random.nextDouble() * 2.0;
                double z = user.getZ() + (world.random.nextDouble() - 0.5) * 1.8;
                world.addParticle(ParticleTypes.END_ROD, x, y, z, 0.0, 0.025, 0.0);
            }
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
