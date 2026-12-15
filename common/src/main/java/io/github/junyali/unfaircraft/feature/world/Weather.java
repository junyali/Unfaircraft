package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.storage.ServerLevelData;

public final class Weather {
	public static void tick(ServerLevel self) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.WEATHER.enabled)) {
			return;
		}

		if (self.isClientSide()) {
			return;
		}

		ServerLevelData serverLevelData = (ServerLevelData) self.getLevelData();
		RandomSource random = self.getRandom();

		if (serverLevelData.isRaining() && !serverLevelData.isThundering()) {
			if (random.nextFloat() < UnfaircraftConfig.WEATHER.escalateThunderChance.get().floatValue()) {
				serverLevelData.setThunderTime(random.nextIntBetweenInclusive(12000, 24000));
				serverLevelData.setThundering(true);
			}
		}

		if (serverLevelData.isThundering()) {
			int currentThunderTime = serverLevelData.getThunderTime();
			if (currentThunderTime < 1000 && random.nextFloat() < UnfaircraftConfig.WEATHER.remainThunderChance.get().floatValue()) {
				serverLevelData.setThunderTime(random.nextIntBetweenInclusive(6000, 12000));
			}
		}
	}
}
