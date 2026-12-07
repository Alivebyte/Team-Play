package com.romusbyte.teamplay.blocks;

import com.romusbyte.teamplay.TeamPlay;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ControlPointBlock extends Block implements EntityBlock {

	public ControlPointBlock(Properties properties) {
		super(properties);
		// TODO Auto-generated constructor stub
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		// TODO Auto-generated method stub
		return new ControlPointBlockEntity(pos, state);
	}
}
