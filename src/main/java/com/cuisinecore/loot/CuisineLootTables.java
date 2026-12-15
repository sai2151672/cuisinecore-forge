package com.cuisinecore.loot;

import com.cuisinecore.CuisineCore;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithLootingCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

public class CuisineLootTables {

    /**
     * A pool that rolls once for {@code item}. A negative {@code minCount} is the vanilla idiom for
     * "chance of dropping nothing" - the stack ends up empty and is discarded.
     *
     * @return null when {@code item} is null, so a drop whose source mod changed its ids is skipped
     *         instead of taking the rest of the table down with it
     */
    @Nullable
    public static LootPool.Builder drop(@Nullable Item item, float minCount, float maxCount, float minLooting, float maxLooting) {
        if (item == null) {
            return null;
        }
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minCount, maxCount)))
                        .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(minLooting, maxLooting))));
    }

    /** A pool with no looting bonus, for drops whose source table does not apply one. */
    @Nullable
    public static LootPool.Builder drop(@Nullable Item item, float minCount, float maxCount) {
        if (item == null) {
            return null;
        }
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minCount, maxCount))));
    }

    /**
     * A single-item pool gated behind a looting-scaled chance, for rare drops such as
     * {@code alexsmobs:bear_dust}.
     */
    @Nullable
    public static LootPool.Builder rareDrop(@Nullable Item item, float chance, float lootingMultiplier) {
        if (item == null) {
            return null;
        }
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(chance, lootingMultiplier))
                .add(LootItem.lootTableItem(item));
    }

    /** Builds a table from the given pools, skipping any that could not be resolved. */
    public static LootTable table(LootPool.Builder... pools) {
        LootTable.Builder builder = LootTable.lootTable();
        for (LootPool.Builder pool : pools) {
            if (pool != null) {
                builder.withPool(pool);
            }
        }
        return builder.build();
    }

    public static ResourceLocation location(String modId, String path) {
        return new ResourceLocation(modId, path);
    }

    /**
     * Looks up an item belonging to another mod.
     *
     * <p>{@code ForgeRegistries.ITEMS} is a defaulted registry, so an unknown id resolves to
     * {@code minecraft:air} rather than null - which turns a typo into a loot pool that drops
     * nothing and reports nothing. This normalises that to null and logs it, and the {@code drop}
     * helpers above skip the pool rather than silently rolling air.
     *
     * @return the item, or null if no such item is registered
     */
    @Nullable
    public static Item item(String modId, String path) {
        ResourceLocation id = location(modId, path);
        Item item = ForgeRegistries.ITEMS.getValue(id);
        if (item == null || item == Items.AIR) {
            CuisineCore.LOGGER.error("Unknown item '{}' referenced by a loot table modifier; "
                    + "that drop will be skipped. Check the id against the source mod.", id);
            return null;
        }
        return item;
    }
}
