package io.github.junyali.unfaircraft.feature.food;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;

public final class FoodRot {
	public static final UnfairFeature FEATURE = UnfairFeature.of("food", "food_rot", "Food in the inventory rots after a Minecraft day");

	private static final String ROT_TAG = "unfaircraft_rot";

	public static void tick(LivingEntity entity) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!(entity instanceof Player player)) {
			return;
		}

		if (player.level().isClientSide()) {
			return;
		}
		if (player.level().getGameTime() % 20 != 0) {
			return;
		}

		Inventory inventory = player.getInventory();
		for (int i = 0; i < inventory.getContainerSize(); i++) {
			ItemStack stack = inventory.getItem(i);
			if (stack.isEmpty()) continue;

			Item item = stack.getItem();

			if (item == Items.ROTTEN_FLESH) continue;
			if (!stack.has(DataComponents.FOOD)) continue;

			CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
			int rot = tag.getInt(ROT_TAG) + 20;
			// 24000 ticks is a full mc day fyi
			// if only fridges existed in minecraft.. :loll:
			if (rot >= 24000) {
				inventory.setItem(i, new ItemStack(Items.ROTTEN_FLESH, stack.getCount()));
			} else {
				tag.putInt(ROT_TAG, rot);
				stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
			}
		}
	}
}
