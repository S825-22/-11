package com.example.rubymod;

import com.example.rubymod.block.ModBlocks;
import com.example.rubymod.entity.ModEntities;
import com.example.rubymod.item.ModItems;
import com.example.rubymod.item.ModTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(RubyMod.MODID)
public class RubyMod {
    public static final String MODID = "rubymod";

    public RubyMod(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModTabs.TABS.register(modEventBus);
    }
}
