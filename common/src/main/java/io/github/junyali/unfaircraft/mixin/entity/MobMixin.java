package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public abstract class MobMixin {
	@Unique
	private boolean unfaircraft$attributesInitialised = false;

	@Inject(
			method = "finalizeSpawn",
			at = @At("RETURN")
	)
	private void unfaircraft$finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, SpawnGroupData spawnGroupData, CallbackInfoReturnable<SpawnGroupData> cir) {
		if (level.isClientSide() || (!(level instanceof ServerLevel serverLevel))) {
			return;
		}

		Mob mob = (Mob) (Object) this;
		IronGolemBuff.onSpawn(mob, serverLevel);
		MobSwarm.onSpawn(mob, serverLevel, difficulty, spawnType);
		EnderDragonBuff.onSpawn(mob);
	}

	@Inject(
			method = "checkSpawnRules",
			at = @At("RETURN"),
			cancellable = true
	)
	private void unfaircraft$checkSpawnRules(LevelAccessor level, MobSpawnType reason, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValue() && DaylightSpawns.forceSpawn((Mob) (Object) this)) {
			cir.setReturnValue(true);
		}
	}

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void unfaircraft$tickHead(CallbackInfo ci) {
		if (!unfaircraft$attributesInitialised) {
			unfaircraft$attributesInitialised = true;

			Mob mob = (Mob) (Object) this;
			IronGolemBuff.initialiseAttributes(mob);
			PassiveRetaliation.initialiseAttributes(mob);
		}
	}

	@Inject(
			method = "tick",
			at = @At("TAIL")
	)
	private void unfaircraft$tickTail(CallbackInfo ci) {
		EnderDragonBuff.tick((Mob) (Object) this);
	}

	@Inject(
			method = "registerGoals",
			at = @At("TAIL")
	)
	private void unfaircraft$registerGoals(CallbackInfo ci) {
		Mob mob = (Mob) (Object) this;
		IronGolemBuff.registerGoals(mob);
		PassiveRetaliation.registerGoals(mob);
	}
}
