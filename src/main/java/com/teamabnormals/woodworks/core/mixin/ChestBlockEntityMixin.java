package com.teamabnormals.woodworks.core.mixin;

import com.teamabnormals.woodworks.core.other.WoodworksDataMaps;
import com.teamabnormals.woodworks.core.other.WoodworksDataMaps.ChestSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(targets = "net.minecraft.world.level.block.entity.ChestBlockEntity$1")
public class ChestBlockEntityMixin {
	@Shadow
	@Final
	ChestBlockEntity this$0;

	@ModifyArg(method = "onOpen", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/ChestBlockEntity;playSound(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/sounds/SoundEvent;)V"), index = 3)
	private SoundEvent replaceOpenSound(SoundEvent sound) {
		ChestSounds sounds = this$0.getBlockState().getBlock().builtInRegistryHolder().getData(WoodworksDataMaps.CHEST_SOUNDS);
		return sounds != null ? sounds.openSound().value() : sound;
	}

	@ModifyArg(method = "onClose", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/ChestBlockEntity;playSound(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/sounds/SoundEvent;)V"), index = 3)
	private SoundEvent replaceCloseSound(SoundEvent sound) {
		ChestSounds sounds = this$0.getBlockState().getBlock().builtInRegistryHolder().getData(WoodworksDataMaps.CHEST_SOUNDS);
		return sounds != null ? sounds.closeSound().value() : sound;
	}
}