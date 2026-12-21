package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhaseManager;
import net.minecraft.world.entity.player.Player;

public final class EnderDragonBuff {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "ender_dragon_buff", "The ender dragon is tougher, faster and more aggressive");
	private static final Option<Double> HEALTH_MULTIPLIER = FEATURE.range("health_multiplier", 2.0, 1.0, 100.0, "Multiplier for the dragon's health");
	private static final Option<Double> SPEED_MULTIPLIER = FEATURE.range("speed_multiplier", 1.6, 1.0, 10.0, "Multiplier for how fast the dragon flies and acts while in the air");
	private static final Option<Double> AGGRESSION_CHANCE = FEATURE.chance("aggression_chance", 0.01, "Chance (0-1) per tick for the dragon to switch to an attack");

	private static final ResourceLocation HEALTH_MODIFIER_ID = ResourceLocation.fromNamespaceAndPath(Unfaircraft.MOD_ID, "dragon_health");
	private static final TargetingConditions TARGETING = TargetingConditions.forCombat().ignoreLineOfSight();

	public static void tick(EnderDragon dragon) {
		if (dragon.level().isClientSide || !dragon.isAlive()) {
			return;
		}

		updateHealth(dragon);

		if (!FEATURE.enabled()) {
			return;
		}

		EnderDragonPhaseManager phaseManager = dragon.getPhaseManager();
		EnderDragonPhase<?> phase = phaseManager.getCurrentPhase().getPhase();
		if (phase != EnderDragonPhase.HOLDING_PATTERN && phase != EnderDragonPhase.LANDING_APPROACH) {
			return;
		}

		if (dragon.getRandom().nextFloat() >= AGGRESSION_CHANCE.get().floatValue()) {
			return;
		}

		Player player = dragon.level().getNearestPlayer(TARGETING, dragon, dragon.getX(), dragon.getY(), dragon.getZ());
		if (player == null) {
			return;
		}

		if (phase == EnderDragonPhase.HOLDING_PATTERN) {
			phaseManager.setPhase(EnderDragonPhase.STRAFE_PLAYER);
			phaseManager.getPhase(EnderDragonPhase.STRAFE_PLAYER).setTarget(player);
		} else {
			phaseManager.setPhase(EnderDragonPhase.CHARGING_PLAYER);
			phaseManager.getPhase(EnderDragonPhase.CHARGING_PLAYER).setTarget(player.position());
		}
	}

	public static int extraSteps(EnderDragon dragon) {
		if (!FEATURE.enabled()) {
			return 0;
		}

		if (dragon.level().isClientSide || !dragon.isAlive() || dragon.getPhaseManager().getCurrentPhase().isSitting()) {
			return 0;
		}

		double extra = SPEED_MULTIPLIER.get() - 1.0;
		int steps = (int) extra;
		return dragon.getRandom().nextDouble() < extra - steps ? steps + 1 : steps;
	}

	private static void updateHealth(EnderDragon dragon) {
		AttributeInstance health = dragon.getAttribute(Attributes.MAX_HEALTH);
		if (health == null) {
			return;
		}

		AttributeModifier current = health.getModifier(HEALTH_MODIFIER_ID);
		double amount = FEATURE.enabled() ? HEALTH_MULTIPLIER.get() - 1.0 : 0.0;
		if ((current == null ? 0.0 : current.amount()) == amount) {
			return;
		}

		float healthRatio = dragon.getHealth() / dragon.getMaxHealth();
		health.removeModifier(HEALTH_MODIFIER_ID);
		if (amount > 0.0) {
			health.addPermanentModifier(new AttributeModifier(
					HEALTH_MODIFIER_ID,
					amount,
					AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
			));
		}

		dragon.setHealth(dragon.getMaxHealth() * healthRatio);
	}
}
