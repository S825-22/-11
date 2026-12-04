package com.example.rubymod.entity;

import com.example.rubymod.RubyMod;
import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, RubyMod.MODID);

    public static final ResourceKey<EntityType<?>> RUBY_ZOMBIE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(RubyMod.MODID, "ruby_zombie"));

    public static final Supplier<EntityType<RubyZombieEntity>> RUBY_ZOMBIE =
            ENTITY_TYPES.register("ruby_zombie", () -> EntityType.Builder.of(RubyZombieEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f).clientTrackingRange(8).build(RUBY_ZOMBIE_KEY));
}
