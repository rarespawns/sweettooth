package com.sweettooth.sweettooth.block;

import com.sweettooth.sweettooth.SweetTooth;
import com.sweettooth.sweettooth.item.ModFoodProperties;
import com.sweettooth.sweettooth.item.ModItems;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColoredFallingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.WaterFluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SweetTooth.MODID);


    public static final DeferredBlock<Block> SUGAR_CUBE = registerBlock("sugar_cube",
            () -> new ColoredFallingBlock(
                    new ColorRGBA(0xFF_FF_FF),
                    BlockBehaviour.Properties.of()
                    .strength(0.5f).sound(SoundType.SAND)),
            new Item.Properties().food(ModFoodProperties.SUGAR_CUBE)
    );


    // Register block with provided item properties
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block, Item.Properties itemProperties) {
        // Create and register the block
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        // Register the block item
        registerBlockItem(name, toReturn, itemProperties);
        // Return the created block
        return toReturn;
    }
    // Register block with default item properties
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        // Create and register the block
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        // Register the block item
        registerBlockItem(name, toReturn);
        // Return the created block
        return toReturn;
    }

    // Register item with provided properties
    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block, Item.Properties properties) {
        // Register the block's item
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), properties));
    }
    // Register item with default properties
    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        // Register the block's item
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
