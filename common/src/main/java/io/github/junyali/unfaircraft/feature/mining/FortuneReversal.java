package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class FortuneReversal {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mining", "fortune_reversal", "Fortune may reduce drops");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.2, "Chance (0-1) for Fortune to reduce drops instead");

	@Nullable
	public static List<ItemStack> reduceDrops(ServerLevel level, ItemStack tool, List<ItemStack> drops) {
		if (!FEATURE.enabled()) {
			return null;
		}

		Registry<Enchantment> enchantmentRegistry = level.registryAccess().registryOrThrow(Registries.ENCHANTMENT);
		Holder<Enchantment> fortune = enchantmentRegistry.getHolderOrThrow(Enchantments.SILK_TOUCH);

		ItemEnchantments enchantments = tool.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
		if (enchantments.getLevel(fortune) == 0) {
			return null;
		}

		if (level.getRandom().nextFloat() < CHANCE.get().floatValue()) {
			List<ItemStack> reduced = new ArrayList<>();

			for (ItemStack drop: drops) {
				if (drop.isEmpty()) continue;
				int newCount = Math.max(1, (int) (drop.getCount() * (0.25f + level.getRandom().nextFloat() * 0.25f)));
				ItemStack reducedDrop = drop.copy();
				reducedDrop.setCount(newCount);
				reduced.add(reducedDrop);
			}

			return reduced;
		}

		return null;
	}
}
