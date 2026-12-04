package com.example.rubymod.item;

import com.example.rubymod.RubyMod;
import com.example.rubymod.entity.ModEntities;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RubyMod.MODID);

    public static final DeferredItem<Item> RUBY = ITEMS.registerItem("ruby", Item::new);

    public static final DeferredItem<Item> RUBY_APPLE = ITEMS.registerItem("ruby_apple",
            props -> new Item(props.food(ModFoodProperties.RUBY_APPLE, ModFoodProperties.RUBY_APPLE_EFFECT)));

    public static final DeferredItem<Item> RUBY_SWORD = ITEMS.registerItem("ruby_sword",
            props -> new Item(props.sword(ModToolTiers.RUBY, 3f, -2.4f)));
    public static final DeferredItem<Item> RUBY_PICKAXE = ITEMS.registerItem("ruby_pickaxe",
            props -> new Item(props.pickaxe(ModToolTiers.RUBY, 1.0F, -2.8f)));
    public static final DeferredItem<ShovelItem> RUBY_SHOVEL = ITEMS.registerItem("ruby_shovel",
            props -> new ShovelItem(ModToolTiers.RUBY, 1.5F, -3.0f, props));
    public static final DeferredItem<AxeItem> RUBY_AXE = ITEMS.registerItem("ruby_axe",
            props -> new AxeItem(ModToolTiers.RUBY, 6.0F, -3.2f, props));
    public static final DeferredItem<HoeItem> RUBY_HOE = ITEMS.registerItem("ruby_hoe",
            props -> new HoeItem(ModToolTiers.RUBY, 0F, -3.0f, props));

    public static final DeferredItem<Item> RUBY_HELMET = ITEMS.registerItem("ruby_helmet",
            props -> new Item(props.humanoidArmor(ModArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final DeferredItem<Item> RUBY_CHESTPLATE = ITEMS.registerItem("ruby_chestplate",
            props -> new Item(props.humanoidArmor(ModArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> RUBY_LEGGINGS = ITEMS.registerItem("ruby_leggings",
            props -> new Item(props.humanoidArmor(ModArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> RUBY_BOOTS = ITEMS.registerItem("ruby_boots",
            props -> new Item(props.humanoidArmor(ModArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.BOOTS)));

    public static final DeferredItem<Item> RUBY_ZOMBIE_SPAWN_EGG = ITEMS.registerItem("ruby_zombie_spawn_egg",
            props -> new SpawnEggItem(props.spawnEgg(ModEntities.RUBY_ZOMBIE.get())));
}
