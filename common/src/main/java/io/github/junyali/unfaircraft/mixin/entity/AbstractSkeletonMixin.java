package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.SkeletonBuff;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(AbstractSkeleton.class)
public abstract class AbstractSkeletonMixin {
	@ModifyVariable(
			method = "performRangedAttack",
			at = @At("STORE"),
			ordinal = 0
	)
	private double unfaircraft$improveInaccuracyX(double inaccuracy) {
		return SkeletonBuff.modifyInaccuracy(inaccuracy);
	}

	@ModifyVariable(
			method = "performRangedAttack",
			at = @At("STORE"),
			ordinal = 1
	)
	private double unfaircraft$improveInaccuracyZ(double inaccuracy) {
		return SkeletonBuff.modifyInaccuracy(inaccuracy);
	}

	@ModifyVariable(
			method = "performRangedAttack",
			at = @At("STORE"),
			ordinal = 2
	)
	private double unfaircraft$improveInaccuracyY(double inaccuracy) {
		return SkeletonBuff.modifyInaccuracy(inaccuracy);
	}
}
