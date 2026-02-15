package com.example;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public final class ArcaneBlocks {
	private static final List<Item> BLOCK_ITEMS = new ArrayList<>();

	public static final Block MOONSTONE_BRICKS = register("moonstone_bricks", AbstractBlock.Settings.copy(Blocks.STONE_BRICKS).strength(2.0f));
	public static final Block MOONSTONE_TILES = register("moonstone_tiles", AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).strength(3.2f, 6.0f));
	public static final Block SUNFIRE_BRICKS = register("sunfire_bricks", AbstractBlock.Settings.copy(Blocks.RED_SANDSTONE).strength(1.8f));
	public static final Block SUNFIRE_CHISELED = register("sunfire_chiseled", AbstractBlock.Settings.copy(Blocks.CHISELED_RED_SANDSTONE).strength(1.8f));
	public static final Block RUNIC_OBSIDIAN = register("runic_obsidian", AbstractBlock.Settings.copy(Blocks.OBSIDIAN).strength(50.0f, 1200.0f));
	public static final Block RUNIC_OBSIDIAN_BRICKS = register("runic_obsidian_bricks", AbstractBlock.Settings.copy(Blocks.POLISHED_BLACKSTONE_BRICKS).strength(5.0f, 12.0f));
	public static final Block SILVERWOOD_PLANKS = register("silverwood_planks", AbstractBlock.Settings.copy(Blocks.BIRCH_PLANKS).strength(2.0f, 3.0f));
	public static final Block SILVERWOOD_LOG = register("silverwood_log", AbstractBlock.Settings.copy(Blocks.BIRCH_LOG).strength(2.0f));
	public static final Block SILVERWOOD_LEAVES = register("silverwood_leaves", AbstractBlock.Settings.copy(Blocks.BIRCH_LEAVES).strength(0.2f));
	public static final Block ANCIENT_MOSS = register("ancient_moss", AbstractBlock.Settings.copy(Blocks.MOSS_BLOCK).strength(0.2f));
	public static final Block FAE_LANTERN = register("fae_lantern", AbstractBlock.Settings.copy(Blocks.SEA_LANTERN).strength(0.5f).luminance(state -> 15));
	public static final Block CRYSTAL_PILLAR = register("crystal_pillar", AbstractBlock.Settings.copy(Blocks.PURPUR_PILLAR).strength(1.5f, 6.0f));
	public static final Block STORMGLASS = register("stormglass", AbstractBlock.Settings.copy(Blocks.TINTED_GLASS).strength(0.3f));
	public static final Block DEEP_ONYX = register("deep_onyx", AbstractBlock.Settings.copy(Blocks.BLACKSTONE).strength(1.5f, 6.0f));
	public static final Block DEEP_ONYX_POLISHED = register("deep_onyx_polished", AbstractBlock.Settings.copy(Blocks.POLISHED_BLACKSTONE).strength(1.5f, 6.0f));
	public static final Block SKYFORGED_BLOCK = register("skyforged_block", AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(5.0f, 6.0f));
	public static final Block EMBERSTONE = register("emberstone", AbstractBlock.Settings.copy(Blocks.MAGMA_BLOCK).strength(0.7f));
	public static final Block EMBERSTONE_POLISHED = register("emberstone_polished", AbstractBlock.Settings.copy(Blocks.POLISHED_BASALT).strength(1.25f, 4.2f));

	private ArcaneBlocks() {
	}

	private static Block register(String name, AbstractBlock.Settings settings) {
		Identifier id = Identifier.of(ExampleMod.MOD_ID, name);
		Block block = Registry.register(Registries.BLOCK, id, new Block(settings));
		Item blockItem = Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
		BLOCK_ITEMS.add(blockItem);
		return block;
	}

	public static List<Item> blockItems() {
		return BLOCK_ITEMS;
	}

	public static void register() {
		ExampleMod.LOGGER.info("Registered {} fantasy blocks.", BLOCK_ITEMS.size());
	}
}
