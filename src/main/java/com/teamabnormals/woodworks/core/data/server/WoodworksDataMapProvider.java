package com.teamabnormals.woodworks.core.data.server;

import com.teamabnormals.woodworks.core.other.WoodworksDataMaps;
import com.teamabnormals.woodworks.core.other.WoodworksDataMaps.ChestSounds;
import com.teamabnormals.woodworks.core.registry.WoodworksBlocks;
import com.teamabnormals.woodworks.core.registry.WoodworksSoundEvents;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;

import java.util.concurrent.CompletableFuture;

public class WoodworksDataMapProvider extends DataMapProvider {

	public WoodworksDataMapProvider(PackOutput output, CompletableFuture<Provider> provider) {
		super(output, provider);
	}

	@Override
	protected void gather(Provider provider) {
		ChestSounds cherry = new ChestSounds(WoodworksSoundEvents.CHERRY_WOOD_CHEST_OPEN, WoodworksSoundEvents.CHERRY_WOOD_CHEST_CLOSE);
		ChestSounds bamboo = new ChestSounds(WoodworksSoundEvents.BAMBOO_WOOD_CLOSET_OPEN, WoodworksSoundEvents.BAMBOO_WOOD_CLOSET_CLOSE);
		ChestSounds nether = new ChestSounds(WoodworksSoundEvents.NETHER_WOOD_CHEST_OPEN, WoodworksSoundEvents.NETHER_WOOD_CHEST_CLOSE);

		this.builder(WoodworksDataMaps.CHEST_SOUNDS)
				.add(WoodworksBlocks.CHERRY_CHEST.getId(), cherry, false)
				.add(WoodworksBlocks.TRAPPED_CHERRY_CHEST.getId(), cherry, false)
				.add(WoodworksBlocks.BAMBOO_CLOSET.getId(), bamboo, false)
				.add(WoodworksBlocks.TRAPPED_BAMBOO_CLOSET.getId(), bamboo, false)
				.add(WoodworksBlocks.CRIMSON_CHEST.getId(), nether, false)
				.add(WoodworksBlocks.TRAPPED_CRIMSON_CHEST.getId(), nether, false)
				.add(WoodworksBlocks.WARPED_CHEST.getId(), nether, false)
				.add(WoodworksBlocks.TRAPPED_WARPED_CHEST.getId(), nether, false);
	}
}