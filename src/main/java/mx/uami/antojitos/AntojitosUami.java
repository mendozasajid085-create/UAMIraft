package mx.uami.antojitos;

import mx.uami.antojitos.registry.ModBlocks;
import mx.uami.antojitos.registry.ModFoods;
import mx.uami.antojitos.registry.ModLoot;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AntojitosUami implements ModInitializer {
	public static final String MOD_ID = "antojitosuami";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		ModBlocks.init();
		ModFoods.init();
		ModLoot.init();

		// Pestaña vanilla «Comida y bebidas». La pestaña propia del mod llega en M5.
		ResourceKey<CreativeModeTab> comida = ResourceKey.create(
				Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("food_and_drinks"));
		CreativeModeTabEvents.modifyOutputEvent(comida).register(output -> ModFoods.todos().forEach(output::accept));

		LOGGER.info("Antojitos UAM-I cargado. ¡Buen provecho!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
