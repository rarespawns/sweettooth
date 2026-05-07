package com.sweettooth.sweettooth.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {
    public static final FoodProperties SUGAR_CUBE = new FoodProperties.Builder().nutrition(0).saturationModifier(0)
            .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 300, 2), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 300, 0), 1.0F).build();
    public static final FoodProperties BASIC_CANDY_SOFT = new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f).alwaysEdible().build();
}
