package io.github.junyali.unfaircraft.mixin.misc;

import io.github.junyali.unfaircraft.difficulty.UnfaircraftDifficulty;
import io.github.junyali.unfaircraft.difficulty.UnfaircraftDifficultyData;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.progress.ChunkProgressListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftServer.class)
public abstract class MinecraftServerMixin {
	@Inject(
			method = "createLevels",
			at = @At("TAIL")
	)
	private void unfaircraft$createLevels(ChunkProgressListener listener, CallbackInfo ci) {
		UnfaircraftDifficulty.setCurrent(UnfaircraftDifficultyData.load(((MinecraftServer) (Object) this).overworld()));
	}

	@Inject(
			method = "stopServer",
			at = @At("TAIL")
	)
	private void unfaircraft$stopServer(CallbackInfo ci) {
		UnfaircraftDifficulty.setCurrent(UnfaircraftDifficulty.FAIR);
	}
}
