package mx.uami.antojitos.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.UnaryOperator;

import mx.uami.antojitos.AntojitosUami;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

/**
 * Única clase donde se registran las comidas e ingredientes del mod.
 * Para agregar un platillo nuevo basta con una línea más usando {@link #registrar}.
 */
public final class ModFoods {
	private static final int TICKS_POR_SEGUNDO = 20;
	private static final List<Item> TODOS = new ArrayList<>();

	// --- Ingredientes (se obtienen en supervivencia a partir de M2) ---
	public static final Item TOTOPOS = registrar("totopos", p -> p);
	public static final Item SALSA_VERDE = registrar("salsa_verde", p -> p);

	// --- Platillos ---
	public static final Item CHILAQUILES = registrar("chilaquiles", p -> p
			.stacksTo(16)
			.usingConvertsTo(Items.BOWL)
			.food(
					new FoodProperties.Builder().nutrition(10).saturationModifier(0.8F).build(),
					Consumables.defaultFood()
							.onConsume(new ApplyStatusEffectsConsumeEffect(
									new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60 * TICKS_POR_SEGUNDO)))
							.build()));

	private ModFoods() {
	}

	private static Item registrar(String id, UnaryOperator<Item.Properties> propiedades) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, AntojitosUami.id(id));
		Item item = new Item(propiedades.apply(new Item.Properties().setId(key)));
		Registry.register(BuiltInRegistries.ITEM, key, item);
		TODOS.add(item);
		return item;
	}

	/** Todos los objetos registrados aquí, en orden. */
	public static List<Item> todos() {
		return Collections.unmodifiableList(TODOS);
	}

	/** Fuerza la carga de la clase para que se registren los objetos. */
	public static void init() {
		AntojitosUami.LOGGER.info("Registradas {} comidas e ingredientes", TODOS.size());
	}
}
