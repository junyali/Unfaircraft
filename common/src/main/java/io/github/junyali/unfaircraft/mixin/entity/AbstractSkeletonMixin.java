package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.SkeletonBuff;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(AbstractSkeleton.class)
public class AbstractSkeletonMixin {
	@ModifyVariable(
			method = "performRangedAttack",
			at = @At("STORE"),
			ordinal = 0
	)
	private double improveAccuracyX(double inaccuracy) {
		return SkeletonBuff.modifyInaccuracy(inaccuracy);
	}

	@ModifyVariable(
			method = "performRangedAttack",
			at = @At("STORE"),
			ordinal = 1
	)
	private double improveAccuracyZ(double inaccuracy) {
		return SkeletonBuff.modifyInaccuracy(inaccuracy);
	}

	@ModifyVariable(
			method = "performRangedAttack",
			at = @At("STORE"),
			ordinal = 2
	)
	private double improveAccuracyY(double inaccuracy) {
			return SkeletonBuff.modifyInaccuracy(inaccuracy);
	}
}
