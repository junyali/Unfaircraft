package io.github.junyali.unfaircraft.feature.item;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

public final class PickupVanish {
	public static final UnfairFeature FEATURE = UnfairFeature.of("item", "pickup_vanish", "Picked up items may vanish");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.01, "Chance (0-1) for an item stack to vanish when the player picks it up off the ground");

	public static boolean onPickup(Inventory inventory, ItemStack stack) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (inventory.getSlotWithRemainingSpace(stack) == -1 && inventory.getFreeSlot() == -1) {
			return false;
		}

		return inventory.player.level().random.nextFloat() < CHANCE.get().floatValue();
	}
}
