package com.example.rubymod.item;

import com.example.rubymod.util.ModTags;
import net.minecraft.world.item.ToolMaterial;

public class ModToolTiers {
    // incorrect-blocks tag, durability, mining speed, attack damage bonus, enchantability, repair tag
    public static final ToolMaterial RUBY = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_RUBY_TOOL,
            1800, 8.5f, 3.5f, 22, ModTags.Items.RUBY_REPAIRABLE);
}
