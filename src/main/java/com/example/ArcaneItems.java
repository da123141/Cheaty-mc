package com.example;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public final class ArcaneItems {
	private static final List<Item> ITEMS = new ArrayList<>();

	public static final Item ARCANE_SHARD = register("arcane_shard");
	public static final Item DRAGON_SCALE = register("dragon_scale");
	public static final Item GRIFFIN_FEATHER = register("griffin_feather");
	public static final Item PHOENIX_ASH = register("phoenix_ash");
	public static final Item MOONPETAL = register("moonpetal");
	public static final Item SUNBLOOM = register("sunbloom");
	public static final Item FAE_DUST = register("fae_dust");
	public static final Item RUNIC_CORE = register("runic_core");
	public static final Item ANCIENT_RELIC = register("ancient_relic");
	public static final Item STORM_ESSENCE = register("storm_essence");
	public static final Item VOID_PEARL = register("void_pearl");
	public static final Item CELESTIAL_INGOT = register("celestial_ingot");
	public static final Item MYTHRIL_INGOT = register("mythril_ingot");
	public static final Item MYTHRIL_NUGGET = register("mythril_nugget");
	public static final Item OBSIDIAN_HEART = register("obsidian_heart");
	public static final Item FOREST_CHARM = register("forest_charm");
	public static final Item TIDE_CHARM = register("tide_charm");
	public static final Item MOUNTAIN_CHARM = register("mountain_charm");
	public static final Item DESERT_CHARM = register("desert_charm");
	public static final Item SKY_CHARM = register("sky_charm");
	public static final Item DUNGEON_KEY = register("dungeon_key");
	public static final Item SPELL_SCROLL = register("spell_scroll");
	public static final Item HEALING_HERB = register("healing_herb");
	public static final Item MANA_BERRY = register("mana_berry");
	public static final Item BATTLE_HORN = register("battle_horn");
	public static final Item TRAVEL_RATION = register("travel_ration");
	public static final Item CRYSTAL_COMPASS = register("crystal_compass");
	public static final Item RUNE_TABLET = register("rune_tablet");
	public static final Item DRAGON_SIGIL = register("dragon_sigil");
	public static final Item WARDEN_TOTEM = register("warden_totem");
	public static final Item WIZARD_HAT = register("wizard_hat");
	public static final Item KNIGHT_BANNER = register("knight_banner");
	public static final Item ROYAL_JEWEL = register("royal_jewel");

	private ArcaneItems() {
	}

	private static Item register(String name) {
		Item item = Registry.register(Registries.ITEM, Identifier.of(ExampleMod.MOD_ID, name), new Item(new Item.Settings()));
		ITEMS.add(item);
		return item;
	}

	public static List<Item> allItems() {
		return ITEMS;
	}

	public static void register() {
		ExampleMod.LOGGER.info("Registered {} fantasy items.", ITEMS.size());
	}
}
