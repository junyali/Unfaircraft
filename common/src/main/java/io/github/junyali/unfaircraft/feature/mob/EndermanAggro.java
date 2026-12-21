package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public final class EndermanAggro {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "enderman_aggro", "Endermen attack nearby players without being looked at");
	private static final Option<Double> RANGE = FEATURE.range("range", 8.0, 1.0, 64.0, "Distance in blocks at which endermen notice players");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.005, "Chance (0-1) per tick for an enderman to attack a nearby player");

	public static void tick(EnderMan enderman) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (enderman.getTarget() == null && !enderman.level().isClientSide) {
			double range = RANGE.get();
			double chance = CHANCE.get();

			List<Player> nearbyPlayers = enderman.level().getEntitiesOfClass(
					Player.class,
					enderman.getBoundingBox().inflate(range),
					player -> !player.isSpectator() && !player.isCreative()
			);

			if (!nearbyPlayers.isEmpty() && enderman.getRandom().nextDouble() < chance) {
				Player targetPlayer = nearbyPlayers.get(enderman.getRandom().nextInt(nearbyPlayers.size()));
				enderman.setTarget(targetPlayer);
			}
		}
	}
}
