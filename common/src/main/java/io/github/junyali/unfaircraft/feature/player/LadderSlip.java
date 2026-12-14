package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class LadderSlip {
	public static void tick(Player self) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PLAYER.enabled)) {
			return;
		}

		if (self.level().isClientSide()) {
			return;
		}

		if (!self.onClimbable()) {
			return;
		}

		if (self.getRandom().nextFloat() < UnfaircraftConfig.PLAYER.ladderSlipChance.get().floatValue()) {
			Vec3 current = self.getDeltaMovement();
			self.setDeltaMovement(current.x, -3.0, current.z);
			self.hurtMarked = true;
		}
	}
}
