package com.example.rubymod.item;

import com.example.rubymod.RubyMod;
import com.example.rubymod.block.ModBlocks;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RubyMod.MODID);

    public static final Supplier<CreativeModeTab> RUBY_TAB = TABS.register("ruby_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + RubyMod.MODID))
                    .icon(() -> new ItemStack(ModItems.RUBY.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.RUBY);
                        output.accept(ModBlocks.RUBY_BLOCK);
                        output.accept(ModBlocks.RUBY_ORE);
                        output.accept(ModBlocks.DEEPSLATE_RUBY_ORE);
                        output.accept(ModBlocks.RUBY_HEALING_BLOCK);
                        output.accept(ModItems.RUBY_APPLE);
                        output.accept(ModItems.RUBY_SWORD);
                        output.accept(ModItems.RUBY_PICKAXE);
                        output.accept(ModItems.RUBY_SHOVEL);
                        output.accept(ModItems.RUBY_AXE);
                        output.accept(ModItems.RUBY_HOE);
                        output.accept(ModItems.RUBY_HELMET);
                        output.accept(ModItems.RUBY_CHESTPLATE);
                        output.accept(ModItems.RUBY_LEGGINGS);
                        output.accept(ModItems.RUBY_BOOTS);
                        output.accept(ModItems.RUBY_ZOMBIE_SPAWN_EGG);
                    })
                    .build());
}
