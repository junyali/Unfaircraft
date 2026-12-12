package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.VillagerRetaliation;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.npc.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Villager.class)
public abstract class VillagerMixin {
	@Unique
	private boolean unfaircraft$goalsRegistered = false;

	@Inject(
			method = "createAttributes",
			at = @At("RETURN")
	)
	private static void unfaircraft$createAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
		VillagerRetaliation.addAttributes(cir.getReturnValue());
	}

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void unfaircraft$tick(CallbackInfo ci) {
		unfaircraft$goalsRegistered = VillagerRetaliation.tick((Villager) (Object) this, unfaircraft$goalsRegistered);
	}
}
