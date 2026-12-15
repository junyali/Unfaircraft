package io.github.junyali.unfaircraft.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public final class UnfaircraftTags {
	public static final TagKey<Block> GLASS_BLOCKS = block("glass_blocks");
	public static final TagKey<Block> GLASS_PANES = block("glass_panes");
	public static final TagKey<Block> ORES = block("ores");

	public static final TagKey<Biome> IS_DESERT = biome("is_desert");
	public static final TagKey<Biome> IS_SNOWY = biome("is_snowy");

	private static TagKey<Block> block(String path) {
		return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", path));
	}

	private static TagKey<Biome> biome(String path) {
		return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("c", path));
	}
}
