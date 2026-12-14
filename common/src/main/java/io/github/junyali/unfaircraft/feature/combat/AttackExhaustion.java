package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.player.Player;

public final class AttackExhaustion {
	public static void onAttack(Player player) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PLAYER.enabled)) {
			return;
		}

		if (player.level().random.nextFloat() < UnfaircraftConfig.PLAYER.attackExhaustionChance.get().floatValue()) {
			player.causeFoodExhaustion(4.0f);
		}
	}
}
