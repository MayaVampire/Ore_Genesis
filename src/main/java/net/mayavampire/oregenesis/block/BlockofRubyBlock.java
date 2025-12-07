package net.mayavampire.oregenesis.block;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class BlockofRubyBlock extends Block {
	public BlockofRubyBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.COPPER).strength(1.1f, 10f).requiresCorrectToolForDrops());
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}
}