package io.github.junyali.unfaircraft.feature.item;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.player.Player;

public final class PickupVanish {
	public static final UnfairFeature FEATURE = UnfairFeature.of("item", "pickup_vanish", "Picked up items may vanish");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.01, "Chance (0-1) for an item given to the player to vanish");

	public static boolean onAddItem(Player player) {
		if (!FEATURE.enabled()) {
			return false;
		}

		return !player.level().isClientSide() && player.level().random.nextFloat() < CHANCE.get().floatValue();
	}
}
