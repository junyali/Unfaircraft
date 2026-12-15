package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;

public final class AnvilCost {
	public static int modifyCost(int originalCost) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.ANVIL.enabled)) {
			return originalCost;
		}

		if (originalCost > 0 && Math.random() < UnfaircraftConfig.ANVIL.costIncreaseChance.get().floatValue()) {
			int multiplier = (int) (UnfaircraftConfig.ANVIL.costMultiplierMin.get().floatValue() + (float) (Math.random() * (UnfaircraftConfig.ANVIL.costMultiplierMax.get().floatValue() - UnfaircraftConfig.ANVIL.costMultiplierMin.get().floatValue() + 1)));
			return originalCost * multiplier;
		}

		return originalCost;
	}
}
