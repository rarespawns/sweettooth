package com.sweettooth.sweettooth.block;

import com.sweettooth.sweettooth.SweetTooth;
import com.sweettooth.sweettooth.item.ModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.concurrent.Flow;
import java.util.function.Supplier;

public class ModFluids {
    // Register for FluidTypes
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, SweetTooth.MODID);
    // Register for Fluids
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, SweetTooth.MODID);

    public static final DeferredHolder<FluidType, FluidType> CARAMEL = FLUID_TYPES.register("caramel_fluid", () -> new FluidType(
            FluidType.Properties.create().descriptionId("fluid.sweettooth.caramel")
    ));
    public static final DeferredHolder<Fluid, FlowingFluid> CARAMEL_SOURCE = FLUIDS.register(
            "caramel", () -> new BaseFlowingFluid.Source(caramelProperties().levelDecreasePerBlock(2).slopeFindDistance(3).tickRate(25))
    );
    public static final DeferredHolder<Fluid, FlowingFluid> CARAMEL_FLOWING = FLUIDS.register(
            "caramel_flowing", () -> new BaseFlowingFluid.Flowing(caramelProperties().levelDecreasePerBlock(2).slopeFindDistance(3).tickRate(25))
    );
    public static final DeferredHolder<Block, LiquidBlock> CARAMEL_LIQUID = ModBlocks.BLOCKS.register("liquid_caramel", () -> new LiquidBlock(
            CARAMEL_SOURCE.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
    ));
    public static final DeferredHolder<Item, BucketItem> CARAMEL_BUCKET = ModItems.ITEMS.register("caramel_bucket", () -> new BucketItem(
            CARAMEL_SOURCE.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)
    ));

    public static void register(IEventBus EventBus) {
        FLUID_TYPES.register(EventBus);
        FLUIDS.register(EventBus);
        EventBus.addListener(ModFluids::clientExt);
    }

    private static final IClientFluidTypeExtensions caramelExt = new IClientFluidTypeExtensions() {
        @Override
        public ResourceLocation getStillTexture() {
            return SweetTooth.resourceLocation("block/caramel_still");
        }

        @Override
        public ResourceLocation getFlowingTexture() {
            return SweetTooth.resourceLocation("block/caramel_flow");
        }
    };

    private static void clientExt(RegisterClientExtensionsEvent event) {
        event.registerFluidType(caramelExt, CARAMEL.get());
    }


    private static BaseFlowingFluid.Properties caramelProperties() {
        return new BaseFlowingFluid.Properties(CARAMEL, CARAMEL_SOURCE, CARAMEL_FLOWING).block(CARAMEL_LIQUID).bucket(CARAMEL_BUCKET);
    }
}
