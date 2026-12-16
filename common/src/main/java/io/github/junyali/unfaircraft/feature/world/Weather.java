package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.storage.ServerLevelData;

public final class Weather {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "weather", "Rain turns into thunderstorms that drag on");
	private static final Option<Double> ESCALATE_THUNDER_CHANCE = FEATURE.chance("escalate_thunder_chance", 0.005, "Chance (0-1) for rain to turn into a thunderstorm when it starts");
	private static final Option<Double> REMAIN_THUNDER_CHANCE = FEATURE.chance("remain_thunder_chance", 0.3, "Chance (0-1) for a thunderstorm that is about to end to be extended");

	public static boolean tick(ServerLevel self, boolean wasRaining) {
		ServerLevelData serverLevelData = (ServerLevelData) self.getLevelData();
		boolean raining = serverLevelData.isRaining();


		if (!FEATURE.enabled()) {
			return raining;
		}

		RandomSource random = self.getRandom();

		if (raining && !wasRaining && !serverLevelData.isThundering()) {
			if (random.nextFloat() < ESCALATE_THUNDER_CHANCE.get().floatValue()) {
				serverLevelData.setThunderTime(random.nextIntBetweenInclusive(12000, 24000));
				serverLevelData.setThundering(true);
			}
		}

		if (serverLevelData.isThundering() && serverLevelData.getThunderTime() == 1) {
			if (random.nextFloat() < REMAIN_THUNDER_CHANCE.get().floatValue()) {
				serverLevelData.setThunderTime(random.nextIntBetweenInclusive(6000, 12000));
			}
		}

		return raining;
	}
}
