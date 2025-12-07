package net.mayavampire.oregenesis.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.HoeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class RubyHoeItem extends HoeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 16f, 0, 16, TagKey.create(Registries.ITEM, ResourceLocation.parse("ore_genesis:ruby_hoe_repair_items")));

	public RubyHoeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 5f, -1.3f, properties);
	}
}