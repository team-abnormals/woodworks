package com.teamabnormals.woodworks.core.data.server;

import com.google.common.collect.ImmutableList;
import com.teamabnormals.woodworks.core.Woodworks;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.neoforge.common.Tags;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import static com.teamabnormals.woodworks.core.registry.WoodworksBlocks.*;

public class WoodworksLootTableProvider extends LootTableProvider {

	public WoodworksLootTableProvider(PackOutput output, CompletableFuture<Provider> provider) {
		super(output, BuiltInLootTables.all(), ImmutableList.of(new LootTableProvider.SubProviderEntry(WoodworksBlockLoot::new, LootContextParamSets.BLOCK)), provider);
	}

	@Override
	protected void validate(WritableRegistry<LootTable> registry, ValidationContext context, ProblemReporter.Collector collector) {
	}

	private static class WoodworksBlockLoot extends BlockLootSubProvider {
		private static final Set<Item> EXPLOSION_RESISTANT = Set.of();

		protected WoodworksBlockLoot(Provider provider) {
			super(EXPLOSION_RESISTANT, FeatureFlags.REGISTRY.allFlags(), provider);
		}

		@Override
		public void generate() {
			this.dropSelf(SAWMILL.get());

			this.dropSelf(OAK_BOARDS.get());
			this.add(OAK_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(OAK_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_OAK_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(SPRUCE_BOARDS.get());
			this.add(SPRUCE_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(SPRUCE_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_SPRUCE_BOOKSHELF.get());
			this.dropSelf(SPRUCE_LADDER.get());
			this.add(SPRUCE_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(SPRUCE_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_SPRUCE_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(BIRCH_BOARDS.get());
			this.add(BIRCH_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(BIRCH_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_BIRCH_BOOKSHELF.get());
			this.dropSelf(BIRCH_LADDER.get());
			this.add(BIRCH_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(BIRCH_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_BIRCH_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(JUNGLE_BOARDS.get());
			this.add(JUNGLE_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(JUNGLE_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_JUNGLE_BOOKSHELF.get());
			this.dropSelf(JUNGLE_LADDER.get());
			this.add(JUNGLE_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(JUNGLE_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_JUNGLE_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(ACACIA_BOARDS.get());
			this.add(ACACIA_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(ACACIA_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_ACACIA_BOOKSHELF.get());
			this.dropSelf(ACACIA_LADDER.get());
			this.add(ACACIA_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(ACACIA_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_ACACIA_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(DARK_OAK_BOARDS.get());
			this.add(DARK_OAK_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(DARK_OAK_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_DARK_OAK_BOOKSHELF.get());
			this.dropSelf(DARK_OAK_LADDER.get());
			this.add(DARK_OAK_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(DARK_OAK_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_DARK_OAK_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(MANGROVE_BOARDS.get());
			this.add(MANGROVE_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(MANGROVE_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_MANGROVE_BOOKSHELF.get());
			this.dropSelf(MANGROVE_LADDER.get());
			this.add(MANGROVE_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(MANGROVE_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_MANGROVE_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(CHERRY_BOARDS.get());
			this.add(CHERRY_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(CHERRY_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_CHERRY_BOOKSHELF.get());
			this.dropSelf(CHERRY_LADDER.get());
			this.add(CHERRY_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(CHERRY_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_CHERRY_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(PALE_OAK_BOARDS.get());
			this.add(PALE_OAK_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(PALE_OAK_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_PALE_OAK_BOOKSHELF.get());
			this.dropSelf(PALE_OAK_LADDER.get());
			this.add(PALE_OAK_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(PALE_OAK_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_PALE_OAK_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(POPLAR_BOARDS.get());
			this.add(RED_POPLAR_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(ORANGE_POPLAR_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(YELLOW_POPLAR_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(POPLAR_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_POPLAR_BOOKSHELF.get());
			this.dropSelf(POPLAR_LADDER.get());
			this.add(POPLAR_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(POPLAR_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_POPLAR_CHEST.get(), this::createNameableBlockEntityTable);

			this.add(BAMBOO_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_BAMBOO_BOOKSHELF.get());
			this.dropSelf(BAMBOO_LADDER.get());
			this.add(BAMBOO_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(BAMBOO_CLOSET.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_BAMBOO_CLOSET.get(), this::createNameableBlockEntityTable);

			this.dropSelf(CRIMSON_BOARDS.get());
			this.add(CRIMSON_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_CRIMSON_BOOKSHELF.get());
			this.dropSelf(CRIMSON_LADDER.get());
			this.add(CRIMSON_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(CRIMSON_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_CRIMSON_CHEST.get(), this::createNameableBlockEntityTable);

			this.dropSelf(WARPED_BOARDS.get());
			this.add(WARPED_BOOKSHELF.get(), this::createBookshelfDrops);
			this.dropWhenSilkTouch(CHISELED_WARPED_BOOKSHELF.get());
			this.dropSelf(WARPED_LADDER.get());
			this.add(WARPED_BEEHIVE.get(), this::createBeeHiveDrop);
			this.add(WARPED_CHEST.get(), this::createNameableBlockEntityTable);
			this.add(TRAPPED_WARPED_CHEST.get(), this::createNameableBlockEntityTable);

			this.add(AZALEA_LEAF_PILE.get(), this::createLeafPileDrops);
			this.add(FLOWERING_AZALEA_LEAF_PILE.get(), this::createLeafPileDrops);
		}

		protected LootTable.Builder createLeafPileDrops(Block block) {
			return createMultifaceBlockDrops(block, MatchTool.toolMatches(ItemPredicate.Builder.item().of(Tags.Items.TOOLS_SHEAR)));
		}

		protected LootTable.Builder createBookshelfDrops(Block block) {
			return createSingleItemTableWithSilkTouch(block, Items.BOOK, ConstantValue.exactly(3.0F));
		}

		@Override
		public Iterable<Block> getKnownBlocks() {
			return BuiltInRegistries.BLOCK.stream().filter(block -> Woodworks.MOD_ID.equals(BuiltInRegistries.BLOCK.getKey(block).getNamespace())).collect(Collectors.toSet());
		}
	}
}