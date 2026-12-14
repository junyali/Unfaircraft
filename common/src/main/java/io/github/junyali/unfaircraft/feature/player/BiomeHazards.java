package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

public final class BiomeHazards {
	private static final int CHECK_INTERVAL = 100;

	public static void tick(Player self) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PLAYER.enabled) || !UnfaircraftConfig.PLAYER.enableBiomeHazards.get()) {
			return;
		}

		if (self.level().isClientSide()) {
			return;
		}

		if (self.level().getGameTime() % CHECK_INTERVAL != 0) {
			return;
		}

		Holder<Biome> biomeHolder = self.level().getBiome(self.blockPosition());

		if (biomeHolder.is(Biomes.DESERT) || biomeHolder.is(Biomes.BADLANDS)) {
			self.addEffect(new MobEffectInstance(MobEffects.HUNGER, 120, 1, false, true));
		}

		if (biomeHolder.is(Biomes.SNOWY_PLAINS) || biomeHolder.is(Biomes.SNOWY_BEACH) || biomeHolder.is(Biomes.SNOWY_SLOPES) || biomeHolder.is(Biomes.SNOWY_TAIGA)) {
			self.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 1, false, true));
		}

		if (biomeHolder.is(Biomes.JUNGLE) || biomeHolder.is(Biomes.BAMBOO_JUNGLE) || biomeHolder.is(Biomes.SPARSE_JUNGLE)) {
			self.addEffect(new MobEffectInstance(MobEffects.POISON, 10, 0, false, true));
		}
	}
}
