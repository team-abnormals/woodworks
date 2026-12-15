package com.teamabnormals.woodworks.core.registry;

import com.teamabnormals.blueprint.common.block.BlueprintBeehiveBlock;
import com.teamabnormals.blueprint.common.block.BlueprintChiseledBookShelfBlock;
import com.teamabnormals.blueprint.common.block.LeafPileBlock;
import com.teamabnormals.blueprint.common.block.chest.BlueprintChestBlock;
import com.teamabnormals.blueprint.common.block.chest.BlueprintTrappedChestBlock;
import com.teamabnormals.blueprint.core.other.tags.BlueprintItemTags;
import com.teamabnormals.blueprint.core.util.CompatUtil;
import com.teamabnormals.blueprint.core.util.PropertyUtil.WoodSetProperties;
import com.teamabnormals.blueprint.core.util.item.CreativeModeTabContentsPopulator;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import com.teamabnormals.blueprint.core.util.registry.ItemSubRegistryHelper;
import com.teamabnormals.woodworks.common.block.*;
import com.teamabnormals.woodworks.core.Woodworks;
import com.teamabnormals.woodworks.core.WoodworksConfig;
import com.teamabnormals.woodworks.core.other.WoodworksCompat;
import com.teamabnormals.woodworks.core.registry.WoodworksSoundEvents.WoodworksSoundTypes;
import com.teamabnormals.woodworks.core.registry.helper.WoodworksBlockSubRegistryHelper;
import com.teamabnormals.woodworks.integration.vanillabackport.VBIntegration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Predicate;

import static com.teamabnormals.blueprint.core.util.item.CreativeModeTabContentsPopulator.Entry.ofID;
import static net.minecraft.world.item.CreativeModeTabs.*;
import static net.minecraft.world.item.crafting.Ingredient.of;

@EventBusSubscriber(modid = Woodworks.MOD_ID)
public class WoodworksBlocks {
	public static final WoodworksBlockSubRegistryHelper BLOCKS = Woodworks.REGISTRY_HELPER.getBlockSubHelper();
	public static final ItemSubRegistryHelper ITEMS = Woodworks.REGISTRY_HELPER.getItemSubHelper();

	public static final DeferredBlock<Block> SAWMILL = BLOCKS.createBlock("sawmill", () -> new SawmillBlock(WoodworksProperties.SAWMILL));

	public static final DeferredBlock<Block> OAK_BOARDS = BLOCKS.createBlock("oak_boards", () -> new RotatedPillarBlock(WoodworksProperties.OAK_WOOD.planks()));
	public static final DeferredBlock<Block> SPRUCE_BOARDS = BLOCKS.createBlock("spruce_boards", () -> new RotatedPillarBlock(WoodworksProperties.SPRUCE_WOOD.planks()));
	public static final DeferredBlock<Block> BIRCH_BOARDS = BLOCKS.createBlock("birch_boards", () -> new RotatedPillarBlock(WoodworksProperties.BIRCH_WOOD.planks()));
	public static final DeferredBlock<Block> JUNGLE_BOARDS = BLOCKS.createBlock("jungle_boards", () -> new RotatedPillarBlock(WoodworksProperties.JUNGLE_WOOD.planks()));
	public static final DeferredBlock<Block> ACACIA_BOARDS = BLOCKS.createBlock("acacia_boards", () -> new RotatedPillarBlock(WoodworksProperties.ACACIA_WOOD.planks()));
	public static final DeferredBlock<Block> DARK_OAK_BOARDS = BLOCKS.createBlock("dark_oak_boards", () -> new RotatedPillarBlock(WoodworksProperties.DARK_OAK_WOOD.planks()));
	public static final DeferredBlock<Block> MANGROVE_BOARDS = BLOCKS.createBlock("mangrove_boards", () -> new RotatedPillarBlock(WoodworksProperties.MANGROVE_WOOD.planks()));
	public static final DeferredBlock<Block> CHERRY_BOARDS = BLOCKS.createBlock("cherry_boards", () -> new RotatedPillarBlock(WoodworksProperties.CHERRY_WOOD.planks()));
	public static final DeferredBlock<Block> PALE_OAK_BOARDS = BLOCKS.createBlock("pale_oak_boards", () -> new RotatedPillarBlock(WoodworksProperties.PALE_OAK_WOOD.planks()));
	public static final DeferredBlock<Block> POPLAR_BOARDS = BLOCKS.createBlock("poplar_boards", () -> new RotatedPillarBlock(WoodworksProperties.POPLAR_WOOD.planks()));
	public static final DeferredBlock<Block> CRIMSON_BOARDS = BLOCKS.createBlock("crimson_boards", () -> new RotatedPillarBlock(WoodworksProperties.CRIMSON_STEM.planks()));
	public static final DeferredBlock<Block> WARPED_BOARDS = BLOCKS.createBlock("warped_boards", () -> new RotatedPillarBlock(WoodworksProperties.WARPED_STEM.planks()));

	public static final DeferredBlock<Block> OAK_LEAF_PILE = BLOCKS.createBlock("oak_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.OAK_WOOD.leafPile()));
	public static final DeferredBlock<Block> SPRUCE_LEAF_PILE = BLOCKS.createBlock("spruce_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.SPRUCE_WOOD.leafPile()));
	public static final DeferredBlock<Block> BIRCH_LEAF_PILE = BLOCKS.createBlock("birch_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.BIRCH_WOOD.leafPile()));
	public static final DeferredBlock<Block> JUNGLE_LEAF_PILE = BLOCKS.createBlock("jungle_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.JUNGLE_WOOD.leafPile()));
	public static final DeferredBlock<Block> ACACIA_LEAF_PILE = BLOCKS.createBlock("acacia_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.ACACIA_WOOD.leafPile()));
	public static final DeferredBlock<Block> DARK_OAK_LEAF_PILE = BLOCKS.createBlock("dark_oak_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.DARK_OAK_WOOD.leafPile()));
	public static final DeferredBlock<Block> MANGROVE_LEAF_PILE = BLOCKS.createBlock("mangrove_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.MANGROVE_WOOD.leafPile()));
	public static final DeferredBlock<Block> CHERRY_LEAF_PILE = BLOCKS.createBlock("cherry_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.CHERRY_WOOD.leafPile()));
	public static final DeferredBlock<Block> PALE_OAK_LEAF_PILE = BLOCKS.createBlock("pale_oak_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.PALE_OAK_WOOD.leafPile()));
	public static final DeferredBlock<Block> RED_POPLAR_LEAF_PILE = BLOCKS.createBlock("red_poplar_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.POPLAR_WOOD.leafPile()));
	public static final DeferredBlock<Block> ORANGE_POPLAR_LEAF_PILE = BLOCKS.createBlock("orange_poplar_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.POPLAR_WOOD.leafPile().mapColor(MapColor.COLOR_ORANGE)));
	public static final DeferredBlock<Block> YELLOW_POPLAR_LEAF_PILE = BLOCKS.createBlock("yellow_poplar_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.POPLAR_WOOD.leafPile().mapColor(MapColor.COLOR_YELLOW)));
	public static final DeferredBlock<Block> AZALEA_LEAF_PILE = BLOCKS.createBlock("azalea_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.AZALEA_WOOD.leafPile()));
	public static final DeferredBlock<Block> FLOWERING_AZALEA_LEAF_PILE = BLOCKS.createBlock("flowering_azalea_leaf_pile", () -> new LeafPileBlock(WoodworksProperties.AZALEA_WOOD.leafPile()));

	public static final DeferredBlock<Block> SPRUCE_BOOKSHELF = BLOCKS.createBlock("spruce_bookshelf", () -> new Block(WoodworksProperties.SPRUCE_WOOD.bookshelf()));
	public static final DeferredBlock<Block> BIRCH_BOOKSHELF = BLOCKS.createBlock("birch_bookshelf", () -> new Block(WoodworksProperties.BIRCH_WOOD.bookshelf()));
	public static final DeferredBlock<Block> JUNGLE_BOOKSHELF = BLOCKS.createBlock("jungle_bookshelf", () -> new Block(WoodworksProperties.JUNGLE_WOOD.bookshelf()));
	public static final DeferredBlock<Block> ACACIA_BOOKSHELF = BLOCKS.createBlock("acacia_bookshelf", () -> new Block(WoodworksProperties.ACACIA_WOOD.bookshelf()));
	public static final DeferredBlock<Block> DARK_OAK_BOOKSHELF = BLOCKS.createBlock("dark_oak_bookshelf", () -> new Block(WoodworksProperties.DARK_OAK_WOOD.bookshelf()));
	public static final DeferredBlock<Block> MANGROVE_BOOKSHELF = BLOCKS.createBlock("mangrove_bookshelf", () -> new Block(WoodworksProperties.MANGROVE_WOOD.bookshelf()));
	public static final DeferredBlock<Block> CHERRY_BOOKSHELF = BLOCKS.createBlock("cherry_bookshelf", () -> new Block(WoodworksProperties.CHERRY_WOOD.bookshelf()));
	public static final DeferredBlock<Block> PALE_OAK_BOOKSHELF = BLOCKS.createBlock("pale_oak_bookshelf", () -> new Block(WoodworksProperties.PALE_OAK_WOOD.bookshelf()));
	public static final DeferredBlock<Block> POPLAR_BOOKSHELF = BLOCKS.createBlock("poplar_bookshelf", () -> new Block(WoodworksProperties.POPLAR_WOOD.bookshelf()));
	public static final DeferredBlock<Block> BAMBOO_BOOKSHELF = BLOCKS.createBlock("bamboo_bookshelf", () -> new Block(WoodworksProperties.BAMBOO_WOOD.bookshelf()));
	public static final DeferredBlock<Block> CRIMSON_BOOKSHELF = BLOCKS.createBlock("crimson_bookshelf", () -> new Block(WoodworksProperties.CRIMSON_STEM.bookshelf()));
	public static final DeferredBlock<Block> WARPED_BOOKSHELF = BLOCKS.createBlock("warped_bookshelf", () -> new Block(WoodworksProperties.WARPED_STEM.bookshelf()));

	public static final DeferredBlock<Block> CHISELED_SPRUCE_BOOKSHELF = BLOCKS.createBlock("chiseled_spruce_bookshelf", () -> new ChiseledSpruceBookShelfBlock(WoodworksProperties.SPRUCE_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_BIRCH_BOOKSHELF = BLOCKS.createBlock("chiseled_birch_bookshelf", () -> new BlueprintChiseledBookShelfBlock(WoodworksProperties.BIRCH_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_JUNGLE_BOOKSHELF = BLOCKS.createBlock("chiseled_jungle_bookshelf", () -> new BlueprintChiseledBookShelfBlock(WoodworksProperties.JUNGLE_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_ACACIA_BOOKSHELF = BLOCKS.createBlock("chiseled_acacia_bookshelf", () -> new BlueprintChiseledBookShelfBlock(WoodworksProperties.ACACIA_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_DARK_OAK_BOOKSHELF = BLOCKS.createBlock("chiseled_dark_oak_bookshelf", () -> new ChiseledDarkOakBookShelfBlock(WoodworksProperties.DARK_OAK_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_MANGROVE_BOOKSHELF = BLOCKS.createBlock("chiseled_mangrove_bookshelf", () -> new ChiseledMangroveBookShelfBlock(WoodworksProperties.MANGROVE_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_CHERRY_BOOKSHELF = BLOCKS.createBlock("chiseled_cherry_bookshelf", () -> new ChiseledCherryBookShelfBlock(WoodworksProperties.CHERRY_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_PALE_OAK_BOOKSHELF = BLOCKS.createBlock("chiseled_pale_oak_bookshelf", () -> new BlueprintChiseledBookShelfBlock(WoodworksProperties.PALE_OAK_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_POPLAR_BOOKSHELF = BLOCKS.createBlock("chiseled_poplar_bookshelf", () -> new ChiseledPoplarBookShelfBlock(WoodworksProperties.POPLAR_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_BAMBOO_BOOKSHELF = BLOCKS.createBlock("chiseled_bamboo_bookshelf", () -> new ChiseledBambooBookShelfBlock(WoodworksProperties.BAMBOO_WOOD.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_CRIMSON_BOOKSHELF = BLOCKS.createBlock("chiseled_crimson_bookshelf", () -> new ChiseledCrimsonBookShelfBlock(WoodworksProperties.CRIMSON_STEM.chiseledBookshelf()));
	public static final DeferredBlock<Block> CHISELED_WARPED_BOOKSHELF = BLOCKS.createBlock("chiseled_warped_bookshelf", () -> new ChiseledSpruceBookShelfBlock(WoodworksProperties.WARPED_STEM.chiseledBookshelf()));

	public static final DeferredBlock<Block> SPRUCE_LADDER = BLOCKS.createBlock("spruce_ladder", () -> new LadderBlock(WoodworksProperties.SPRUCE_WOOD.ladder()));
	public static final DeferredBlock<Block> BIRCH_LADDER = BLOCKS.createBlock("birch_ladder", () -> new LadderBlock(WoodworksProperties.BIRCH_WOOD.ladder()));
	public static final DeferredBlock<Block> JUNGLE_LADDER = BLOCKS.createBlock("jungle_ladder", () -> new LadderBlock(WoodworksProperties.JUNGLE_WOOD.ladder()));
	public static final DeferredBlock<Block> ACACIA_LADDER = BLOCKS.createBlock("acacia_ladder", () -> new LadderBlock(WoodworksProperties.ACACIA_WOOD.ladder()));
	public static final DeferredBlock<Block> DARK_OAK_LADDER = BLOCKS.createBlock("dark_oak_ladder", () -> new LadderBlock(WoodworksProperties.DARK_OAK_WOOD.ladder()));
	public static final DeferredBlock<Block> MANGROVE_LADDER = BLOCKS.createBlock("mangrove_ladder", () -> new LadderBlock(WoodworksProperties.MANGROVE_WOOD.ladder()));
	public static final DeferredBlock<Block> CHERRY_LADDER = BLOCKS.createBlock("cherry_ladder", () -> new LadderBlock(WoodworksProperties.CHERRY_WOOD.ladder().sound(WoodworksSoundTypes.CHERRY_WOOD_LADDER)));
	public static final DeferredBlock<Block> PALE_OAK_LADDER = BLOCKS.createBlock("pale_oak_ladder", () -> new LadderBlock(WoodworksProperties.PALE_OAK_WOOD.ladder()));
	public static final DeferredBlock<Block> POPLAR_LADDER = BLOCKS.createBlock("poplar_ladder", () -> new LadderBlock(WoodworksProperties.POPLAR_WOOD.ladder()));
	public static final DeferredBlock<Block> BAMBOO_LADDER = BLOCKS.createBlock("bamboo_ladder", () -> new LadderBlock(WoodworksProperties.BAMBOO_WOOD.ladder().sound(WoodworksSoundTypes.BAMBOO_WOOD_LADDER)));
	public static final DeferredBlock<Block> CRIMSON_LADDER = BLOCKS.createBlock("crimson_ladder", () -> new LadderBlock(WoodworksProperties.CRIMSON_STEM.ladder().sound(WoodworksSoundTypes.NETHER_WOOD_LADDER)));
	public static final DeferredBlock<Block> WARPED_LADDER = BLOCKS.createBlock("warped_ladder", () -> new LadderBlock(WoodworksProperties.WARPED_STEM.ladder().sound(WoodworksSoundTypes.NETHER_WOOD_LADDER)));

	public static final DeferredBlock<Block> SPRUCE_BEEHIVE = BLOCKS.createBlock("spruce_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.SPRUCE_WOOD.beehive()));
	public static final DeferredBlock<Block> BIRCH_BEEHIVE = BLOCKS.createBlock("birch_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.BIRCH_WOOD.beehive()));
	public static final DeferredBlock<Block> JUNGLE_BEEHIVE = BLOCKS.createBlock("jungle_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.JUNGLE_WOOD.beehive()));
	public static final DeferredBlock<Block> ACACIA_BEEHIVE = BLOCKS.createBlock("acacia_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.ACACIA_WOOD.beehive()));
	public static final DeferredBlock<Block> DARK_OAK_BEEHIVE = BLOCKS.createBlock("dark_oak_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.DARK_OAK_WOOD.beehive()));
	public static final DeferredBlock<Block> MANGROVE_BEEHIVE = BLOCKS.createBlock("mangrove_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.MANGROVE_WOOD.beehive()));
	public static final DeferredBlock<Block> CHERRY_BEEHIVE = BLOCKS.createBlock("cherry_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.CHERRY_WOOD.beehive()));
	public static final DeferredBlock<Block> PALE_OAK_BEEHIVE = BLOCKS.createBlock("pale_oak_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.PALE_OAK_WOOD.beehive()));
	public static final DeferredBlock<Block> POPLAR_BEEHIVE = BLOCKS.createBlock("poplar_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.POPLAR_WOOD.beehive()));
	public static final DeferredBlock<Block> BAMBOO_BEEHIVE = BLOCKS.createBlock("bamboo_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.BAMBOO_WOOD.beehive()));
	public static final DeferredBlock<Block> CRIMSON_BEEHIVE = BLOCKS.createBlock("crimson_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.CRIMSON_STEM.beehive()));
	public static final DeferredBlock<Block> WARPED_BEEHIVE = BLOCKS.createBlock("warped_beehive", () -> new BlueprintBeehiveBlock(WoodworksProperties.WARPED_STEM.beehive()));

	public static final DeferredBlock<BlueprintChestBlock> OAK_CHEST = BLOCKS.createChestBlock("oak", WoodworksProperties.OAK_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> SPRUCE_CHEST = BLOCKS.createChestBlock("spruce", WoodworksProperties.SPRUCE_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> BIRCH_CHEST = BLOCKS.createChestBlock("birch", WoodworksProperties.BIRCH_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> JUNGLE_CHEST = BLOCKS.createChestBlock("jungle", WoodworksProperties.JUNGLE_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> ACACIA_CHEST = BLOCKS.createChestBlock("acacia", WoodworksProperties.ACACIA_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> DARK_OAK_CHEST = BLOCKS.createChestBlock("dark_oak", WoodworksProperties.DARK_OAK_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> MANGROVE_CHEST = BLOCKS.createChestBlock("mangrove", WoodworksProperties.MANGROVE_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> CHERRY_CHEST = BLOCKS.createChestBlock("cherry", WoodworksProperties.CHERRY_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> PALE_OAK_CHEST = BLOCKS.createChestBlock("pale_oak", WoodworksProperties.PALE_OAK_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> POPLAR_CHEST = BLOCKS.createChestBlock("poplar", WoodworksProperties.POPLAR_WOOD.chest());
	public static final DeferredBlock<ClosetBlock> BAMBOO_CLOSET = BLOCKS.createClosetBlock("bamboo", WoodworksProperties.BAMBOO_WOOD.chest());
	public static final DeferredBlock<BlueprintChestBlock> CRIMSON_CHEST = BLOCKS.createChestBlock("crimson", WoodworksProperties.CRIMSON_STEM.chest());
	public static final DeferredBlock<BlueprintChestBlock> WARPED_CHEST = BLOCKS.createChestBlock("warped", WoodworksProperties.WARPED_STEM.chest());

	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_OAK_CHEST = BLOCKS.createTrappedChestBlock("oak", WoodworksProperties.OAK_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_SPRUCE_CHEST = BLOCKS.createTrappedChestBlock("spruce", WoodworksProperties.SPRUCE_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_BIRCH_CHEST = BLOCKS.createTrappedChestBlock("birch", WoodworksProperties.BIRCH_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_JUNGLE_CHEST = BLOCKS.createTrappedChestBlock("jungle", WoodworksProperties.JUNGLE_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_ACACIA_CHEST = BLOCKS.createTrappedChestBlock("acacia", WoodworksProperties.ACACIA_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_DARK_OAK_CHEST = BLOCKS.createTrappedChestBlock("dark_oak", WoodworksProperties.DARK_OAK_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_MANGROVE_CHEST = BLOCKS.createTrappedChestBlock("mangrove", WoodworksProperties.MANGROVE_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_CHERRY_CHEST = BLOCKS.createTrappedChestBlock("cherry", WoodworksProperties.CHERRY_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_PALE_OAK_CHEST = BLOCKS.createTrappedChestBlock("pale_oak", WoodworksProperties.PALE_OAK_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_POPLAR_CHEST = BLOCKS.createTrappedChestBlock("poplar", WoodworksProperties.POPLAR_WOOD.chest());
	public static final DeferredBlock<TrappedClosetBlock> TRAPPED_BAMBOO_CLOSET = BLOCKS.createTrappedClosetBlock("bamboo", WoodworksProperties.BAMBOO_WOOD.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_CRIMSON_CHEST = BLOCKS.createTrappedChestBlock("crimson", WoodworksProperties.CRIMSON_STEM.chest());
	public static final DeferredBlock<BlueprintTrappedChestBlock> TRAPPED_WARPED_CHEST = BLOCKS.createTrappedChestBlock("warped", WoodworksProperties.WARPED_STEM.chest());

	public static final class WoodworksProperties {
		public static final BlockBehaviour.Properties SAWMILL = BlockBehaviour.Properties.of().mapColor(MapColor.STONE).requiresCorrectToolForDrops().strength(3.5F);

		public static final WoodSetProperties OAK_WOOD = WoodSetProperties.builder(MapColor.WOOD).build();
		public static final WoodSetProperties SPRUCE_WOOD = WoodSetProperties.builder(MapColor.PODZOL).build();
		public static final WoodSetProperties BIRCH_WOOD = WoodSetProperties.builder(MapColor.SAND).build();
		public static final WoodSetProperties JUNGLE_WOOD = WoodSetProperties.builder(MapColor.DIRT).build();
		public static final WoodSetProperties ACACIA_WOOD = WoodSetProperties.builder(MapColor.COLOR_ORANGE).build();
		public static final WoodSetProperties DARK_OAK_WOOD = WoodSetProperties.builder(MapColor.COLOR_BROWN).build();
		public static final WoodSetProperties MANGROVE_WOOD = WoodSetProperties.builder(MapColor.COLOR_RED).build();
		public static final WoodSetProperties CHERRY_WOOD = WoodSetProperties.builder(MapColor.TERRACOTTA_WHITE).sound(SoundType.CHERRY_WOOD).logSound(SoundType.CHERRY_WOOD).leavesColor(MapColor.COLOR_PINK).leavesSound(SoundType.CHERRY_LEAVES).chiseledBookshelfSound(WoodworksSoundTypes.CHERRY_WOOD_CHISELED_BOOKSHELF).build();
		public static final WoodSetProperties BAMBOO_WOOD = WoodSetProperties.builder(MapColor.COLOR_YELLOW).sound(SoundType.BAMBOO_WOOD).chiseledBookshelfSound(WoodworksSoundTypes.BAMBOO_WOOD_CHISELED_BOOKSHELF).build();
		public static final WoodSetProperties CRIMSON_STEM = WoodSetProperties.builder(MapColor.CRIMSON_STEM).basePropertiesConsumer(block -> BlockBehaviour.Properties.of()).sound(SoundType.NETHER_WOOD).chiseledBookshelfSound(WoodworksSoundTypes.NETHER_WOOD_CHISELED_BOOKSHELF).build();
		public static final WoodSetProperties WARPED_STEM = WoodSetProperties.builder(MapColor.WARPED_STEM).basePropertiesConsumer(block -> BlockBehaviour.Properties.of()).sound(SoundType.NETHER_WOOD).chiseledBookshelfSound(WoodworksSoundTypes.NETHER_WOOD_CHISELED_BOOKSHELF).build();
		public static final WoodSetProperties AZALEA_WOOD = WoodSetProperties.builder(MapColor.TERRACOTTA_PURPLE).leavesSound(SoundType.AZALEA_LEAVES).build();
		public static final WoodSetProperties PALE_OAK_WOOD = WoodSetProperties.builder(MapColor.QUARTZ, MapColor.STONE).build();
		public static final WoodSetProperties POPLAR_WOOD = WoodSetProperties.builder(MapColor.COLOR_LIGHT_GRAY, MapColor.PODZOL).leavesColor(MapColor.COLOR_RED).leavesSound(WoodworksCompat.vanillaBackport() ? VBIntegration.POPLAR_LEAVES : SoundType.GRASS).build();
	}

	public static void setupTabEditors() {
		CreativeModeTabContentsPopulator.mod(Woodworks.MOD_ID)
				.tab(BUILDING_BLOCKS)
				.addItemsAfter(of(Items.OAK_PLANKS), OAK_BOARDS)
				.addItemsAfter(of(Items.SPRUCE_PLANKS), SPRUCE_BOARDS)
				.addItemsAfter(of(Items.BIRCH_PLANKS), BIRCH_BOARDS)
				.addItemsAfter(of(Items.JUNGLE_PLANKS), JUNGLE_BOARDS)
				.addItemsAfter(of(Items.ACACIA_PLANKS), ACACIA_BOARDS)
				.addItemsAfter(of(Items.DARK_OAK_PLANKS), DARK_OAK_BOARDS)
				.addItemsAfter(of(Items.MANGROVE_PLANKS), MANGROVE_BOARDS)
				.addItemsAfter(of(Items.CHERRY_PLANKS), CHERRY_BOARDS)
				.addItemsAfter(of(Items.CRIMSON_PLANKS), CRIMSON_BOARDS)
				.addItemsAfter(of(Items.WARPED_PLANKS), WARPED_BOARDS)
				.tab(NATURAL_BLOCKS)
				.addItemsBefore(of(Items.BROWN_MUSHROOM_BLOCK), OAK_LEAF_PILE, SPRUCE_LEAF_PILE, BIRCH_LEAF_PILE, JUNGLE_LEAF_PILE, ACACIA_LEAF_PILE, DARK_OAK_LEAF_PILE, MANGROVE_LEAF_PILE, CHERRY_LEAF_PILE, AZALEA_LEAF_PILE, FLOWERING_AZALEA_LEAF_PILE)
				.tab(FUNCTIONAL_BLOCKS)
				.addItemsAfter(of(Items.STONECUTTER), SAWMILL)
				.addItemsAfter(of(Items.LADDER), SPRUCE_LADDER, BIRCH_LADDER, JUNGLE_LADDER, ACACIA_LADDER, DARK_OAK_LADDER, MANGROVE_LADDER, CHERRY_LADDER, BAMBOO_LADDER, CRIMSON_LADDER, WARPED_LADDER)
				.addItemsAfter(of(Items.BEEHIVE), SPRUCE_BEEHIVE, BIRCH_BEEHIVE, JUNGLE_BEEHIVE, ACACIA_BEEHIVE, DARK_OAK_BEEHIVE, MANGROVE_BEEHIVE, CHERRY_BEEHIVE, BAMBOO_BEEHIVE, CRIMSON_BEEHIVE, WARPED_BEEHIVE)
				.addItemsAfter(of(Items.CHISELED_BOOKSHELF), SPRUCE_BOOKSHELF, CHISELED_SPRUCE_BOOKSHELF, BIRCH_BOOKSHELF, CHISELED_BIRCH_BOOKSHELF, JUNGLE_BOOKSHELF, CHISELED_JUNGLE_BOOKSHELF, ACACIA_BOOKSHELF, CHISELED_ACACIA_BOOKSHELF, DARK_OAK_BOOKSHELF, CHISELED_DARK_OAK_BOOKSHELF, MANGROVE_BOOKSHELF, CHISELED_MANGROVE_BOOKSHELF, CHERRY_BOOKSHELF, CHISELED_CHERRY_BOOKSHELF, BAMBOO_BOOKSHELF, CHISELED_BAMBOO_BOOKSHELF, CRIMSON_BOOKSHELF, CHISELED_CRIMSON_BOOKSHELF, WARPED_BOOKSHELF, CHISELED_WARPED_BOOKSHELF)
				.addItemsAfter(of(Items.CHEST), OAK_CHEST, SPRUCE_CHEST, BIRCH_CHEST, JUNGLE_CHEST, ACACIA_CHEST, DARK_OAK_CHEST, MANGROVE_CHEST, CHERRY_CHEST, BAMBOO_CLOSET, CRIMSON_CHEST, WARPED_CHEST)
				.tab(REDSTONE_BLOCKS)
				.addItemsAfter(of(Items.TRAPPED_CHEST), TRAPPED_OAK_CHEST, TRAPPED_SPRUCE_CHEST, TRAPPED_BIRCH_CHEST, TRAPPED_JUNGLE_CHEST, TRAPPED_ACACIA_CHEST, TRAPPED_DARK_OAK_CHEST, TRAPPED_MANGROVE_CHEST, TRAPPED_CHERRY_CHEST, TRAPPED_BAMBOO_CLOSET, TRAPPED_CRIMSON_CHEST, TRAPPED_WARPED_CHEST);

		CreativeModeTabContentsPopulator.mod(Woodworks.MOD_ID + CompatUtil.VANILLA_BACKPORT)
				.tab(BUILDING_BLOCKS)
				.addItemsAfter(ofID(ResourceLocation.withDefaultNamespace("pale_oak_planks"), CompatUtil.VANILLA_BACKPORT), PALE_OAK_BOARDS)
				.addItemsAfter(ofID(ResourceLocation.withDefaultNamespace("poplar_planks"), CompatUtil.VANILLA_BACKPORT), POPLAR_BOARDS)
				.tab(NATURAL_BLOCKS)
				.addItemsAfter(modLoaded(CHERRY_LEAF_PILE, CompatUtil.VANILLA_BACKPORT), PALE_OAK_LEAF_PILE, RED_POPLAR_LEAF_PILE, ORANGE_POPLAR_LEAF_PILE, YELLOW_POPLAR_LEAF_PILE)
				.tab(FUNCTIONAL_BLOCKS)
				.addItemsAfter(modLoaded(CHERRY_LADDER, CompatUtil.VANILLA_BACKPORT), PALE_OAK_LADDER, POPLAR_LADDER)
				.addItemsAfter(modLoaded(CHERRY_BEEHIVE, CompatUtil.VANILLA_BACKPORT), PALE_OAK_BEEHIVE, POPLAR_BEEHIVE)
				.addItemsAfter(modLoaded(CHISELED_CHERRY_BOOKSHELF, CompatUtil.VANILLA_BACKPORT), PALE_OAK_BOOKSHELF, CHISELED_PALE_OAK_BOOKSHELF, POPLAR_BOOKSHELF, CHISELED_POPLAR_BOOKSHELF)
				.addItemsAfter(modLoaded(CHERRY_CHEST, CompatUtil.VANILLA_BACKPORT), PALE_OAK_CHEST, POPLAR_CHEST)
				.tab(REDSTONE_BLOCKS)
				.addItemsAfter(modLoaded(TRAPPED_CHERRY_CHEST, CompatUtil.VANILLA_BACKPORT), TRAPPED_PALE_OAK_CHEST, TRAPPED_POPLAR_CHEST);
	}

	public static Predicate<ItemStack> modLoaded(ItemLike item, String... modids) {
		return stack -> of(item).test(stack) && BlockSubRegistryHelper.areModsLoaded(modids);
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
		removeTag(event, BlueprintItemTags.WOODEN_BOARDS, !WoodworksConfig.COMMON.woodenBoards.get());
		removeTag(event, BlueprintItemTags.WOODEN_BOOKSHELVES, !WoodworksConfig.COMMON.woodenBookshelves.get());
		removeTag(event, BlueprintItemTags.WOODEN_CHISELED_BOOKSHELVES, !WoodworksConfig.COMMON.woodenBookshelves.get());
		removeTag(event, BlueprintItemTags.WOODEN_LADDERS, !WoodworksConfig.COMMON.woodenLadders.get());
		removeTag(event, BlueprintItemTags.WOODEN_BEEHIVES, !WoodworksConfig.COMMON.woodenBeehives.get());
		removeTag(event, BlueprintItemTags.WOODEN_CHESTS, !WoodworksConfig.COMMON.woodenChests.get());
		removeTag(event, BlueprintItemTags.WOODEN_TRAPPED_CHESTS, !WoodworksConfig.COMMON.woodenChests.get());
		removeTag(event, BlueprintItemTags.LEAF_PILES, !WoodworksConfig.COMMON.leafPiles.get());
	}

	private static void removeTag(BuildCreativeModeTabContentsEvent event, TagKey<Item> tagKey, boolean condition) {
		if (condition) {
			for (ItemStack stack : event.getParentEntries()) {
				if (stack.is(tagKey)) {
					event.remove(stack, TabVisibility.PARENT_AND_SEARCH_TABS);
				}
			}
		}
	}
}
