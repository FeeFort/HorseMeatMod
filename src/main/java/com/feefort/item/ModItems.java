package com.feefort.item;

import com.feefort.HorseMeatMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;


public class ModItems {
    public static final Item RAW_HORSE_MEAT = registerItem("raw_horse_meat", new Item(new Item.Settings()
            .food(new FoodComponent.Builder().nutrition(3).saturationModifier(0.2f).build())
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(HorseMeatMod.MOD_ID, "raw_horse_meat")))
    ));

    public static final Item COOKED_HORSE_MEAT = registerItem("cooked_horse_meat", new Item(new Item.Settings()
            .food(new FoodComponent.Builder().nutrition(8).saturationModifier(0.8f).build())
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(HorseMeatMod.MOD_ID, "cooked_horse_meat")))
    ));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(HorseMeatMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        HorseMeatMod.LOGGER.info("Registering Mod Items for " + HorseMeatMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(RAW_HORSE_MEAT);
            entries.add(COOKED_HORSE_MEAT);
        });
    }
}
