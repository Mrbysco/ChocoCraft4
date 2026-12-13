package net.chococraft.common.world.worldgen;

import net.chococraft.Chococraft;
import net.chococraft.common.blocks.GysahlGreenBlock;
import net.chococraft.registry.ModRegistry;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.OffsetPlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

import java.util.List;

public class ModFeatures {
	protected static final BlockState GYSAHL_GREEN = ModRegistry.GYSAHL_GREEN.get().defaultBlockState().setValue(GysahlGreenBlock.AGE, GysahlGreenBlock.MAX_AGE);

	public static final ResourceKey<Feature> PATCH_GYSAHL_GREEN = createKey("patch_gysahl_green");

	public static ResourceKey<Feature> createKey(String path) {
		return ResourceKey.create(Registries.FEATURE, Chococraft.modLoc(path));
	}

	public static void featureBootstrap(BootstrapContext<Feature> context) {
		context.register(PATCH_GYSAHL_GREEN, new SimpleBlockFeature(BlockStateProvider.of(GYSAHL_GREEN)));
	}

	public static final ResourceKey<PlacedFeature> PLACED_PATCH_GYSAHL_GREEN = createPlacedFeature("patch_gysahl_green");

	public static ResourceKey<PlacedFeature> createPlacedFeature(String path) {
		return ResourceKey.create(Registries.PLACED_FEATURE, Chococraft.modLoc(path));
	}

	public static void placedBootstrap(BootstrapContext<PlacedFeature> context) {
		HolderGetter<Feature> features = context.lookup(Registries.FEATURE);

		PlacementUtils.register(context, PLACED_PATCH_GYSAHL_GREEN, features.getOrThrow(PATCH_GYSAHL_GREEN),
				List.of(
						InSquarePlacement.spread(),
						PlacementUtils.HEIGHTMAP,
						BiomeFilter.biome(),
						CountPlacement.of(64),
						OffsetPlacement.ofTriangle(6, 2),
						BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),
						RarityFilter.onAverageOnceEvery(32)
				)
		);
	}
}
