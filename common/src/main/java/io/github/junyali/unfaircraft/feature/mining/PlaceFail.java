package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.item.context.BlockPlaceContext;

public final class PlaceFail {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mining", "place_fail", "Placing a block may fail");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) for a block placement to fail");

	public static boolean onPlace(BlockPlaceContext context) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if(context.getLevel().isClientSide) {
			return false;
		}

		return context.getLevel().random.nextFloat() < CHANCE.get().floatValue();
	}
}
