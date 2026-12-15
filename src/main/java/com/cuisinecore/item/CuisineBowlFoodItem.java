package com.cuisinecore.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * A stackable bowl meal that hands the empty container back when eaten, the way vanilla stews and
 * Farmer's Delight meals do.
 *
 * <p>Vanilla's {@link net.minecraft.world.item.BowlFoodItem} cannot be reused here: it returns a
 * single bowl unconditionally, which would delete the rest of a stack. These meals stack to 16, so
 * the container only becomes the held stack when the last one was eaten; otherwise it goes to the
 * inventory, or on the floor if there is no room.
 */
public class CuisineBowlFoodItem extends Item {

    private final Item container;

    public CuisineBowlFoodItem(Properties properties, Item container) {
        super(properties);
        this.container = container;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);

        if (!(entity instanceof Player player)) {
            return result.isEmpty() ? new ItemStack(this.container) : result;
        }
        if (player.getAbilities().instabuild) {
            return result;
        }

        ItemStack emptied = new ItemStack(this.container);
        if (result.isEmpty()) {
            return emptied;
        }
        if (!player.getInventory().add(emptied)) {
            player.drop(emptied, false);
        }
        return result;
    }
}
