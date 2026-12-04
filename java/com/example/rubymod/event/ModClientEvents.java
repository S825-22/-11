package com.example.rubymod.event;

import com.example.rubymod.RubyMod;
import com.example.rubymod.entity.ModEntities;
import com.example.rubymod.entity.RubyZombieRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = RubyMod.MODID, value = Dist.CLIENT)
public class ModClientEvents {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntities.RUBY_ZOMBIE.get(), RubyZombieRenderer::new);
    }
}
