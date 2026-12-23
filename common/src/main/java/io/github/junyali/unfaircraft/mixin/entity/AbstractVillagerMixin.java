package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.PriceGouging;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.trading.MerchantOffer;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.IdentityHashMap;
import java.util.Map;

@Mixin(AbstractVillager.class)
public abstract class AbstractVillagerMixin {
	@Unique
	private final Map<MerchantOffer, Integer> unfaircraft$markups = new IdentityHashMap<>();

	@Inject(
			method = "setTradingPlayer",
			at = @At("HEAD")
	)
	private void unfaircraft$setTradingPlayer(@Nullable Player player, CallbackInfo ci) {
		AbstractVillager self = (AbstractVillager) (Object) this;
		if (self.getTradingPlayer() == null && player != null) {
			PriceGouging.onStartTrading(self, unfaircraft$markups);
		} else {
			PriceGouging.onStopTrading(unfaircraft$markups);
		}
	}
}
