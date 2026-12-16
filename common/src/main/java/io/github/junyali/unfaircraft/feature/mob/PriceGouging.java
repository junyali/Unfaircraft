package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.item.ItemStack;

public final class PriceGouging {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "price_gouging", "Villagers and wandering traders charge more");
	private static final Option<Integer> MULTIPLIER = FEATURE.range("multiplier", 3, 1, 64, "Multiplier for the first cost of every trade");

	public static void modifyCost(ItemStack cost) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!cost.isEmpty()) {
			int multiplier = MULTIPLIER.get();
			int newCount = Math.min(cost.getMaxStackSize(), cost.getCount() * multiplier);
			cost.setCount(newCount);
		}
	}
}
