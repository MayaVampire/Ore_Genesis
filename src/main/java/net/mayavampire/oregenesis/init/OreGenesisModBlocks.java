/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mayavampire.oregenesis.init;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mayavampire.oregenesis.block.*;
import net.mayavampire.oregenesis.OreGenesisMod;

import java.util.function.Function;

public class OreGenesisModBlocks {
	public static Block SAPPHIRE_ORE;
	public static Block DEEPSLATE_SAPPHIRE_ORE;
	public static Block BLOCKOF_RUBY;
	public static Block BLOCK_OF_BISMUTH;
	public static Block BLOCK_OF_SAPPHIRE;
	public static Block RUBY_ORE;
	public static Block DEEPSLATE_RUBY_ORE;
	public static Block BISMUTHORES;
	public static Block DEEPSLATE_BISMUTH_ORE;
	public static Block NETHER_RUBY_ORE;
	public static Block NETHER_BISMUTH_ORE;
	public static Block NETHER_SAPPHIRE_ORE;
	public static Block END_RUBY_ORE;
	public static Block END_SAPPHIRE_ORE;
	public static Block END_BISMUTH_ORE;

	public static void load() {
		SAPPHIRE_ORE = register("sapphire_ore", SapphireOreBlock::new);
		DEEPSLATE_SAPPHIRE_ORE = register("deepslate_sapphire_ore", DeepslateSapphireOreBlock::new);
		BLOCKOF_RUBY = register("blockof_ruby", BlockofRubyBlock::new);
		BLOCK_OF_BISMUTH = register("block_of_bismuth", BlockOfBismuthBlock::new);
		BLOCK_OF_SAPPHIRE = register("block_of_sapphire", BlockOfSapphireBlock::new);
		RUBY_ORE = register("ruby_ore", RubyOreBlock::new);
		DEEPSLATE_RUBY_ORE = register("deepslate_ruby_ore", DeepslateRubyOreBlock::new);
		BISMUTHORES = register("bismuthores", BismuthoresBlock::new);
		DEEPSLATE_BISMUTH_ORE = register("deepslate_bismuth_ore", DeepslateBismuthOreBlock::new);
		NETHER_RUBY_ORE = register("nether_ruby_ore", NetherRubyOreBlock::new);
		NETHER_BISMUTH_ORE = register("nether_bismuth_ore", NetherBismuthOreBlock::new);
		NETHER_SAPPHIRE_ORE = register("nether_sapphire_ore", NetherSapphireOreBlock::new);
		END_RUBY_ORE = register("end_ruby_ore", EndRubyOreBlock::new);
		END_SAPPHIRE_ORE = register("end_sapphire_ore", EndSapphireOreBlock::new);
		END_BISMUTH_ORE = register("end_bismuth_ore", EndBismuthOreBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> B register(String name, Function<BlockBehaviour.Properties, B> supplier) {
		return (B) Blocks.register(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(OreGenesisMod.MODID, name)), (Function<BlockBehaviour.Properties, Block>) supplier, BlockBehaviour.Properties.of());
	}
}