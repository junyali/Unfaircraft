package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.player.Player;

public final class AttackExhaustion {
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "attack_exhaustion", "Attacking may drain hunger");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.1, "Chance (0-1) for an attack to cause extra exhaustion");

	public static void onAttack(Player player) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (player.level().isClientSide()) {
			return;
		}

		if (player.level().random.nextFloat() < CHANCE.get().floatValue()) {
			player.causeFoodExhaustion(4.0f);
		}
	}
}
