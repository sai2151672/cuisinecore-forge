package com.cuisinecore.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class CuisineItems {

    public static DeferredRegister<Item> items(String modId) {
        return DeferredRegister.create(ForgeRegistries.ITEMS, modId);
    }

    public static Item ingredient() {
        return new Item(new Item.Properties());
    }

    public static Item food(FoodProperties properties) {
        return new Item(new Item.Properties().food(properties));
    }

    /** A stackable meal served in a bowl. Eating it returns the empty bowl. */
    public static Item bowl(FoodProperties properties) {
        return new CuisineBowlFoodItem(new Item.Properties().stacksTo(16).food(properties), Items.BOWL);
    }

    public static Item drink(FoodProperties properties) {
        return new Item(new Item.Properties().stacksTo(1).food(properties));
    }
}
