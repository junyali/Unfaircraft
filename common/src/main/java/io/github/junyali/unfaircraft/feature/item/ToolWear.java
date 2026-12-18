package io.github.junyali.unfaircraft.feature.item;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;

public final class ToolWear {
	public static final UnfairFeature FEATURE = UnfairFeature.of("item", "tool_wear", "Tools may lose extra durability");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) for a tool to take extra durability damage when used");
	private static final Option<Integer> DAMAGE_MIN = FEATURE.range("damage_min", 2, 1, 1000, "Lowest extra durability damage");
	private static final Option<Integer> DAMAGE_MAX = FEATURE.range("damage_max", 20, 1, 1000, "Highest extra durability damage");

	public static int modifyDamage(ItemStack stack, int amount, RandomSource random) {
		if (!FEATURE.enabled()) {
			return amount;
		}

		if (stack.getItem() instanceof TieredItem) {
			if (random.nextFloat() < CHANCE.get().floatValue()) {
				// more maths owo
				int durabilityLoss = DAMAGE_MIN.get() + random.nextInt(Math.max(DAMAGE_MAX.get() - DAMAGE_MIN.get(), 0) + 1);

				return amount + durabilityLoss;
			}
		}
		return amount;
	}
}
