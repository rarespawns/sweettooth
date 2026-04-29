package com.sweettooth.sweettooth.item;

import com.sweettooth.sweettooth.SweetTooth;
import com.sweettooth.sweettooth.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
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
                    output.accept(ModItems.POWDER_SUGAR);
                    output.accept(ModItems.CITRIC_ACID);
                    output.accept(ModItems.WAX_PAPER);
                    output.accept(ModBlocks.SUGAR_CUBE);
                })
                .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
