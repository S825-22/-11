package com.example.rubymod.util;

import com.example.rubymod.RubyMod;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> INCORRECT_FOR_RUBY_TOOL =
                BlockTags.create(Identifier.fromNamespaceAndPath(RubyMod.MODID, "incorrect_for_ruby_tool"));
    }

    public static class Items {
        public static final TagKey<Item> RUBY_REPAIRABLE =
                ItemTags.create(Identifier.fromNamespaceAndPath(RubyMod.MODID, "ruby_repairable"));
    }
}
