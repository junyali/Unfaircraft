package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class SilkTouchFail {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mining", "silk_touch_fail", "Silk Touch may fail");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.2, "Chance (0-1) for Silk Touch to be ignored");

	@Nullable
	public static List<ItemStack> dropsWithoutSilkTouch(BlockState state, ServerLevel level, BlockPos pos, BlockEntity blockEntity, Entity entity, ItemStack tool) {
		if (!FEATURE.enabled()) {
			return null;
		}

		Registry<Enchantment> enchantmentRegistry = level.registryAccess().registryOrThrow(Registries.ENCHANTMENT);
		Holder<Enchantment> silkTouch = enchantmentRegistry.getHolderOrThrow(Enchantments.SILK_TOUCH);

		ItemEnchantments enchantments = tool.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
		if (enchantments.getLevel(silkTouch) == 0) {
			return null;
		}

		if (level.getRandom().nextFloat() < CHANCE.get().floatValue()) {
			ItemStack stripped = tool.copy();
			stripped.remove(DataComponents.ENCHANTMENTS);
			return Block.getDrops(state, level, pos, blockEntity, entity, stripped);
		}

		return null;
	}
}
