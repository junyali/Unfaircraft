package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.EnderDragonBuff;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnderDragon.class)
public abstract class EnderDragonMixin {
	@Unique
	private boolean unfaircraft$extraStep = false;

	@Inject(
			method = "aiStep",
			at = @At("HEAD")
	)
	private void unfaircraft$aiStepHead(CallbackInfo ci) {
		if (!unfaircraft$extraStep) {
			EnderDragonBuff.tick((EnderDragon) (Object) this);
		}
	}

	@Inject(
			method = "aiStep",
			at = @At("TAIL")
	)
	private void unfaircraft$aiStepTail(CallbackInfo ci) {
		if (unfaircraft$extraStep) {
			return;
		}

		EnderDragon self = (EnderDragon) (Object) this;
		unfaircraft$extraStep = true;
		for (int i = EnderDragonBuff.extraSteps(self); i > 0; i--) {
			self.aiStep();
		}
		unfaircraft$extraStep = false;
	}
}
