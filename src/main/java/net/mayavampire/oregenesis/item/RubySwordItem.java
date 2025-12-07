package net.mayavampire.oregenesis.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class RubySwordItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 16f, 0, 16, TagKey.create(Registries.ITEM, ResourceLocation.parse("ore_genesis:ruby_sword_repair_items")));

	public RubySwordItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 9f, -0.3f));
	}
}