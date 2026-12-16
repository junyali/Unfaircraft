package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;

import java.util.Map;
import java.util.Optional;

public final class TraderScam {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "trader_scam", "Wandering traders may sell junk under fancy names");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.25, "Chance (0-1) per trade to be replaced with a scam");

	private static final Map<Item, String> SCAM_ITEMS = Map.of(
			Items.GRAVEL, "Best Gravel",
			Items.DIRT, "Premium Dirt",
			Items.COBBLESTONE, "Ancient Stone",
			Items.ROTTEN_FLESH, "Exotic Meat",
			Items.SAND, "Golden Sand",
			Items.POISONOUS_POTATO, "Rare Delicacy",
			Items.DEAD_BUSH, "Magical Herb"
	);

	public static void scamTrades(WanderingTrader self) {
		if (!FEATURE.enabled()) {
			return;
		}

		MerchantOffers offers = self.getOffers();

		if (offers.isEmpty()) {
			return;
		}

		RandomSource random = self.getRandom();
		MerchantOffers modifiedOffers = new MerchantOffers();

		Item[] scamItems = SCAM_ITEMS.keySet().toArray(new Item[0]);
		float scamChance = CHANCE.get().floatValue();

		for (MerchantOffer original : offers) {
			if (random.nextFloat() < scamChance) {
				ItemCost costA = original.getItemCostA();
				Optional<ItemCost> costB = original.getItemCostB();

				Item scamItem = scamItems[random.nextInt(scamItems.length)];
				String fakeName = SCAM_ITEMS.get(scamItem);

				ItemStack scamResult = new ItemStack(scamItem, original.getResult().getCount());
				scamResult.set(DataComponents.CUSTOM_NAME, Component.literal(fakeName));
				scamResult.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
				modifiedOffers.add(new MerchantOffer(
						costA,
						costB,
						scamResult,
						original.getUses(),
						original.getMaxUses(),
						original.getXp(),
						original.getPriceMultiplier(),
						original.getDemand()
				));
			} else {
				modifiedOffers.add(original);
			}
		}

		offers.clear();
		offers.addAll(modifiedOffers);
	}
}
