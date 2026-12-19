package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.DaylightSpawns;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Monster.class)
public abstract class MonsterMixin {
	@Inject(
			method = "isDarkEnoughToSpawn",
			at = @At("RETURN"),
			cancellable = true
	)
	private static void unfaircraft$isDarkEnoughToSpawn(ServerLevelAccessor levelAccessor, BlockPos blockPos, RandomSource random, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValue() && DaylightSpawns.forceSpawn(levelAccessor, blockPos, random)) {
			cir.setReturnValue(true);
		}
	}
}
