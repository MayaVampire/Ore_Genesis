package net.mayavampire.oregenesis.client.renderer.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.resources.model.EquipmentClientInfo;

import net.mayavampire.oregenesis.init.OreGenesisModItems;
import net.mayavampire.oregenesis.init.OreGenesisModArmorModels;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

@Environment(EnvType.CLIENT)
public class BismuthArmor {
	public static void clientLoad() {
		OreGenesisModArmorModels.ARMOR_MODELS.put(OreGenesisModItems.BISMUTH_HELMET, new OreGenesisModArmorModels.ArmorModel() {
			@Override
			public ResourceLocation getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, ResourceLocation _default) {
				return ResourceLocation.parse("ore_genesis:textures/models/armor/bismuth_layer_1.png");
			}
		});
		OreGenesisModArmorModels.ARMOR_MODELS.put(OreGenesisModItems.BISMUTH_CHESTPLATE, new OreGenesisModArmorModels.ArmorModel() {
			@Override
			public ResourceLocation getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, ResourceLocation _default) {
				return ResourceLocation.parse("ore_genesis:textures/models/armor/bismuth_layer_1.png");
			}
		});
		OreGenesisModArmorModels.ARMOR_MODELS.put(OreGenesisModItems.BISMUTH_LEGGINGS, new OreGenesisModArmorModels.ArmorModel() {
			@Override
			public ResourceLocation getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, ResourceLocation _default) {
				return ResourceLocation.parse("ore_genesis:textures/models/armor/bismuth_layer_2.png");
			}
		});
		OreGenesisModArmorModels.ARMOR_MODELS.put(OreGenesisModItems.BISMUTH_BOOTS, new OreGenesisModArmorModels.ArmorModel() {
			@Override
			public ResourceLocation getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, ResourceLocation _default) {
				return ResourceLocation.parse("ore_genesis:textures/models/armor/bismuth_layer_1.png");
			}
		});
	}
}