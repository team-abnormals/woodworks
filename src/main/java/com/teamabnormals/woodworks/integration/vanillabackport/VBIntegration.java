package com.teamabnormals.woodworks.integration.vanillabackport;

import com.blackgear.vanillabackport.client.registries.ModSoundTypes;
import com.blackgear.vanillabackport.core.data.BlockFamilies;
import com.blackgear.vanillabackport.core.data.tags.ModItemTags;
import com.teamabnormals.blueprint.core.util.CompatUtil;
import com.teamabnormals.woodworks.core.data.server.WoodworksRecipeProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.level.block.SoundType;

import java.util.concurrent.CompletableFuture;

import static com.blackgear.vanillabackport.common.registries.blocks.ModBlocks.*;
import static com.teamabnormals.woodworks.core.registry.WoodworksBlocks.*;

public abstract class VBIntegration extends WoodworksRecipeProvider {
	public static final SoundType POPLAR_LEAVES = ModSoundTypes.POPLAR_LEAVES;

	public VBIntegration(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries);
	}

	public static void addRecipes(RecipeOutput output, Provider provider) {
		baseRecipes(output, PALE_OAK_PLANKS.get(), PALE_OAK_SLAB.get(), PALE_OAK_BOARDS, PALE_OAK_BOOKSHELF, CHISELED_PALE_OAK_BOOKSHELF, PALE_OAK_LADDER, PALE_OAK_BEEHIVE, PALE_OAK_CHEST, TRAPPED_PALE_OAK_CHEST, CompatUtil.VANILLA_BACKPORT);
		sawmillRecipes(output, BlockFamilies.PALE_OAK_PLANKS, ModItemTags.PALE_OAK_LOGS, PALE_OAK_BOARDS, PALE_OAK_LADDER, CompatUtil.VANILLA_BACKPORT);
		conditionalLeafPileRecipes(output, PALE_OAK_LEAVES.get(), PALE_OAK_LEAF_PILE, CompatUtil.VANILLA_BACKPORT);

		baseRecipes(output, POPLAR_PLANKS.get(), POPLAR_SLAB.get(), POPLAR_BOARDS, POPLAR_BOOKSHELF, CHISELED_POPLAR_BOOKSHELF, POPLAR_LADDER, POPLAR_BEEHIVE, POPLAR_CHEST, TRAPPED_POPLAR_CHEST, CompatUtil.VANILLA_BACKPORT);
		sawmillRecipes(output, BlockFamilies.POPLAR_PLANKS, ModItemTags.POPLAR_LOGS, POPLAR_BOARDS, POPLAR_LADDER, CompatUtil.VANILLA_BACKPORT);
		conditionalLeafPileRecipes(output, RED_POPLAR_LEAVES.get(), RED_POPLAR_LEAF_PILE, CompatUtil.VANILLA_BACKPORT);
		conditionalLeafPileRecipes(output, ORANGE_POPLAR_LEAVES.get(), ORANGE_POPLAR_LEAF_PILE, CompatUtil.VANILLA_BACKPORT);
		conditionalLeafPileRecipes(output, YELLOW_POPLAR_LEAVES.get(), YELLOW_POPLAR_LEAF_PILE, CompatUtil.VANILLA_BACKPORT);
	}
}
