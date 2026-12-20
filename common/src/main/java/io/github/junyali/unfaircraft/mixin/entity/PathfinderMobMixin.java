package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.DaylightSpawns;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PathfinderMob.class)
public abstract class PathfinderMobMixin {
	@SuppressWarnings("ConstantValue")
	@Inject(
			method = "checkSpawnRules",
			at = @At("RETURN"),
			cancellable = true
	)
	private void unfaircraft$checkSpawnRules(LevelAccessor level, MobSpawnType spawnType, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValue() && DaylightSpawns.ignoresBrightness((PathfinderMob) (Object) this)) {
			cir.setReturnValue(true);
		}
	}
}
