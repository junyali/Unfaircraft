package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.item.ItemStack;

public final class PriceGouging {
	public static void modifyCost(ItemStack cost) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MERCHANT_OFFER.enabled)) {
			return;
		}

		if (!cost.isEmpty()) {
			int multiplier = UnfaircraftConfig.MERCHANT_OFFER.multiplier.get();
			int newCount = Math.min(cost.getMaxStackSize(), cost.getCount() * multiplier);
			cost.setCount(newCount);
		}
	}
}
