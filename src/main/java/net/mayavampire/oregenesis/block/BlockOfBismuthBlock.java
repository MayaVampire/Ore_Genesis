package net.mayavampire.oregenesis.block;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class BlockOfBismuthBlock extends Block {
	public BlockOfBismuthBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.NETHER_ORE).strength(1.15f, 10f).requiresCorrectToolForDrops());
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}
}