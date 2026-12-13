package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;

public final class DaylightSpawns {
	public static boolean forceSpawn(Mob self) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB.allowHostileDaylightSpawn)) {
			return false;
		}

		if (!(self instanceof Monster)) {
			return false;
		}

		return self.getRandom().nextFloat() < UnfaircraftConfig.MOB.hostileDaylightSpawnChance.get().floatValue();
	}
}
