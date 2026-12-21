package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;

public final class AlwaysAngry {
	public static final UnfairFeature FEATURE = UnfairFeature.disabledByDefault("mob", "always_angry", "Neutral mobs are always angry at players");

	public static boolean isAngryAt(NeutralMob mob, LivingEntity target) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (mob instanceof TamableAnimal tamableAnimal && tamableAnimal.isTame()) {
			return false;
		}

		return target instanceof Player;
	}
}
