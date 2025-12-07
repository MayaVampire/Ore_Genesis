package net.mayavampire.oregenesis.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class RubyAxeItem extends AxeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 16f, 0, 16, TagKey.create(Registries.ITEM, ResourceLocation.parse("ore_genesis:ruby_axe_repair_items")));

	public RubyAxeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 4f, -1f, properties);
	}
}