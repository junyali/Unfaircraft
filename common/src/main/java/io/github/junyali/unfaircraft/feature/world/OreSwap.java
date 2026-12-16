package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

public final class OreSwap {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "ore_swap", "Ores may generate as something less valuable");
	private static final Option<Double> DEFAULT_CHANCE = FEATURE.chance("default_chance", 0.3, "Chance (0-1) per ore block to be swapped, for ores not listed here");
	private static final Option<Double> GOLD_CHANCE = FEATURE.chance("gold_chance", 0.4, "Chance (0-1) per gold ore block to be swapped");
	private static final Option<Double> EMERALD_CHANCE = FEATURE.chance("emerald_chance", 0.5, "Chance (0-1) per emerald ore block to be swapped");
	private static final Option<Double> DIAMOND_CHANCE = FEATURE.chance("diamond_chance", 0.6, "Chance (0-1) per diamond ore block to be swapped");
	private static final Option<Double> ANCIENT_DEBRIS_CHANCE = FEATURE.chance("ancient_debris_chance", 0.5, "Chance (0-1) per ancient debris block to be swapped");

	private static Block getReplacement(Block block) {
		if (block == Blocks.DIAMOND_ORE) return Blocks.COAL_ORE;
		if (block == Blocks.DEEPSLATE_DIAMOND_ORE) return Blocks.DEEPSLATE_COAL_ORE;

		if (block == Blocks.IRON_ORE) return Blocks.COAL_ORE;
		if (block == Blocks.DEEPSLATE_IRON_ORE) return Blocks.DEEPSLATE_COAL_ORE;

		if (block == Blocks.GOLD_ORE) return Blocks.COAL_ORE;
		if (block == Blocks.DEEPSLATE_GOLD_ORE) return Blocks.DEEPSLATE_COAL_ORE;

		if (block == Blocks.COPPER_ORE) return Blocks.COAL_ORE;
		if (block == Blocks.DEEPSLATE_COPPER_ORE) return Blocks.DEEPSLATE_COAL_ORE;

		if (block == Blocks.REDSTONE_ORE) return Blocks.COAL_ORE;
		if (block == Blocks.DEEPSLATE_REDSTONE_ORE) return Blocks.DEEPSLATE_COAL_ORE;

		if (block == Blocks.LAPIS_ORE) return Blocks.COAL_ORE;
		if (block == Blocks.DEEPSLATE_LAPIS_ORE) return Blocks.DEEPSLATE_COAL_ORE;

		if (block == Blocks.EMERALD_ORE) return Blocks.COAL_ORE;
		if (block == Blocks.DEEPSLATE_EMERALD_ORE) return Blocks.DEEPSLATE_COAL_ORE;

		if (block == Blocks.ANCIENT_DEBRIS) return Blocks.MAGMA_BLOCK;

		return null;
	}

	private static float getReplacementChance(Block block) {
		if (block == Blocks.ANCIENT_DEBRIS) {
			return ANCIENT_DEBRIS_CHANCE.get().floatValue();
		}
		else if (block == Blocks.DIAMOND_ORE || block == Blocks.DEEPSLATE_DIAMOND_ORE) {
			return DIAMOND_CHANCE.get().floatValue();
		}
		else if (block== Blocks.EMERALD_ORE || block == Blocks.DEEPSLATE_EMERALD_ORE) {
			return EMERALD_CHANCE.get().floatValue();
		}
		else if (block == Blocks.GOLD_ORE || block == Blocks.DEEPSLATE_GOLD_ORE) {
			return GOLD_CHANCE.get().floatValue();
		}
		else {
			return DEFAULT_CHANCE.get().floatValue();
		}
	}

	public static void onPlace(FeaturePlaceContext<OreConfiguration> context) {
		if (!FEATURE.enabled()) {
			return;
		}

		BlockPos origin = context.origin();
		WorldGenLevel level = context.level();
		RandomSource random = context.random();

		int searchRadius = 4;
		for (int x = -searchRadius; x <= searchRadius; x++) {
			for (int y = -searchRadius; y <= searchRadius; y++) {
				for (int z = -searchRadius; z <= searchRadius; z++) {
					BlockPos blockPos = origin.offset(x, y, z);
					BlockState blockState = level.getBlockState(blockPos);
					Block block = blockState.getBlock();

					Block replacement = getReplacement(block);
					if (replacement != null) {
						float replacementChance = getReplacementChance(block);

						if (random.nextFloat() < replacementChance) {
							level.setBlock(blockPos, replacement.defaultBlockState(), 2);
						}
					}
				}
			}
		}
	}
}
