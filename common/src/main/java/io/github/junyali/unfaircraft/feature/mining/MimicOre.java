package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import io.github.junyali.unfaircraft.tag.UnfaircraftTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.state.BlockState;

public final class MimicOre {
	public static void onBlockDestroyed(ServerLevel level, BlockPos blockPos, BlockState state) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.BLOCK.enabled)) {
			return;
		}

		if (state == null) {
			return;
		}

		if (!state.is(UnfaircraftTags.ORES)) {
			return;
		}

		if (level.random.nextFloat() < UnfaircraftConfig.BLOCK.mimicSpawnChance.get().floatValue()) {
			Entity mob = EntityType.SILVERFISH.create(level);
			if (mob == null) {
				return;
			}
			mob.moveTo(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5, 0.0f, 0.0f);
			level.addFreshEntity(mob);
		}
	}
}
