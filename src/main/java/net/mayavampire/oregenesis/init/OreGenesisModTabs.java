/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mayavampire.oregenesis.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mayavampire.oregenesis.OreGenesisMod;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;

public class OreGenesisModTabs {
	public static ResourceKey<CreativeModeTab> TAB_ORE_GENESIS_ITEMS_TAB = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(OreGenesisMod.MODID, "ore_genesis_items_tab"));
	public static ResourceKey<CreativeModeTab> TAB_ORE_GENESIS_ORE_TAB = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(OreGenesisMod.MODID, "ore_genesis_ore_tab"));

	public static void load() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_ORE_GENESIS_ITEMS_TAB,
				FabricItemGroup.builder().title(Component.translatable("item_group.ore_genesis.ore_genesis_items_tab")).icon(() -> new ItemStack(OreGenesisModItems.RUBY_GEM)).displayItems((parameters, tabData) -> {
					tabData.accept(OreGenesisModItems.RUBY_GEM);
					tabData.accept(OreGenesisModItems.BISMUTH_GEM);
					tabData.accept(OreGenesisModItems.SAPPHIRE_GEM);
					tabData.accept(OreGenesisModItems.RUBY_HELMET);
					tabData.accept(OreGenesisModItems.RUBY_CHESTPLATE);
					tabData.accept(OreGenesisModItems.RUBY_LEGGINGS);
					tabData.accept(OreGenesisModItems.RUBY_BOOTS);
					tabData.accept(OreGenesisModItems.BISMUTH_HELMET);
					tabData.accept(OreGenesisModItems.BISMUTH_CHESTPLATE);
					tabData.accept(OreGenesisModItems.BISMUTH_LEGGINGS);
					tabData.accept(OreGenesisModItems.BISMUTH_BOOTS);
					tabData.accept(OreGenesisModItems.SAPPHIRE_HELMET);
					tabData.accept(OreGenesisModItems.SAPPHIRE_CHESTPLATE);
					tabData.accept(OreGenesisModItems.SAPPHIRE_LEGGINGS);
					tabData.accept(OreGenesisModItems.SAPPHIRE_BOOTS);
					tabData.accept(OreGenesisModItems.RUBY_PICKAXE);
					tabData.accept(OreGenesisModItems.RUBY_HOE);
					tabData.accept(OreGenesisModItems.RUBY_SWORD);
					tabData.accept(OreGenesisModItems.RUBY_SHOVEL);
					tabData.accept(OreGenesisModItems.RUBY_AXE);
				}).build());
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_ORE_GENESIS_ORE_TAB,
				FabricItemGroup.builder().title(Component.translatable("item_group.ore_genesis.ore_genesis_ore_tab")).icon(() -> new ItemStack(OreGenesisModItems.RAW_RUBY)).displayItems((parameters, tabData) -> {
					tabData.accept(OreGenesisModItems.RAW_RUBY);
					tabData.accept(OreGenesisModItems.RAW_BISUMTH);
					tabData.accept(OreGenesisModItems.RAW_SAPPHIRE);
					tabData.accept(OreGenesisModBlocks.SAPPHIRE_ORE.asItem());
					tabData.accept(OreGenesisModBlocks.DEEPSLATE_SAPPHIRE_ORE.asItem());
					tabData.accept(OreGenesisModBlocks.DEEPSLATE_RUBY_ORE.asItem());
					tabData.accept(OreGenesisModBlocks.BISMUTHORES.asItem());
					tabData.accept(OreGenesisModBlocks.DEEPSLATE_BISMUTH_ORE.asItem());
					tabData.accept(OreGenesisModBlocks.NETHER_RUBY_ORE.asItem());
					tabData.accept(OreGenesisModBlocks.NETHER_BISMUTH_ORE.asItem());
					tabData.accept(OreGenesisModBlocks.NETHER_SAPPHIRE_ORE.asItem());
					tabData.accept(OreGenesisModBlocks.END_RUBY_ORE.asItem());
					tabData.accept(OreGenesisModBlocks.END_SAPPHIRE_ORE.asItem());
					tabData.accept(OreGenesisModBlocks.END_BISMUTH_ORE.asItem());
				}).build());
	}
}