package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ArmourFail {
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "armour_fail", "Armour may fail to protect");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.15, "Chance (0-1) per armour piece for it to fail when the player is hit");

	public static float modifyDamage(LivingEntity entity, float damage) {
		if (!FEATURE.enabled()) {
			return damage;
		}

		if (!(entity instanceof Player player)) {
			return damage;
		}

		for (EquipmentSlot slot : new EquipmentSlot[]{
				EquipmentSlot.HEAD,
				EquipmentSlot.CHEST,
				EquipmentSlot.LEGS,
				EquipmentSlot.FEET
		}) {
			ItemStack armorPiece = player.getItemBySlot(slot);
			if (!armorPiece.isEmpty() && entity.level().random.nextFloat() < CHANCE.get().floatValue()) {
				float armorValue = (float) player.getArmorValue();
				if (armorValue > 0) {
					float protectionMultiplier = 1.0f + (armorValue * 0.04f);
					return damage * protectionMultiplier;
				}
			}
		}

		return damage;
	}
}
