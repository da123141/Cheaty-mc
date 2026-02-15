package com.example;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class ArcaneItemGroups {
	private ArcaneItemGroups() {
	}

	public static final ItemGroup MYTHIC_FRONTIER = Registry.register(
		Registries.ITEM_GROUP,
		Identifier.of(ExampleMod.MOD_ID, "mythic_frontier"),
		FabricItemGroup.builder()
			.displayName(Text.translatable("itemGroup.modid.mythic_frontier"))
			.icon(() -> new ItemStack(ArcaneItems.DRAGON_SIGIL))
			.entries((context, entries) -> {
				ArcaneBlocks.blockItems().forEach(entries::add);
				ArcaneItems.allItems().forEach(entries::add);
			})
			.build()
	);

	public static void register() {
		ExampleMod.LOGGER.info("Mythic Frontier item group ready: {}", MYTHIC_FRONTIER.getDisplayName().getString());
	}
}
