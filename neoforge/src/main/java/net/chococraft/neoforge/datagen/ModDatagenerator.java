package net.chococraft.neoforge.datagen;

import net.chococraft.Chococraft;
import net.chococraft.common.world.worldgen.ModFeatures;
import net.chococraft.neoforge.common.modifier.AddChocoboModifier;
import net.chococraft.neoforge.datagen.client.ChocoEquipmentAssetProvider;
import net.chococraft.neoforge.datagen.client.ChocoLanguage;
import net.chococraft.neoforge.datagen.client.ChocoModels;
import net.chococraft.neoforge.datagen.client.ChocoSoundProvider;
import net.chococraft.neoforge.datagen.data.ChocoBlockTags;
import net.chococraft.neoforge.datagen.data.ChocoItemTags;
import net.chococraft.neoforge.datagen.data.ChocoLoot;
import net.chococraft.neoforge.datagen.data.ChocoRecipes;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber
public class ModDatagenerator {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.lootTable(
				new LootTableProvider.SubProviderEntry(ChocoLoot.ChocoBlockLoot::new, LootContextParamSets.BLOCK),
				new LootTableProvider.SubProviderEntry(ChocoLoot.ChocoEntityLoot::new, LootContextParamSets.ENTITY)
		);
		event.recipe(ChocoRecipes::new);

		event.add(Registries.FEATURE, ModFeatures::featureBootstrap);
		event.add(Registries.PLACED_FEATURE, ModFeatures::placedBootstrap);
		event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, context -> {
			HolderGetter<Biome> biomeGetter = context.lookup(Registries.BIOME);
			HolderGetter<PlacedFeature> placedGetter = context.lookup(Registries.PLACED_FEATURE);

			context.register(createModifierKey("add_plains_chocobos"), new AddChocoboModifier(
					biomeGetter.getOrThrow(Tags.Biomes.IS_PLAINS))
			);
			context.register(createModifierKey("add_mountain_chocobos"), new AddChocoboModifier(
					biomeGetter.getOrThrow(Tags.Biomes.IS_MOUNTAIN))
			);
			context.register(createModifierKey("add_nether_chocobos"), new AddChocoboModifier(
					biomeGetter.getOrThrow(Tags.Biomes.IS_NETHER))
			);

			context.register(createModifierKey("add_gysahl_green"), new BiomeModifiers.AddFeaturesBiomeModifier(
					biomeGetter.getOrThrow(Tags.Biomes.IS_OVERWORLD),
					HolderSet.direct(placedGetter.getOrThrow(ModFeatures.PLACED_PATCH_GYSAHL_GREEN)),
					GenerationStep.Decoration.VEGETAL_DECORATION
			));
		});
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(ChocoBlockTags::new);
		event.createProvider(ChocoItemTags::new);

//		generator.addProvider(true, new PatchouliProvider(packOutput, lookupProvider));

		event.createProvider(ChocoEquipmentAssetProvider::new);
		event.createProvider(ChocoLanguage::new);
		event.createProvider(ChocoModels::new);
		event.createProvider(ChocoSoundProvider::new);
	}

	public static ResourceKey<BiomeModifier> createModifierKey(String name) {
		return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Chococraft.modLoc(name));
	}
}