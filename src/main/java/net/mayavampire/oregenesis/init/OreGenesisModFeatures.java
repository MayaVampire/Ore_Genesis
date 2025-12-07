/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mayavampire.oregenesis.init;

import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mayavampire.oregenesis.block.*;
import net.mayavampire.oregenesis.OreGenesisMod;

import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;

import java.util.function.Predicate;

public class OreGenesisModFeatures {
	public static void load() {
		register("sapphire_ore", new OreFeature(OreConfiguration.CODEC), SapphireOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("deepslate_sapphire_ore", new OreFeature(OreConfiguration.CODEC), DeepslateSapphireOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("ruby_ore", new OreFeature(OreConfiguration.CODEC), RubyOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("deepslate_ruby_ore", new OreFeature(OreConfiguration.CODEC), DeepslateRubyOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("bismuthores", new OreFeature(OreConfiguration.CODEC), BismuthoresBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("deepslate_bismuth_ore", new OreFeature(OreConfiguration.CODEC), DeepslateBismuthOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("nether_ruby_ore", new OreFeature(OreConfiguration.CODEC), NetherRubyOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("nether_bismuth_ore", new OreFeature(OreConfiguration.CODEC), NetherBismuthOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("nether_sapphire_ore", new OreFeature(OreConfiguration.CODEC), NetherSapphireOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("end_ruby_ore", new OreFeature(OreConfiguration.CODEC), EndRubyOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("end_sapphire_ore", new OreFeature(OreConfiguration.CODEC), EndSapphireOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		register("end_bismuth_ore", new OreFeature(OreConfiguration.CODEC), EndBismuthOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
	}

	private static void register(String registryname, Feature feature, Predicate<BiomeSelectionContext> biomes, GenerationStep.Decoration stage) {
		register(registryname, feature);
		BiomeModifications.addFeature(biomes, stage, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(OreGenesisMod.MODID, registryname)));
	}

	private static void register(String registryname, Feature feature) {
		Registry.register(BuiltInRegistries.FEATURE, ResourceLocation.fromNamespaceAndPath(OreGenesisMod.MODID, registryname), feature);
	}
}