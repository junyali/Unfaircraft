package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.item.trading.MerchantOffer;

import java.util.Map;

public final class PriceGouging {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "price_gouging", "Villagers and wandering traders charge more");
	private static final Option<Integer> MULTIPLIER = FEATURE.range("multiplier", 2, 1, 64, "Multiplier for the first cost of every trade");

	public static void onStartTrading(AbstractVillager merchant, Map<MerchantOffer, Integer> markups) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (merchant.level().isClientSide()) {
			return;
		}

		int multiplier = MULTIPLIER.get();
		for (MerchantOffer offer : merchant.getOffers()) {
			int markup = offer.getCostA().getCount() * (multiplier - 1);
			offer.addToSpecialPriceDiff(markup);
			markups.put(offer, markup);
		}
	}

	public static void onStopTrading(Map<MerchantOffer, Integer> markups) {
		markups.forEach((offer, markup) -> offer.addToSpecialPriceDiff(-markup));
		markups.clear();
	}
}
