package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import io.github.junyali.unfaircraft.tag.UnfaircraftTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.state.BlockState;

public final class MimicOre {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mining", "mimic_ore", "Ores may hide silverfish");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.15, "Chance (0-1) for a mined ore to release a silverfish");

	public static void onBlockDestroyed(ServerLevel level, BlockPos blockPos, BlockState state) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (state == null) {
			return;
		}

		if (!state.is(UnfaircraftTags.ORES)) {
			return;
		}

		if (level.random.nextFloat() < CHANCE.get().floatValue()) {
			Entity mob = EntityType.SILVERFISH.create(level);
			if (mob == null) {
				return;
			}
			mob.moveTo(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5, 0.0f, 0.0f);
			level.addFreshEntity(mob);
		}
	}
}
