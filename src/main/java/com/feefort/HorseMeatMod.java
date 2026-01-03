package com.feefort;

import com.feefort.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKey;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class HorseMeatMod implements ModInitializer {
	public static final String MOD_ID = "horsemeatmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();

		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			Optional<RegistryKey<LootTable>> HORSE_LOOT_TABLE_ID = EntityType.HORSE.getLootTableKey();
			if (source.isBuiltin() && HORSE_LOOT_TABLE_ID.isPresent() && HORSE_LOOT_TABLE_ID.get().equals(key)) {
				LootPool.Builder poolBuilder = LootPool.builder()
						.with(ItemEntry.builder(ModItems.RAW_HORSE_MEAT)
								.apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))));
				tableBuilder.pool(poolBuilder);
			}
		});
	}
}