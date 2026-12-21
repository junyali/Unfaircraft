package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public final class MobDetection {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "mob_detection", "Mobs notice players from further away");
	private static final Option<Double> RANGE_MULTIPLIER = FEATURE.range("range_multiplier", 2.0, 1.0, 64.0, "Multiplier for the range at which mobs notice and keep chasing players");

	public static void onFindTarget(Class<?> targetType, TargetingConditions conditions, double followDistance) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (targetType != Player.class && targetType != ServerPlayer.class) {
			return;
		}

		conditions.range(followDistance * RANGE_MULTIPLIER.get());
	}

	public static double modifyFollowDistance(@Nullable LivingEntity target, double followDistance) {
		if (!FEATURE.enabled()) {
			return followDistance;
		}

		if (!(target instanceof Player)) {
			return followDistance;
		}

		return followDistance * RANGE_MULTIPLIER.get();
	}
}
