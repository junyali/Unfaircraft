package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public final class KnockbackReversal {
	public static void onKnockback(LivingEntity entity, double strength, double x, double z) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.KNOCKBACK.enabled)) {
			return;
		}

		if (entity.getLastHurtByMob() instanceof Player player) {
			if (entity.level().random.nextFloat() < UnfaircraftConfig.KNOCKBACK.chance.get().floatValue()) {
				ItemStack heldItem = player.getMainHandItem();
				Registry<Enchantment> enchantmentRegistry = player.level().registryAccess().registryOrThrow(Registries.ENCHANTMENT);
				Holder<Enchantment> knockback = enchantmentRegistry.getHolderOrThrow(Enchantments.KNOCKBACK);
				ItemEnchantments enchantments = heldItem.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);

				int knockbackLevel = enchantments.getLevel(knockback);

				double knockbackMultiplier = 1.0 + (knockbackLevel * 0.5);
				double modifiedStrength = strength * knockbackMultiplier * UnfaircraftConfig.KNOCKBACK.multiplier.get();

				player.knockback(modifiedStrength, -x, -z);
			}
		}
	}
}
