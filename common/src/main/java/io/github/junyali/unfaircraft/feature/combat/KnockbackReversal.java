package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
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
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "knockback_reversal", "Hitting a mob may knock the player back instead");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.1, "Chance (0-1) for the player to be knocked back when hitting a mob");
	private static final Option<Double> MULTIPLIER = FEATURE.range("multiplier", 1.5, 1.0, 100.0, "Multiplier for the knockback applied to the player");

	public static void onKnockback(LivingEntity entity, double strength, double x, double z) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (entity.getLastHurtByMob() instanceof Player player) {
			if (entity.level().random.nextFloat() < CHANCE.get().floatValue()) {
				ItemStack heldItem = player.getMainHandItem();
				Registry<Enchantment> enchantmentRegistry = player.level().registryAccess().registryOrThrow(Registries.ENCHANTMENT);
				Holder<Enchantment> knockback = enchantmentRegistry.getHolderOrThrow(Enchantments.KNOCKBACK);
				ItemEnchantments enchantments = heldItem.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);

				int knockbackLevel = enchantments.getLevel(knockback);

				double knockbackMultiplier = 1.0 + (knockbackLevel * 0.5);
				double modifiedStrength = strength * knockbackMultiplier * MULTIPLIER.get();

				player.knockback(modifiedStrength, -x, -z);
				player.hurtMarked = true;
			}
		}
	}
}
