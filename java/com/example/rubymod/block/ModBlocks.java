package com.example.rubymod.block;

import com.example.rubymod.RubyMod;
import com.example.rubymod.item.ModItems;
import java.util.function.Function;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(RubyMod.MODID);

    public static final DeferredBlock<Block> RUBY_BLOCK = registerBlock("ruby_block",
            props -> new Block(props.mapColor(MapColor.COLOR_RED).strength(5.0F, 6.0F)
                    .sound(SoundType.METAL).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> RUBY_ORE = registerBlock("ruby_ore",
            props -> new DropExperienceBlock(UniformInt.of(3, 7),
                    props.strength(3.0F, 3.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DEEPSLATE_RUBY_ORE = registerBlock("deepslate_ruby_ore",
            props -> new DropExperienceBlock(UniformInt.of(3, 7),
                    props.strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> RUBY_HEALING_BLOCK = registerBlock("ruby_healing_block",
            props -> new RubyHealingBlock(props.mapColor(MapColor.COLOR_RED).strength(4.0F, 6.0F)
                    .sound(SoundType.METAL).requiresCorrectToolForDrops().lightLevel(state -> 8)));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        ModItems.ITEMS.registerItem(name, props -> new BlockItem(toReturn.get(), props.useBlockDescriptionPrefix()));
        return toReturn;
    }
}
