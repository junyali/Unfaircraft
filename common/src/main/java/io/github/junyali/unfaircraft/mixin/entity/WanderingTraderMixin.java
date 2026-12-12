package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.TraderScam;
import net.minecraft.world.entity.npc.WanderingTrader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WanderingTrader.class)
public abstract class WanderingTraderMixin {
	@Inject(
			method = "updateTrades",
			at = @At("RETURN")
	)
	private void unfaircraft$updateTrades(CallbackInfo ci) {
		TraderScam.scamTrades((WanderingTrader) (Object) this);
	}
}
