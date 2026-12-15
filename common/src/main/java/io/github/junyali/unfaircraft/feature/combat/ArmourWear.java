package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ArmourWear {
	public static void onHurtArmour(LivingEntity entity) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.ARMOUR.enabled)) {
			return;
		}

		if (!(entity instanceof Player player)) {
			return;
		}

		for (EquipmentSlot slot : new EquipmentSlot[]{
				EquipmentSlot.HEAD,
				EquipmentSlot.CHEST,
				EquipmentSlot.LEGS,
				EquipmentSlot.FEET
		}) {
			ItemStack armorPiece = player.getItemBySlot(slot);
			if (!armorPiece.isEmpty() && entity.level().random.nextFloat() < UnfaircraftConfig.ARMOUR.durabilityLossChance.get().floatValue()) {
				int extraDamage = UnfaircraftConfig.ARMOUR.durabilityDamageMin.get() +
						(int) (entity.level().random.nextFloat() * (UnfaircraftConfig.ARMOUR.durabilityDamageMax.get() -
								UnfaircraftConfig.ARMOUR.durabilityDamageMin.get() + 1));

				armorPiece.hurtAndBreak(extraDamage, player, slot);
			}
		}
	}
}
