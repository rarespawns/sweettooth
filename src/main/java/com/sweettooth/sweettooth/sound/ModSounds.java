package com.sweettooth.sweettooth.sound;

import com.sweettooth.sweettooth.SweetTooth;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, SweetTooth.MODID);

    public static final Supplier<SoundEvent> CANDY_UNWRAP = registerSoundEvent("candy_unwrap_balatro");

    private static Supplier<SoundEvent> registerSoundEvent (String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(SweetTooth.resourceLocation(name)));

    }
    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
