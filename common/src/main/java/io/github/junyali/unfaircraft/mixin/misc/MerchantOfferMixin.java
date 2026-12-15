package io.github.junyali.unfaircraft.mixin.misc;

import io.github.junyali.unfaircraft.feature.mob.PriceGouging;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.MerchantOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MerchantOffer.class)
public abstract class MerchantOfferMixin {
	@Inject(
			method = "getCostA",
			at = @At("RETURN")
	)
	private void unfaircraft$getCostA(CallbackInfoReturnable<ItemStack> cir) {
		PriceGouging.modifyCost(cir.getReturnValue());
	}
}
