package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import io.github.junyali.unfaircraft.tag.UnfaircraftTags;
import net.minecraft.core.Holder;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.biome.Biome;

public final class BiomeHazards {
	public static final UnfairFeature FEATURE = UnfairFeature.of("player", "biome_hazards", "Deserts and badlands cause hunger, snowy biomes slowness and jungles poison");

	private static final int CHECK_INTERVAL = 100;

	public static void tick(Player self) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (self.level().isClientSide()) {
			return;
		}

		if (self.level().getGameTime() % CHECK_INTERVAL != 0) {
			return;
		}

		Holder<Biome> biomeHolder = self.level().getBiome(self.blockPosition());

		if (biomeHolder.is(UnfaircraftTags.IS_DESERT) || biomeHolder.is(BiomeTags.IS_BADLANDS)) {
			self.addEffect(new MobEffectInstance(MobEffects.HUNGER, 120, 1, false, true));
		}

		if (biomeHolder.is(UnfaircraftTags.IS_SNOWY)) {
			self.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 1, false, true));
		}

		if (biomeHolder.is(BiomeTags.IS_JUNGLE)) {
			self.addEffect(new MobEffectInstance(MobEffects.POISON, 10, 0, false, true));
		}
	}
}
