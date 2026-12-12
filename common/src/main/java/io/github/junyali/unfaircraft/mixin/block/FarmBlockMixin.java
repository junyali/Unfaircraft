package io.github.junyali.unfaircraft.mixin.block;

import io.github.junyali.unfaircraft.feature.world.FarmlandRevert;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FarmBlock.class)
public abstract class FarmBlockMixin {
	@Inject(
			method = "randomTick",
			at = @At("HEAD")
	)
	private void unfaircraft$randomTick(BlockState blockState, ServerLevel level, BlockPos blockPos, RandomSource random, CallbackInfo ci) {
		FarmlandRevert.onRandomTick(level, blockPos, random);
	}
}
