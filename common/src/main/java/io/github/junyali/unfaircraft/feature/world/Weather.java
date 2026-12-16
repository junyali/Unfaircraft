package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.storage.ServerLevelData;

public final class Weather {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "weather", "Rain turns into thunderstorms that drag on");
	private static final Option<Double> ESCALATE_THUNDER_CHANCE = FEATURE.chance("escalate_thunder_chance", 0.005, "Chance (0-1) per tick for rain to turn into a thunderstorm");
	private static final Option<Double> REMAIN_THUNDER_CHANCE = FEATURE.chance("remain_thunder_chance", 0.3, "Chance (0-1) per tick for a thunderstorm that is about to end to be extended");

	public static void tick(ServerLevel self) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (self.isClientSide()) {
			return;
		}

		ServerLevelData serverLevelData = (ServerLevelData) self.getLevelData();
		RandomSource random = self.getRandom();

		if (serverLevelData.isRaining() && !serverLevelData.isThundering()) {
			if (random.nextFloat() < ESCALATE_THUNDER_CHANCE.get().floatValue()) {
				serverLevelData.setThunderTime(random.nextIntBetweenInclusive(12000, 24000));
				serverLevelData.setThundering(true);
			}
		}

		if (serverLevelData.isThundering()) {
			int currentThunderTime = serverLevelData.getThunderTime();
			if (currentThunderTime < 1000 && random.nextFloat() < REMAIN_THUNDER_CHANCE.get().floatValue()) {
				serverLevelData.setThunderTime(random.nextIntBetweenInclusive(6000, 12000));
			}
		}
	}
}
