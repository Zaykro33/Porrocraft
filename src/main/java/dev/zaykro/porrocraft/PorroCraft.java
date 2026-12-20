package dev.zaykro.porrocraft;

import dev.zaykro.porrocraft.block.NeblinaLaptopBlock;
import dev.zaykro.porrocraft.block.NeblinaPotBlock;
import dev.zaykro.porrocraft.block.NeblinaProcessingTableBlock;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

import java.util.ArrayList;
import java.util.List;

public class PorroCraft implements ModInitializer {
    public static final String MOD_ID = "porrocraft";
    private static final List<Item> CREATIVE_ITEMS = new ArrayList<>();

    private static Item registerItem(String id, Item item) {
        Item registered = Registry.register(Registries.ITEM, Identifier.of(MOD_ID, id), item);
        CREATIVE_ITEMS.add(registered);
        return registered;
    }

    private static Block registerBlock(String id, Block block) {
        Registry.register(Registries.BLOCK, Identifier.of(MOD_ID, id), block);
        registerItem(id, new BlockItem(block, new Item.Settings()));
        return block;
    }

    public static final Item FIELD_NOTES = registerItem("field_notes", new Item(new Item.Settings().maxCount(1)));
    public static final Item NEBLINA_SEEDS = registerItem("neblina_seeds", new Item(new Item.Settings()));
    public static final Item NEBLINA_HARVEST = registerItem("neblina_harvest", new Item(new Item.Settings()));
    public static final Item NEBLINA_COIN = registerItem("neblina_coin", new Item(new Item.Settings()));
    public static final Item NEBLINA_CIGARETTE = registerItem("neblina_cigarette",
        new Item(new Item.Settings().food(new FoodComponent.Builder()
            .alwaysEdible()
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 20 * 25, 2), 1.0f)
            .build())));

    public static final Block NEBLINA_POT = registerBlock("neblina_pot", new NeblinaPotBlock(
        AbstractBlock.Settings.create().strength(1.5f).ticksRandomly()));
    public static final Block UV_LAMP = registerBlock("uv_lamp",
        new Block(AbstractBlock.Settings.create().strength(1.0f).luminance(state -> 12)));
    public static final Block LAPTOP = registerBlock("laptop",
        new NeblinaLaptopBlock(AbstractBlock.Settings.create().strength(2.0f)));
    public static final Block PROCESSING_TABLE = registerBlock("processing_table",
        new NeblinaProcessingTableBlock(AbstractBlock.Settings.create().strength(2.5f)));
    public static final Block MIXING_TABLE = registerBlock("mixing_table",
        new Block(AbstractBlock.Settings.create().strength(2.5f)));

    public static final ItemGroup PORROCRAFT_GROUP = Registry.register(
        Registries.ITEM_GROUP,
        Identifier.of(MOD_ID, "porrocraft"),
        FabricItemGroup.builder()
            .displayName(Text.translatable("itemGroup.porrocraft.main"))
            .icon(() -> new ItemStack(FIELD_NOTES))
            .entries((context, entries) -> CREATIVE_ITEMS.forEach(entries::add))
            .build()
    );

    @Override
    public void onInitialize() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            var player = handler.player;
            if (player.getCommandTags().add("porrocraft_first_join")) {
                player.getInventory().insertStack(new ItemStack(NEBLINA_COIN, 20));
            }
        });
    }
}
