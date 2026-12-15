package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.item.context.BlockPlaceContext;

public final class PlaceFail {
	public static boolean onPlace(BlockPlaceContext context) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.BLOCK_INTERACTION.enabled)) {
			return false;
		}

		return context.getLevel().random.nextFloat() < UnfaircraftConfig.BLOCK_INTERACTION.placeFailChance.get().floatValue();
	}
}
