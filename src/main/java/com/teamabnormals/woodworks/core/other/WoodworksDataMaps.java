package com.teamabnormals.woodworks.core.other;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.teamabnormals.woodworks.core.Woodworks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

@EventBusSubscriber(modid = Woodworks.MOD_ID)
public class WoodworksDataMaps {
	public static final DataMapType<Block, ChestSounds> CHEST_SOUNDS = DataMapType.builder(Woodworks.location("chest_sounds"), Registries.BLOCK, ChestSounds.CODEC).synced(ChestSounds.CODEC, false).build();

	@SubscribeEvent
	public static void registerDataMaps(RegisterDataMapTypesEvent event) {
		event.register(CHEST_SOUNDS);
	}

	public record ChestSounds(Holder<SoundEvent> openSound, Holder<SoundEvent> closeSound) {
		public static final Codec<ChestSounds> CODEC = RecordCodecBuilder.create(in -> in.group(
				RegistryFixedCodec.create(Registries.SOUND_EVENT).fieldOf("open_sound").forGetter(ChestSounds::openSound),
				RegistryFixedCodec.create(Registries.SOUND_EVENT).fieldOf("close_sound").forGetter(ChestSounds::closeSound)
		).apply(in, ChestSounds::new));
	}
}