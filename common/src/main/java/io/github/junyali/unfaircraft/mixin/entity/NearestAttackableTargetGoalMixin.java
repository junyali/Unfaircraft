package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.MobDetection;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NearestAttackableTargetGoal.class)
public abstract class NearestAttackableTargetGoalMixin<T extends LivingEntity> extends TargetGoal {
	@Final
	@Shadow
	protected Class<T> targetType;

	@Shadow
	@Nullable
	protected TargetingConditions targetConditions;

	private NearestAttackableTargetGoalMixin(Mob mob, boolean mustSee) {
		super(mob, mustSee);
	}

	@Inject(
			method = "findTarget",
			at = @At("HEAD")
	)
	private void unfaircraft$findTarget(CallbackInfo ci) {
		MobDetection.onFindTarget(this.targetType, this.targetConditions, this.getFollowDistance());
	}
}
