package com.teamabnormals.woodworks.common.block.entity;

import com.teamabnormals.woodworks.core.Woodworks;
import com.teamabnormals.woodworks.core.registry.WoodworksBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ClosetBlockEntity extends ChestBlockEntity {
	public static final String CONTAINER_CLOSET = "container." + Woodworks.MOD_ID + ".closet";
	public static final String CONTAINER_CLOSET_DOUBLE = "container." + Woodworks.MOD_ID + ".closetDouble";

	public Container getContainer() {
		return ChestBlock.getContainer((ChestBlock) this.getBlockState().getBlock(), this.getBlockState(), this.getLevel(), this.getBlockPos(), true);
	}

	protected ClosetBlockEntity(BlockEntityType<?> typeIn, BlockPos pos, BlockState state) {
		super(typeIn, pos, state);
	}

	public ClosetBlockEntity(BlockPos pos, BlockState state) {
		super(WoodworksBlockEntityTypes.CLOSET.get(), pos, state);
	}

	@Override
	protected Component getDefaultName() {
		return Component.translatable(CONTAINER_CLOSET);
	}

	@Override
	public boolean canOpen(Player player) {
		return canUnlock(player, this.lockKey, this.getDisplayName());
	}
}