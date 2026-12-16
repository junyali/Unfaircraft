package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.level.Level;

public final class ShieldFail {
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "shield_fail", "Shields may fail to raise");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.1, "Chance (0-1) for a shield to fail when raised");

	public static boolean onUse(Level level) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (level.isClientSide) {
			return false;
		}

		return level.random.nextFloat() < CHANCE.get().floatValue();
	}
}
