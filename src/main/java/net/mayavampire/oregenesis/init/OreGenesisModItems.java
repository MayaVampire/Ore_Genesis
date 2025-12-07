/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mayavampire.oregenesis.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mayavampire.oregenesis.item.*;
import net.mayavampire.oregenesis.OreGenesisMod;

import java.util.function.Function;

public class OreGenesisModItems {
	public static Item RUBY_GEM;
	public static Item RAW_RUBY;
	public static Item RAW_BISUMTH;
	public static Item BISMUTH_GEM;
	public static Item RAW_SAPPHIRE;
	public static Item SAPPHIRE_GEM;
	public static Item SAPPHIRE_ORE;
	public static Item DEEPSLATE_SAPPHIRE_ORE;
	public static Item BLOCKOF_RUBY;
	public static Item BLOCK_OF_BISMUTH;
	public static Item BLOCK_OF_SAPPHIRE;
	public static Item RUBY_ORE;
	public static Item DEEPSLATE_RUBY_ORE;
	public static Item BISMUTHORES;
	public static Item DEEPSLATE_BISMUTH_ORE;
	public static Item NETHER_RUBY_ORE;
	public static Item NETHER_BISMUTH_ORE;
	public static Item NETHER_SAPPHIRE_ORE;
	public static Item END_RUBY_ORE;
	public static Item END_SAPPHIRE_ORE;
	public static Item END_BISMUTH_ORE;
	public static Item RUBY_HELMET;
	public static Item RUBY_CHESTPLATE;
	public static Item RUBY_LEGGINGS;
	public static Item RUBY_BOOTS;
	public static Item BISMUTH_HELMET;
	public static Item BISMUTH_CHESTPLATE;
	public static Item BISMUTH_LEGGINGS;
	public static Item BISMUTH_BOOTS;
	public static Item SAPPHIRE_HELMET;
	public static Item SAPPHIRE_CHESTPLATE;
	public static Item SAPPHIRE_LEGGINGS;
	public static Item SAPPHIRE_BOOTS;
	public static Item RUBY_PICKAXE;
	public static Item RUBY_HOE;
	public static Item RUBY_SWORD;
	public static Item RUBY_SHOVEL;
	public static Item RUBY_AXE;

	public static void load() {
		RUBY_GEM = register("ruby_gem", RubyGemItem::new);
		RAW_RUBY = register("raw_ruby", RawRubyItem::new);
		RAW_BISUMTH = register("raw_bisumth", RawBisumthjItem::new);
		BISMUTH_GEM = register("bismuth_gem", BismuthGemItem::new);
		RAW_SAPPHIRE = register("raw_sapphire", RawSapphireItem::new);
		SAPPHIRE_GEM = register("sapphire_gem", SapphireGemItem::new);
		SAPPHIRE_ORE = block(OreGenesisModBlocks.SAPPHIRE_ORE, "sapphire_ore");
		DEEPSLATE_SAPPHIRE_ORE = block(OreGenesisModBlocks.DEEPSLATE_SAPPHIRE_ORE, "deepslate_sapphire_ore");
		BLOCKOF_RUBY = block(OreGenesisModBlocks.BLOCKOF_RUBY, "blockof_ruby");
		BLOCK_OF_BISMUTH = block(OreGenesisModBlocks.BLOCK_OF_BISMUTH, "block_of_bismuth");
		BLOCK_OF_SAPPHIRE = block(OreGenesisModBlocks.BLOCK_OF_SAPPHIRE, "block_of_sapphire");
		RUBY_ORE = block(OreGenesisModBlocks.RUBY_ORE, "ruby_ore", new Item.Properties().rarity(Rarity.RARE));
		DEEPSLATE_RUBY_ORE = block(OreGenesisModBlocks.DEEPSLATE_RUBY_ORE, "deepslate_ruby_ore");
		BISMUTHORES = block(OreGenesisModBlocks.BISMUTHORES, "bismuthores");
		DEEPSLATE_BISMUTH_ORE = block(OreGenesisModBlocks.DEEPSLATE_BISMUTH_ORE, "deepslate_bismuth_ore");
		NETHER_RUBY_ORE = block(OreGenesisModBlocks.NETHER_RUBY_ORE, "nether_ruby_ore", new Item.Properties().rarity(Rarity.RARE));
		NETHER_BISMUTH_ORE = block(OreGenesisModBlocks.NETHER_BISMUTH_ORE, "nether_bismuth_ore");
		NETHER_SAPPHIRE_ORE = block(OreGenesisModBlocks.NETHER_SAPPHIRE_ORE, "nether_sapphire_ore");
		END_RUBY_ORE = block(OreGenesisModBlocks.END_RUBY_ORE, "end_ruby_ore");
		END_SAPPHIRE_ORE = block(OreGenesisModBlocks.END_SAPPHIRE_ORE, "end_sapphire_ore");
		END_BISMUTH_ORE = block(OreGenesisModBlocks.END_BISMUTH_ORE, "end_bismuth_ore");
		RUBY_HELMET = register("ruby_helmet", RubyItem.Helmet::new);
		RUBY_CHESTPLATE = register("ruby_chestplate", RubyItem.Chestplate::new);
		RUBY_LEGGINGS = register("ruby_leggings", RubyItem.Leggings::new);
		RUBY_BOOTS = register("ruby_boots", RubyItem.Boots::new);
		BISMUTH_HELMET = register("bismuth_helmet", BismuthItem.Helmet::new);
		BISMUTH_CHESTPLATE = register("bismuth_chestplate", BismuthItem.Chestplate::new);
		BISMUTH_LEGGINGS = register("bismuth_leggings", BismuthItem.Leggings::new);
		BISMUTH_BOOTS = register("bismuth_boots", BismuthItem.Boots::new);
		SAPPHIRE_HELMET = register("sapphire_helmet", SapphireItem.Helmet::new);
		SAPPHIRE_CHESTPLATE = register("sapphire_chestplate", SapphireItem.Chestplate::new);
		SAPPHIRE_LEGGINGS = register("sapphire_leggings", SapphireItem.Leggings::new);
		SAPPHIRE_BOOTS = register("sapphire_boots", SapphireItem.Boots::new);
		RUBY_PICKAXE = register("ruby_pickaxe", RubyPickaxeItem::new);
		RUBY_HOE = register("ruby_hoe", RubyHoeItem::new);
		RUBY_SWORD = register("ruby_sword", RubySwordItem::new);
		RUBY_SHOVEL = register("ruby_shovel", RubyShovelItem::new);
		RUBY_AXE = register("ruby_axe", RubyAxeItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> I register(String name, Function<Item.Properties, ? extends I> supplier) {
		return (I) Items.registerItem(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(OreGenesisMod.MODID, name)), (Function<Item.Properties, Item>) supplier);
	}

	private static Item block(Block block, String name) {
		return block(block, name, new Item.Properties());
	}

	private static Item block(Block block, String name, Item.Properties properties) {
		return Items.registerItem(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(OreGenesisMod.MODID, name)), prop -> new BlockItem(block, prop), properties);
	}
}