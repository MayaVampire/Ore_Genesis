package net.mayavampire.oregenesis.client.renderer.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.resources.model.EquipmentClientInfo;

import net.mayavampire.oregenesis.init.OreGenesisModItems;
import net.mayavampire.oregenesis.init.OreGenesisModArmorModels;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

@Environment(EnvType.CLIENT)
public class SapphireArmor {
	public static void clientLoad() {
		OreGenesisModArmorModels.ARMOR_MODELS.put(OreGenesisModItems.SAPPHIRE_HELMET, new OreGenesisModArmorModels.ArmorModel() {
			@Override
			public ResourceLocation getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, ResourceLocation _default) {
				return ResourceLocation.parse("ore_genesis:textures/models/armor/sapphire_layer_1.png");
			}
		});
		OreGenesisModArmorModels.ARMOR_MODELS.put(OreGenesisModItems.SAPPHIRE_CHESTPLATE, new OreGenesisModArmorModels.ArmorModel() {
			@Override
			public ResourceLocation getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, ResourceLocation _default) {
				return ResourceLocation.parse("ore_genesis:textures/models/armor/sapphire_layer_1.png");
			}
		});
		OreGenesisModArmorModels.ARMOR_MODELS.put(OreGenesisModItems.SAPPHIRE_LEGGINGS, new OreGenesisModArmorModels.ArmorModel() {
			@Override
			public ResourceLocation getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, ResourceLocation _default) {
				return ResourceLocation.parse("ore_genesis:textures/models/armor/sapphire_layer_2.png");
			}
		});
		OreGenesisModArmorModels.ARMOR_MODELS.put(OreGenesisModItems.SAPPHIRE_BOOTS, new OreGenesisModArmorModels.ArmorModel() {
			@Override
			public ResourceLocation getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, ResourceLocation _default) {
				return ResourceLocation.parse("ore_genesis:textures/models/armor/sapphire_layer_1.png");
			}
		});
	}
}