package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class LadderSlip {
	public static final UnfairFeature FEATURE = UnfairFeature.of("player", "ladder_slip", "Players may slip off ladders");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.1, "Chance (0-1) per tick on a ladder or vine to be thrown downwards");

	public static void tick(Player self) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (self.level().isClientSide()) {
			return;
		}

		if (!self.onClimbable()) {
			return;
		}

		if (self.getRandom().nextFloat() < CHANCE.get().floatValue()) {
			Vec3 current = self.getDeltaMovement();
			self.setDeltaMovement(current.x, -3.0, current.z);
			self.hurtMarked = true;
		}
	}
}
