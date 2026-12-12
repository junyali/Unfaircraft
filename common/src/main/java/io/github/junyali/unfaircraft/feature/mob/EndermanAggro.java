package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public final class EndermanAggro {
	public static void tick(EnderMan enderman) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.ENDERMAN.enabled)) {
			return;
		}

		if (enderman.getTarget() == null && !enderman.level().isClientSide) {
			double range = UnfaircraftConfig.ENDERMAN.proximityAggroRange.get();
			double chance = UnfaircraftConfig.ENDERMAN.proximityAggroChance.get();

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
