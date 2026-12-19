package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.SkeletonBuff;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(AbstractSkeleton.class)
public abstract class AbstractSkeletonMixin {
	@ModifyArg(
			method = "performRangedAttack",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/projectile/AbstractArrow;shoot(DDDFF)V"
			),
			index = 4
	)
	private float unfaircraft$modifyInaccuracy(float inaccuracy) {
		return SkeletonBuff.modifyInaccuracy(inaccuracy);
	}

	@ModifyArg(
			method = "reassessWeaponGoal",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/ai/goal/RangedBowAttackGoal;setMinAttackInterval(I)V"
			)
	)
	private int unfaircraft$modifyAttackInterval(int attackInterval) {
		return SkeletonBuff.modifyAttackInterval(attackInterval);
	}
}
