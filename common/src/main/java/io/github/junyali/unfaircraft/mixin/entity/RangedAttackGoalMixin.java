package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.SkeletonBuff;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RangedAttackGoal.class)
public abstract class RangedAttackGoalMixin {
	@Shadow
	private int attackTime;

	@Final
	@Shadow
	private Mob mob;

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void unfaircraft$tick(CallbackInfo ci) {
		this.attackTime = SkeletonBuff.modifyAttackTime(this.mob, this.attackTime);
	}
}
