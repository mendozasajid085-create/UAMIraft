package mx.uami.antojitos.registry;

import mx.uami.antojitos.AntojitosUami;
import mx.uami.antojitos.block.ChileVerdeCropBlock;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

/** Registro de bloques del mod. */
public final class ModBlocks {
	public static final Block CHILE_VERDE_CULTIVO = register("chile_verde_cultivo", key ->
			new ChileVerdeCropBlock(BlockBehaviour.Properties.of()
					.setId(key)
					.mapColor(MapColor.PLANT)
					.noCollision()
					.randomTicks()
					.instabreak()
					.sound(BlockSoundSets.CROP)
					.pushReaction(PushReaction.POPPED)));

	private ModBlocks() {
	}

	private static Block register(String id, java.util.function.Function<ResourceKey<Block>, Block> factory) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, AntojitosUami.id(id));
		return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(key));
	}

	public static void init() {
	}
}
