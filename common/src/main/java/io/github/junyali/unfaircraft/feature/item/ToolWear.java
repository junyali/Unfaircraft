package io.github.junyali.unfaircraft.feature.item;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;

public final class ToolWear {
	public static int modifyDamage(ItemStack stack, int amount) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.ITEM_DURABILITY.enabled)) {
			return amount;
		}

		if (stack.getItem() instanceof TieredItem) {
			if (Math.random() < UnfaircraftConfig.ITEM_DURABILITY.lossChance.get().floatValue()) {
				// more maths owo
				int durabilityLoss = UnfaircraftConfig.ITEM_DURABILITY.damageMin.get() + (int) (Math.random() * (UnfaircraftConfig.ITEM_DURABILITY.damageMax.get() - UnfaircraftConfig.ITEM_DURABILITY.damageMin.get() + 1));

				return amount + durabilityLoss;
			}
		}
		return amount;
	}
}
