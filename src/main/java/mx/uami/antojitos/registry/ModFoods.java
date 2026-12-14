package mx.uami.antojitos.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

import mx.uami.antojitos.AntojitosUami;
import mx.uami.antojitos.item.PicanteItem;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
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

	// --- Cultivo ---
	public static final Item SEMILLAS_CHILE_VERDE = registrarCon("semillas_chile_verde",
			p -> new BlockItem(ModBlocks.CHILE_VERDE_CULTIVO, p.useItemDescriptionPrefix()));
	public static final Item CHILE_VERDE = registrarCon("chile_verde",
			p -> new PicanteItem(p.food(comida(1, 0.1F, true))));

	// --- Utensilios ---
	public static final Item COMAL = registrarCon("comal",
			p -> new BlockItem(ModBlocks.COMAL, p.useBlockDescriptionPrefix()));

	// --- Ingredientes ---
	public static final Item MASA = registrar("masa", p -> p);
	public static final Item TORTILLA = registrar("tortilla", p -> p.food(comida(2, 0.3F, false)));
	public static final Item TOTOPOS = registrar("totopos", p -> p.food(comida(2, 0.3F, false)));
	public static final Item SALSA_VERDE = registrarCon("salsa_verde",
			p -> new PicanteItem(p.stacksTo(16).food(comida(1, 0.1F, true))));
	public static final Item TAMAL_CRUDO = registrar("tamal_crudo", p -> p);
	public static final Item TAMAL = registrar("tamal", p -> p.food(comida(6, 0.6F, false)));

	// --- Platillos ---
	public static final Item CHILAQUILES = registrar("chilaquiles", p -> p
			.stacksTo(16)
			.usingConvertsTo(Items.BOWL)
			.food(
					comida(10, 0.8F, false),
					Consumables.defaultFood()
							.onConsume(new ApplyStatusEffectsConsumeEffect(
									new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60 * TICKS_POR_SEGUNDO)))
							.build()));

	private ModFoods() {
	}

	private static FoodProperties comida(int hambre, float saturacion, boolean siempreComestible) {
		FoodProperties.Builder b = new FoodProperties.Builder().nutrition(hambre).saturationModifier(saturacion);
		if (siempreComestible) {
			b.alwaysEdible();
		}
		return b.build();
	}

	/** Objeto simple: solo ajusta propiedades. */
	private static Item registrar(String id, UnaryOperator<Item.Properties> propiedades) {
		return registrarCon(id, p -> new Item(propiedades.apply(p)));
	}

	/** Objeto con clase propia (bloque, comida especial, etc.). */
	private static Item registrarCon(String id, Function<Item.Properties, Item> fabrica) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, AntojitosUami.id(id));
		Item item = fabrica.apply(new Item.Properties().setId(key));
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
