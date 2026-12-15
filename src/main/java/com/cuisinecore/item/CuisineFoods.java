package com.cuisinecore.item;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class CuisineFoods {

    public static FoodProperties dish(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation).build();
    }

    public static FoodProperties meat(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation).meat().build();
    }

    public static FoodProperties dish(int nutrition, float saturation, MobEffect effect, int duration, float chance) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation)
                .effect(() -> new MobEffectInstance(effect, duration, 0), chance).build();
    }

    public static FoodProperties dish(int nutrition, float saturation, MobEffect effect, int duration) {
        return dish(nutrition, saturation, effect, duration, 1.0F);
    }

    /**
     * A meal that also grants the Saturation effect.
     *
     * <p>Saturation is instantaneous: it re-applies on every tick of its duration, each tick
     * restoring one food point and two saturation points. {@code saturationTicks} is therefore a
     * magnitude, not a timer - anything above roughly 20 pins the player's hunger bar at full for
     * its whole duration. Vanilla's suspicious stew uses 7.
     */
    public static FoodProperties nourishingMeal(int nutrition, float saturation, int saturationTicks) {
        return dish(nutrition, saturation, MobEffects.SATURATION, saturationTicks);
    }
}
