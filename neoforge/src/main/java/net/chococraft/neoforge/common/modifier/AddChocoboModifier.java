package net.chococraft.neoforge.common.modifier;

import com.mojang.serialization.MapCodec;
import net.chococraft.common.config.ChocoConfig;
import net.chococraft.registry.ModEntities;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryAccess;
import net.minecraft.util.valueproviders.VeryBiasedToBottomInt;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.MobSpawnSettingsBuilder;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo.BiomeInfo.Builder;

public record AddChocoboModifier(HolderSet<Biome> biomes) implements BiomeModifier {
	@Override
	public void modify(RegistryAccess registries, Holder<Biome> biome, Phase phase, Builder builder) {
		if (phase == Phase.ADD && this.biomes.contains(biome)) {
			MobSpawnSettingsBuilder spawns = builder.getMobSpawnSettings();
			spawns.addSpawn(ModEntities.CHOCOBO.get(), ChocoConfig.COMMON.chocoboSpawnWeight.get(),
					VeryBiasedToBottomInt.of(ChocoConfig.COMMON.chocoboPackSizeMin.get(), ChocoConfig.COMMON.chocoboPackSizeMax.get())
			);
		}
	}

	@Override
	public MapCodec<? extends BiomeModifier> codec() {
		return ModModifiers.ADD_CHOCOBO.get();
	}
}
