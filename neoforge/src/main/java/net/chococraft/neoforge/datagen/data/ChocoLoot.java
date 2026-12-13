package net.chococraft.neoforge.datagen.data;

import net.chococraft.common.blocks.GysahlGreenBlock;
import net.chococraft.registry.ModEntities;
import net.chococraft.registry.ModRegistry;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SmeltItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Set;
import java.util.stream.Stream;

public class ChocoLoot {

	public static class ChocoBlockLoot extends BlockLootSubProvider {

		public ChocoBlockLoot(Context context) {
			super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
		}

		@Override
		protected void generate() {
			this.dropSelf(ModRegistry.STRAW.get());

			LootItemCondition.Builder condition = MatchBlock.blockMatches(
					this.blocks, ModRegistry.GYSAHL_GREEN.get(),
					StatePropertiesPredicate.Builder.properties().hasProperty(GysahlGreenBlock.AGE, GysahlGreenBlock.MAX_AGE)
			);
			this.add(ModRegistry.GYSAHL_GREEN.get(), applyExplosionDecay(ModRegistry.GYSAHL_GREEN.get(), LootTable.lootTable().withPool(LootPool.lootPool()
							.add(LootItem.lootTableItem(ModRegistry.GYSAHL_GREEN.get()))).withPool(LootPool.lootPool().when(condition)
							.add(LootItem.lootTableItem(ModRegistry.GYSAHL_GREEN_ITEM.get())
									.apply(ApplyBonusCount.addBonusBinomialDistributionCount(enchantments.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3))))
					.withPool(LootPool.lootPool().when(condition)
							.add(LootItem.lootTableItem(ModRegistry.LOVERLY_GYSAHL_GREEN.get()).when(LootItemRandomChanceCondition.randomChance(0.15F)))
							.add(LootItem.lootTableItem(ModRegistry.GOLD_GYSAHL.get()).when(LootItemRandomChanceCondition.randomChance(0.05F))))
			));
		}

		@Override
		protected Iterable<Block> getKnownBlocks() {
			return ModRegistry.BLOCKS.getEntries().stream()
					.map(e -> e.asHolder().value())
					.toList();
		}
	}

	public static class ChocoEntityLoot extends EntityLootSubProvider {
		public ChocoEntityLoot(Context context) {
			super(FeatureFlags.REGISTRY.allFlags(), context);
		}

		@Override
		public void generate() {
			this.add(ModEntities.CHOCOBO.get(), LootTable.lootTable()
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(ModRegistry.CHOCOBO_FEATHER.get())
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
							)
					)
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(ModRegistry.CHOCOBO_DRUMSTICK_RAW.get())
									.apply(SmeltItemFunction.smelted().when(this.shouldSmeltLoot()))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
							)
					)
			);
		}

		@Override
		protected Stream<Holder.Reference<EntityType<?>>> getKnownEntityTypes() {
			return ModEntities.ENTITY_TYPES.getEntries().stream()
					.map((regOb) -> (Holder.Reference<EntityType<?>>) regOb.asHolder());
		}
	}
}