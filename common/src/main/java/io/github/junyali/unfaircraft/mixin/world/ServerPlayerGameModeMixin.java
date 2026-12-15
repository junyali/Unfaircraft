package io.github.junyali.unfaircraft.mixin.world;

import io.github.junyali.unfaircraft.feature.mining.BreakFail;
import io.github.junyali.unfaircraft.feature.mining.CaveIn;
import io.github.junyali.unfaircraft.feature.mining.MimicOre;
import io.github.junyali.unfaircraft.feature.mining.VeinCollapse;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerGameMode.class)
public abstract class ServerPlayerGameModeMixin {
	@Shadow
	protected ServerLevel level;

	@Final
	@Shadow
	protected ServerPlayer player;

	@Unique
	private BlockState unfaircraft$destroyedState;

	@Inject(
			method = "destroyBlock",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$destroyBlockHead(BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
		unfaircraft$destroyedState = level.getBlockState(blockPos);

		if (BreakFail.onDestroyBlock(level)) {
			cir.setReturnValue(false);
		}
	}

	@Inject(
			method = "destroyBlock",
			at = @At("RETURN")
	)
	private void unfaircraft$destroyBlockReturn(BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValue()) {
			return;
		}

		CaveIn.onBlockDestroyed(level, blockPos);
		MimicOre.onBlockDestroyed(level, blockPos, unfaircraft$destroyedState);
		VeinCollapse.onBlockDestroyed(level, player, blockPos, unfaircraft$destroyedState);
	}
}
