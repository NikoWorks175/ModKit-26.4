package dev.modkit;

import java.util.function.Function;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModKit implements ModInitializer {

    public static final String MOD_ID = "modkit";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("ModKit initialized.");
    }

    // ITEM REGISTRATION

    public static <T extends Item> T registerItem(
            String namespace,
            String path,
            Function<Item.Properties, T> factory,
            Item.Properties properties
    ) {
        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(namespace, path)
        );

        T item = factory.apply(properties.setId(itemKey));

        Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                item
        );

        return item;
    }

    // BLOCK REGISTRATION WITH BLOCK ITEM

    public static <T extends Block> T registerBlock(
            String namespace,
            String path,
            Function<BlockBehaviour.Properties, T> factory,
            BlockBehaviour.Properties properties
    ) {
        Identifier identifier =
                Identifier.fromNamespaceAndPath(namespace, path);

        ResourceKey<Block> blockKey = ResourceKey.create(
                Registries.BLOCK,
                identifier
        );

        T block = factory.apply(properties.setId(blockKey));

        Registry.register(
                BuiltInRegistries.BLOCK,
                blockKey,
                block
        );

        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                identifier
        );

        BlockItem blockItem = new BlockItem(
                block,
                new Item.Properties()
                        .useBlockDescriptionPrefix()
                        .setId(itemKey)
        );

        Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                blockItem
        );

        return block;
    }

    // BLOCK REGISTRATION WITHOUT BLOCK ITEM

    public static <T extends Block> T registerBlockWithoutItem(
            String namespace,
            String path,
            Function<BlockBehaviour.Properties, T> factory,
            BlockBehaviour.Properties properties
    ) {
        ResourceKey<Block> blockKey = ResourceKey.create(
                Registries.BLOCK,
                Identifier.fromNamespaceAndPath(namespace, path)
        );

        T block = factory.apply(properties.setId(blockKey));

        Registry.register(
                BuiltInRegistries.BLOCK,
                blockKey,
                block
        );

        return block;
    }
}
