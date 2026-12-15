package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class TotemFail {
	public static boolean onDeathProtection(LivingEntity entity) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.TOTEM.enabled)) {
			return false;
		}

		if (!(entity instanceof Player player)) {
			return false;
		}

		ItemStack totemStack = null;
		for (InteractionHand hand : InteractionHand.values()) {
			ItemStack stack = player.getItemInHand(hand);
			if (stack.is(Items.TOTEM_OF_UNDYING)) {
				totemStack = stack;
				break;
			}
		}

		if (totemStack != null && entity.level().random.nextFloat() < UnfaircraftConfig.TOTEM.failChance.get().floatValue()) {
			totemStack.shrink(1);
			entity.level().playSound(null, entity.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1.0F, 0.5F + entity.level().random.nextFloat() * 0.2F);
			return true;
		}

		return false;
	}
}
