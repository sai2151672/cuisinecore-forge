package com.cuisinecore.item;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

public class CuisineCreativeTabs {

    public static void accept(BuildCreativeModeTabContentsEvent event, Collection<? extends Supplier<? extends ItemLike>> foods) {
        accept(event, foods, List.of());
    }

    public static void accept(BuildCreativeModeTabContentsEvent event, Collection<? extends Supplier<? extends ItemLike>> foods,
            Collection<? extends Supplier<? extends ItemLike>> ingredients) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            for (Supplier<? extends ItemLike> food : foods) {
                event.accept(food);
            }
        } else if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            for (Supplier<? extends ItemLike> ingredient : ingredients) {
                event.accept(ingredient);
            }
        }
    }
}
