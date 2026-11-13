package com.example.item;

import com.example.ExampleMod;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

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

	private static final ResourceKey<CreativeModeTab> TOOLS_AND_UTILITIES = ResourceKey.create(
			Registries.CREATIVE_MODE_TAB,
			Identifier.fromNamespaceAndPath("minecraft", "tools_and_utilities")
	);

	private ModItems() {
	}

	public static void register() {
		CreativeModeTabEvents.modifyOutputEvent(TOOLS_AND_UTILITIES)
				.register(output -> output.accept(LIGHTNING_STICK));
	}
}
