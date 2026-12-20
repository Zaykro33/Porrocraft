package dev.zaykro.porrocraft.screen;

import dev.zaykro.porrocraft.PorroCraft;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class NeblinaShopScreenHandler extends GenericContainerScreenHandler {
    public NeblinaShopScreenHandler(int syncId, PlayerInventory inventory) {
        super(ScreenHandlerType.GENERIC_9X3, syncId, inventory, 3);
        ItemStack title = named(PorroCraft.FIELD_NOTES, "§bPORROCRAFT STORE", "§7Tienda oficial");
        ItemStack seeds = named(PorroCraft.NEBLINA_SEEDS, "§aSemillas de Neblina", "§ePrecio: 5 monedas", "§7Pulsa para comprar");
        ItemStack harvest = named(PorroCraft.NEBLINA_HARVEST, "§2Cosecha de Neblina", "§7Producto de cultivo");
        ItemStack info = named(PorroCraft.NEBLINA_COIN, "§6Tu monedero", "§7Cada compra cuesta 5 monedas");
        setStack(4, title);
        setStack(11, seeds);
        setStack(13, harvest);
        setStack(15, info);
    }

    private static ItemStack named(net.minecraft.item.Item item, String name, String... lore) {
        ItemStack stack = new ItemStack(item);
        stack.setCustomName(Text.literal(name));
        return stack;
    }

    @Override
    public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
        if (slotIndex >= 27) {
            super.onSlotClick(slotIndex, button, actionType, player);
            return;
        }
        if (slotIndex == 11 && actionType == SlotActionType.PICKUP && button == 0) {
            int remaining = 5;
            for (int i = 0; i < player.getInventory().size() && remaining > 0; i++) {
                ItemStack stack = player.getInventory().getStack(i);
                if (stack.isOf(PorroCraft.NEBLINA_COIN)) {
                    int taken = Math.min(remaining, stack.getCount());
                    stack.decrement(taken);
                    remaining -= taken;
                }
            }
            if (remaining == 0) {
                player.giveItemStack(new ItemStack(PorroCraft.NEBLINA_SEEDS));
                player.sendMessage(Text.literal("§aCompra completada: semillas de Neblina."), true);
            } else {
                player.sendMessage(Text.literal("§cNo tienes suficientes monedas. Necesitas 5."), true);
                // Refund any partial payment.
                player.getInventory().insertStack(new ItemStack(PorroCraft.NEBLINA_COIN, 5 - remaining));
            }
            sendContentUpdates();
        }
    }
}
