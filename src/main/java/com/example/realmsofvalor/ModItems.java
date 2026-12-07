package com.example.realmsofvalor;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public final class ModItems {
    // Magic ingredients
    public static final Item ARCANE_CRYSTAL = register("arcane_crystal", new Item.Properties());
    public static final Item CASTLE_KEY = register("castle_key", new Item.Properties().rarity(Rarity.EPIC));

    // Rare weapons
    public static final Item RUNEBLADE = register("runeblade", new Item.Properties()
            .sword(ToolMaterials.ARCANE, 4.0F, -2.2F).rarity(Rarity.RARE).fireResistant());
    public static final Item DRAGON_FANG = register("dragon_fang", new Item.Properties()
            .sword(ToolMaterials.DRAGONBONE, 5.0F, -2.0F).rarity(Rarity.EPIC).fireResistant());
    public static final Item STORM_SCEPTER = register("storm_scepter", new Item.Properties()
            .sword(ToolMaterials.ARCANE, 3.0F, -2.4F).rarity(Rarity.EPIC).fireResistant());

    private ModItems() {
    }

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key =
                ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(RealmsOfValorMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
    }

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(RUNEBLADE);
            entries.accept(DRAGON_FANG);
            entries.accept(STORM_SCEPTER);
            entries.accept(CASTLE_KEY);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(ARCANE_CRYSTAL);
        });
    }
}
