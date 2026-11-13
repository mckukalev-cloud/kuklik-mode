package com.example.item;

import com.example.ExampleMod;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.DeathProtection;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public final class ModItems {
	public static final ResourceKey<Item> LIGHTNING_STICK_KEY = ResourceKey.create(
			Registries.ITEM,
			ExampleMod.id("lightning_stick")
	);

	public static final Item LIGHTNING_STICK = Registry.register(
			BuiltInRegistries.ITEM,
			LIGHTNING_STICK_KEY,
			new LightningStickItem(new Item.Properties().setId(LIGHTNING_STICK_KEY))
	);

	public static final ResourceKey<Item> NOTCH_APPLE_KEY = ResourceKey.create(
			Registries.ITEM,
			ExampleMod.id("notch_apple")
	);

	public static final Item NOTCH_APPLE = Registry.register(
			BuiltInRegistries.ITEM,
			NOTCH_APPLE_KEY,
			new NotchAppleItem(new Item.Properties()
					.setId(NOTCH_APPLE_KEY)
					.food(
							new FoodProperties.Builder()
									.nutrition(4)
									.saturationModifier(1.2F)
									.alwaysEdible()
									.build(),
							Consumable.builder()
									.onConsume(new ApplyStatusEffectsConsumeEffect(
											new MobEffectInstance(MobEffects.ABSORPTION, 2400, 0)))
									.onConsume(new ApplyStatusEffectsConsumeEffect(
											new MobEffectInstance(MobEffects.STRENGTH, 600, 1)))
									.build()
					))
	);

	public static final ResourceKey<Item> DARK_TOTEM_KEY = ResourceKey.create(
			Registries.ITEM,
			ExampleMod.id("dark_totem")
	);

	public static final Item DARK_TOTEM = Registry.register(
			BuiltInRegistries.ITEM,
			DARK_TOTEM_KEY,
			new DarkTotemItem(new Item.Properties()
					.setId(DARK_TOTEM_KEY)
					.stacksTo(1)
					.rarity(Rarity.UNCOMMON)
					.component(DataComponents.DEATH_PROTECTION, DeathProtection.TOTEM_OF_UNDYING)
					.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true))
	);

	private static final ResourceKey<CreativeModeTab> TOOLS_AND_UTILITIES = ResourceKey.create(
			Registries.CREATIVE_MODE_TAB,
			Identifier.fromNamespaceAndPath("minecraft", "tools_and_utilities")
	);

	private static final ResourceKey<CreativeModeTab> FOOD_AND_DRINKS = ResourceKey.create(
			Registries.CREATIVE_MODE_TAB,
			Identifier.fromNamespaceAndPath("minecraft", "food_and_drinks")
	);

	private static final ResourceKey<CreativeModeTab> COMBAT = ResourceKey.create(
			Registries.CREATIVE_MODE_TAB,
			Identifier.fromNamespaceAndPath("minecraft", "combat")
	);

	private ModItems() {
	}

	public static void register() {
		CreativeModeTabEvents.modifyOutputEvent(TOOLS_AND_UTILITIES)
				.register(output -> output.accept(LIGHTNING_STICK));
		CreativeModeTabEvents.modifyOutputEvent(FOOD_AND_DRINKS)
				.register(output -> output.accept(NOTCH_APPLE));
		CreativeModeTabEvents.modifyOutputEvent(COMBAT)
				.register(output -> output.accept(DARK_TOTEM));

		DarkTotemItem.registerEvents();
	}
}
