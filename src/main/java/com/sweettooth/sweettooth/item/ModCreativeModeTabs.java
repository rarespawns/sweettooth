package com.sweettooth.sweettooth.item;

import com.sweettooth.sweettooth.SweetTooth;
import com.sweettooth.sweettooth.block.ModBlocks;
import com.sweettooth.sweettooth.block.ModFluids;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SweetTooth.MODID);

    public static final Supplier<CreativeModeTab> SWEET_TOOTH_TAB = CREATIVE_MODE_TAB.register("sweet_tooth_tab",
        () -> CreativeModeTab.builder()
                .icon(() -> new ItemStack(ModItems.POWDER_SUGAR.get()))
                .title(Component.translatable("creativetab.sweettooth.sweet_tooth_tab"))
                .displayItems((parameters, output) -> {
                    // Group up ingredients
                    output.accept(ModItems.POWDER_SUGAR);
                    output.accept(ModItems.CITRIC_ACID);
                    output.accept(ModItems.WAX_PAPER);
                    // Group up blocks/placeable items
                    output.accept(ModBlocks.SUGAR_CUBE);
                    // Group up fluid buckets
                    output.accept((ItemLike) ModFluids.CARAMEL_BUCKET);

                    // Group up candy
                    output.accept(ModItems.CARAMEL);
                    // Group up wrapped candy (in the same order as the respective candy)
                    output.accept(ModItems.WRAPPED_CARAMEL);
                    // Pop gems go under here
                })
                .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
