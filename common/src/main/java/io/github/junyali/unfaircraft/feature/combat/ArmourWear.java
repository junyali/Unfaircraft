package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ArmourWear {
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "armour_wear", "Armour may wear out faster");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.2, "Chance (0-1) per armour piece to take extra durability damage when hit");
	private static final Option<Integer> DAMAGE_MIN = FEATURE.range("damage_min", 2, 1, 100, "Lowest extra durability damage");
	private static final Option<Integer> DAMAGE_MAX = FEATURE.range("damage_max", 5, 1, 100, "Highest extra durability damage");

	public static void onHurtArmour(LivingEntity entity) {
		if (!FEATURE.enabled()) {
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
			if (!armorPiece.isEmpty() && entity.level().random.nextFloat() < CHANCE.get().floatValue()) {
				int extraDamage = DAMAGE_MIN.get() +
						(int) (entity.level().random.nextFloat() * (DAMAGE_MAX.get() -
								DAMAGE_MIN.get() + 1));

				armorPiece.hurtAndBreak(extraDamage, player, slot);
			}
		}
	}
}
