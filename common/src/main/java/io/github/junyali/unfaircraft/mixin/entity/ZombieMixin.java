package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.BabyZombie;
import io.github.junyali.unfaircraft.feature.mob.ZombieReinforcements;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.monster.Zombie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Zombie.class)
public abstract class ZombieMixin {
	@Inject(
			method = "setBaby",
			at = @At("TAIL")
	)
	private void unfaircraft$setBaby(boolean baby, CallbackInfo ci) {
		BabyZombie.onSetBaby((Zombie) (Object) this, baby);
	}

	@Inject(
			method = "hurt",
			at = @At("HEAD")
	)
	private void unfaircraft$hurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
		ZombieReinforcements.onHurt((Zombie) (Object) this, source);
	}
}
