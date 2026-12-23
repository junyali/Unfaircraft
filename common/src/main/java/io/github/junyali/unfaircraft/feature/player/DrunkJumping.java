package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

public final class DrunkJumping {
	public static final UnfairFeature FEATURE = UnfairFeature.disabledByDefault("player", "drunk_jumping", "Jump height is random");
	private static final ResourceLocation MODIFIER_ID = ResourceLocation.fromNamespaceAndPath(Unfaircraft.MOD_ID, "drunk_jumping");
	private static final double[] MULTIPLIERS = {1.0, 0.3, 0.8, 1.2, 1.5, 2.0};

	public static void onJump(LivingEntity entity) {
		if (!(entity instanceof Player) || entity.level().isClientSide()) {
			return;
		}

		AttributeInstance jumpStrength = entity.getAttribute(Attributes.JUMP_STRENGTH);
		if (jumpStrength == null) {
			return;
		}

		if (!FEATURE.enabled()) {
			jumpStrength.removeModifier(MODIFIER_ID);
			return;
		}

		double multiplier = MULTIPLIERS[entity.level().random.nextInt(MULTIPLIERS.length)];
		jumpStrength.addOrUpdateTransientModifier(new AttributeModifier(MODIFIER_ID, multiplier - 1.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
	}
}
