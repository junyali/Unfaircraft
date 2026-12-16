package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;

public final class AnvilCost {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "anvil_cost", "Anvil costs may be multiplied");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) for an anvil cost to be multiplied");
	private static final Option<Double> MULTIPLIER_MIN = FEATURE.range("multiplier_min", 2.0, 1.0, 100.0, "Lowest cost multiplier");
	private static final Option<Double> MULTIPLIER_MAX = FEATURE.range("multiplier_max", 6.0, 1.0, 100.0, "Highest cost multiplier");

	public static int modifyCost(Player player, int originalCost) {
		if (!FEATURE.enabled()) {
			return originalCost;
		}

		if (player.level().isClientSide) {
			return originalCost;
		}

		RandomSource random = player.getRandom();
		if (originalCost > 0 && random.nextFloat() < CHANCE.get().floatValue()) {
			int multiplier = (int) (MULTIPLIER_MIN.get().floatValue() + random.nextFloat() * (MULTIPLIER_MAX.get().floatValue() - MULTIPLIER_MIN.get().floatValue() + 1));
			return originalCost * multiplier;
		}

		return originalCost;
	}
}
