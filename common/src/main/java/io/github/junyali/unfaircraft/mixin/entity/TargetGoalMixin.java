package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.MobDetection;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TargetGoal.class)
public abstract class TargetGoalMixin {
	@Final
	@Shadow
	protected Mob mob;

	@Shadow
	@Nullable
	protected LivingEntity targetMob;

	@ModifyVariable(
			method = "canContinueToUse",
			at = @At("STORE"),
			ordinal = 0
	)
	private double unfaircraft$modifyFollowDistance(double followDistance) {
		LivingEntity target = this.mob.getTarget();
		return MobDetection.modifyFollowDistance(target != null ? target : this.targetMob, followDistance);
	}
}
