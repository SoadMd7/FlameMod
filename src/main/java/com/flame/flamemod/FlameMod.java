
package com.flame.flamemod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class FlameMod implements ModInitializer {

    public static final String MOD_ID = "flamemod";

    public static final Item FLAME_INGOT =
        registerItem("flame_ingot", new Item(new Item.Properties()));

    public static final Item LIGHTNING_CORE =
        registerItem("lightning_core", new Item(new Item.Properties()));

    public static final Item FLAME_CRYSTAL =
        registerItem("flame_crystal", new Item(new Item.Properties()));

    public static final Item FLAME_SWORD =
        registerItem("flame_sword",
            new SwordItem(Tiers.DIAMOND,
                new Item.Properties().attributes(
                    SwordItem.createAttributes(Tiers.DIAMOND, 5, -2.4f)
                )
            )
        );

    public static final ResourceKey<Block> FLAME_BLOCK_KEY =
        ResourceKey.create(
            Registries.BLOCK,
            Identifier.fromNamespaceAndPath(MOD_ID, "flame_block")
        );

    public static final Block FLAME_BLOCK =
        Registry.register(
            BuiltInRegistries.BLOCK,
            FLAME_BLOCK_KEY,
            new Block(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_ORANGE)
                .strength(4.0f)
                .setId(FLAME_BLOCK_KEY))
        );

    private static Item registerItem(String name, Item item) {
        ResourceKey<Item> key = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath(MOD_ID, name)
        );

        return Registry.register(
            BuiltInRegistries.ITEM,
            key,
            item
        );
    }

    @Override
    public void onInitialize() {
        System.out.println("FlameMod Loaded!");
    
package com.flame.flamemod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class FlameMod implements ModInitializer {

    public static final String MOD_ID = "flamemod";

    public static final Item FLAME_INGOT =
        registerItem("flame_ingot", new Item(new Item.Properties()));

    public static final Item LIGHTNING_CORE =
        registerItem("lightning_core", new Item(new Item.Properties()));

    public static final Item FLAME_CRYSTAL =
        registerItem("flame_crystal", new Item(new Item.Properties()));

    public static final Item FLAME_SWORD =
        registerItem("flame_sword",
            new SwordItem(Tiers.DIAMOND,
                new Item.Properties().attributes(
                    SwordItem.createAttributes(Tiers.DIAMOND, 5, -2.4f)
                )
            )
        );

    public static final ResourceKey<Block> FLAME_BLOCK_KEY =
        ResourceKey.create(
            Registries.BLOCK,
            Identifier.fromNamespaceAndPath(MOD_ID, "flame_block")
        );

    public static final Block FLAME_BLOCK =
        Registry.register(
            BuiltInRegistries.BLOCK,
            FLAME_BLOCK_KEY,
            new Block(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_ORANGE)
                .strength(4.0f)
                .setId(FLAME_BLOCK_KEY))
        );

    private static Item registerItem(String name, Item item) {
        ResourceKey<Item> key = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath(MOD_ID, name)
        );

        return Registry.register(
            BuiltInRegistries.ITEM,
            key,
            item
        );
    }

    @Override
    public void onInitialize() {
        System.out.println("FlameMod Loaded!");
    }
}

