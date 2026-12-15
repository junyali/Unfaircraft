package io.github.junyali.unfaircraft.mixin.block;

import io.github.junyali.unfaircraft.feature.world.SaplingDeath;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SaplingBlock.class)
public abstract class SaplingBlockMixin {
	@Inject(
			method = "randomTick",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$randomTick(BlockState blockState, ServerLevel level, BlockPos blockPos, RandomSource random, CallbackInfo ci) {
		if (SaplingDeath.onRandomTick(level, blockPos, random)) {
			ci.cancel();
		}
	}
}
