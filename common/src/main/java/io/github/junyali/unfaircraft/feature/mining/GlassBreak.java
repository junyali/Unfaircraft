package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import io.github.junyali.unfaircraft.tag.UnfaircraftTags;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class GlassBreak {
	public static void onStepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.GLASS.enabled)) {
			return;
		}

		if (level.isClientSide()) {
			return;
		}

		if (!state.is(UnfaircraftTags.GLASS_BLOCKS) && !state.is(UnfaircraftTags.GLASS_PANES)) {
			return;
		}

		if (!(entity instanceof LivingEntity livingEntity)) {
			return;
		}

		boolean isSprinting = livingEntity.isSprinting();
		boolean isLanding = livingEntity.fallDistance > 0.5f;

		if (isSprinting || isLanding) {
			if (level.random.nextFloat() < UnfaircraftConfig.GLASS.breakChance.get().floatValue()) {
				level.destroyBlock(pos, false);
				level.playSound(
						null,
						pos,
						SoundEvents.GLASS_BREAK,
						SoundSource.BLOCKS,
						1.0f,
						1.0f
				);
			}
		}
	}
}
