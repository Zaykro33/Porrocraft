package dev.zaykro.porrocraft;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.LinkedHashMap;
import java.util.Map;

public class PorroCraft implements ModInitializer {
    public static final String MOD_ID = "porrocraft";
    private static final Map<String, Item> ARCHIVE_ITEMS = new LinkedHashMap<>();

    private static Item registerArchiveCard(String id) {
        Item item = Registry.register(Registries.ITEM,
            Identifier.of(MOD_ID, id), new Item(new Item.Settings().maxCount(1)));
        ARCHIVE_ITEMS.put(id, item);
        return item;
    }

    public static final Item FIELD_NOTES = registerArchiveCard("field_notes");

    public static final ItemGroup PORROCRAFT_GROUP = Registry.register(
        Registries.ITEM_GROUP,
        Identifier.of(MOD_ID, "porrocraft"),
        FabricItemGroup.builder()
            .displayName(Text.translatable("itemGroup.porrocraft.main"))
            .icon(() -> new ItemStack(FIELD_NOTES))
            .entries((context, entries) -> ARCHIVE_ITEMS.values().forEach(entries::add))
            .build()
    );

    @Override
    public void onInitialize() {
        // Lore-only archive cards: they are non-consumable collectibles,
        // not substances, recipes, or instructions for real-world activity.
        String[] dossiers = {
            "cannabis_dossier", "cocaine_dossier", "methamphetamine_dossier",
            "heroin_dossier", "mdma_dossier", "lsd_dossier", "ketamine_dossier",
            "amphetamine_dossier", "opioids_dossier", "benzodiazepines_dossier"
        };
        for (String id : dossiers) {
            registerArchiveCard(id);
        }
    }
}
