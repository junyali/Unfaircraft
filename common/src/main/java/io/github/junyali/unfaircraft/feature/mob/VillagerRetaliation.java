package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;

public final class VillagerRetaliation {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "villager_retaliation", "Villagers fight back and hold grudges");

	public static void addAttributes(AttributeSupplier.Builder builder) {
		builder.add(Attributes.ATTACK_DAMAGE, 2.0f);
	}

	public static void onHurt(LivingEntity self, DamageSource source) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!(self instanceof Villager villager)) {
			return;
		}

		if (source.getEntity() instanceof Player player) {
			villager.setTarget(player);
		}
	}

	public static boolean tick(Villager villager, boolean goalsRegistered) {
		if (!FEATURE.enabled()) {
			return goalsRegistered;
		}

		if (!goalsRegistered) {
			villager.targetSelector.addGoal(1, new HurtByTargetGoal(villager));
			villager.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(villager, Player.class, 10, true, false,
					entity -> {
						if (!(entity instanceof Player player)) {
							return false;
						}
						return villager.getPlayerReputation(player) <= -15;
					}));
			villager.goalSelector.addGoal(1, new MeleeAttackGoal(villager, 1.0D, false));
			goalsRegistered = true;
		}

		if (villager.getTarget() == null) {
			Player nearestPlayer = villager.level().getNearestPlayer(villager, 16.0D);
			if (nearestPlayer != null && villager.getPlayerReputation(nearestPlayer) <= -15) {
				villager.setTarget(nearestPlayer);
			}
		}

		return goalsRegistered;
	}
}
