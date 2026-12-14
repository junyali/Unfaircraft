package io.github.junyali.unfaircraft.feature.item;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.player.Player;

public final class PickupVanish {
	public static boolean onAddItem(Player player) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PLAYER.enabled)) {
			return false;
		}

		return !player.level().isClientSide() && player.level().random.nextFloat() < UnfaircraftConfig.PLAYER.pickupFailChance.get().floatValue();
	}
}
