package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public final class LootTroll {
	private static boolean isStructureLootTable(ResourceLocation lootTableId) {
		String path = lootTableId.getPath();
		return path.contains("chests") ||
				path.contains("stronghold") ||
				path.contains("dungeon") ||
				path.contains("pyramid") ||
				path.contains("mansion") ||
				path.contains("end_city") ||
				path.contains("bastion") ||
				path.contains("shipwreck");
	}

	private static ObjectArrayList<ItemStack> createTrollLoot(RandomSource random) {
		ObjectArrayList<ItemStack> trollItems = new ObjectArrayList<>();

		int trollType = random.nextInt(3);

		switch (trollType) {
			case 0:
				for (int i = 0; i < 9; i++) {
					trollItems.add(new ItemStack(Items.COAL, 1));
				}
				break;

			case 1:
				trollItems.add(new ItemStack(Items.DIRT, 1));
				break;

			case 2:
				trollItems.add(new ItemStack(Items.ROTTEN_FLESH, 64));
				break;
		}

		return trollItems;
	}

	@Nullable
	public static ObjectArrayList<ItemStack> modifyLoot(Optional<ResourceLocation> randomSequence, LootContext context, ObjectArrayList<ItemStack> originalLoot) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.LOOT_TABLE.enabled)) {
			return null;
		}

		if (randomSequence.isEmpty()) {
			return null;
		}

		ResourceLocation lootTableId = randomSequence.get();

		if (isStructureLootTable(lootTableId)) {
			if (!originalLoot.isEmpty() && context.getRandom().nextFloat() < UnfaircraftConfig.LOOT_TABLE.trollChance.get().floatValue()) {
				return new ObjectArrayList<>(createTrollLoot(context.getRandom()));
			}
		}

		return null;
	}
}
