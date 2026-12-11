package com.teamabnormals.woodworks.core.data.server.tags;

import com.teamabnormals.blueprint.common.block.LeafPileBlock;
import com.teamabnormals.woodworks.common.block.TrappedClosetBlock;
import com.teamabnormals.woodworks.core.Woodworks;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;

import static com.teamabnormals.blueprint.core.other.tags.BlueprintBlockTags.*;
import static com.teamabnormals.woodworks.core.registry.WoodworksBlocks.*;

public class WoodworksBlockTagsProvider extends BlockTagsProvider {

	public WoodworksBlockTagsProvider(PackOutput output, CompletableFuture<Provider> provider, ExistingFileHelper helper) {
		super(output, provider, Woodworks.MOD_ID, helper);
	}

	@Override
	protected void addTags(Provider provider) {
		this.collect(WOODEN_BOARDS, block -> block instanceof RotatedPillarBlock);
		this.collect(WOODEN_CHESTS, block -> block instanceof ChestBlock && !(block instanceof TrappedChestBlock || block instanceof TrappedClosetBlock));
		this.collect(WOODEN_TRAPPED_CHESTS, block -> block instanceof TrappedChestBlock || block instanceof TrappedClosetBlock);
		this.collect(WOODEN_BEEHIVES, block -> block instanceof BeehiveBlock);
		this.collect(WOODEN_LADDERS, block -> block instanceof LadderBlock);
		this.collect(WOODEN_BOOKSHELVES, block -> !(block instanceof ChiseledBookShelfBlock) && block.builtInRegistryHolder().key().location().toString().contains("_bookshelf"));
		this.collect(WOODEN_CHISELED_BOOKSHELVES, block -> block instanceof ChiseledBookShelfBlock);
		this.collect(LEAF_PILES, block -> block instanceof LeafPileBlock);

		this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SAWMILL.get());
		this.tag(BlockTags.FLOWERS).add(CHERRY_LEAF_PILE.get(), FLOWERING_AZALEA_LEAF_PILE.get());
	}


	public IntrinsicHolderTagsProvider.IntrinsicTagAppender<Block> collect(TagKey<Block> tag, Predicate<? super Block> predicate, Block... exclude) {
		return this.tag(tag).add(BLOCKS.getDeferredRegister().getEntries().stream().map(DeferredHolder::get).filter(predicate).filter(block -> !Arrays.stream(exclude).toList().contains(block)).toList().toArray(new Block[0]));
	}
}