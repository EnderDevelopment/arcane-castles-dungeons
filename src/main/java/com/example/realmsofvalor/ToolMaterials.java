package com.example.realmsofvalor;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ToolMaterial;

public final class ToolMaterials {
    public static final ToolMaterial ARCANE =
            new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2031, 10.0F, 4.0F, 18, ItemTags.NETHERITE_TOOL_MATERIALS);
    public static final ToolMaterial DRAGONBONE =
            new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3042, 11.0F, 5.0F, 15, ItemTags.NETHERITE_TOOL_MATERIALS);

    private ToolMaterials() {
    }
}
