package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.phys.Vec3;

public final class MinecartTrouble {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "minecart_trouble", "Minecarts are slow and may stop or reverse");
	private static final Option<Double> SLOWDOWN_FACTOR = FEATURE.range("slowdown_factor", 0.5, 0.0, 1.0, "Multiplier for minecart speed, lower = slower");
	private static final Option<Double> STOP_CHANCE = FEATURE.chance("stop_chance", 0.05, "Chance (0-1) per tick for a minecart to stop");
	private static final Option<Double> REVERSE_CHANCE = FEATURE.chance("reverse_chance", 0.01, "Chance (0-1) per tick for a minecart to reverse");

	public static Vec3 modifyVelocity(Vec3 velocity) {
		if (!FEATURE.enabled()) {
			return velocity;
		}

		double slowdownFactor = SLOWDOWN_FACTOR.get();
		return velocity.multiply(slowdownFactor, 1.0, slowdownFactor);
	}

	public static void tick(AbstractMinecart minecart) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (minecart.level().isClientSide) {
			return;
		}

		RandomSource random = minecart.level().random;
		if (random.nextFloat() < STOP_CHANCE.get().floatValue()) {
			minecart.setDeltaMovement(0, minecart.getDeltaMovement().y, 0);
		}

		if (random.nextFloat() < REVERSE_CHANCE.get().floatValue()) {
			Vec3 motion = minecart.getDeltaMovement();
			minecart.setDeltaMovement(motion.multiply(-1.0, 1.0, -1.0));
		}
	}
}
