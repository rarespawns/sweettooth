package com.sweettooth.sweettooth.item;

import com.sweettooth.sweettooth.SweetTooth;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SweetTooth.MODID);

    public static final DeferredItem<Item> POWDER_SUGAR = ITEMS.register("powder_sugar",
            () -> new Item(new Item.Properties())
    );
    public static final DeferredItem<Item> WAX_PAPER = ITEMS.register("wax_paper",
            () -> new Item(new Item.Properties())
    );
    public static final DeferredItem<Item> CITRIC_ACID = ITEMS.register("citric_acid",
            () -> new Item(new Item.Properties())
    );

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
