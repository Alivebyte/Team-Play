package com.romusbyte.teamplay.blocks;

import com.romusbyte.teamplay.TeamPlay;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class ControlPointBlockEntity extends BlockEntity {

	public ControlPointBlockEntity(BlockPos pos, BlockState blockState) {
		super(TeamPlay.CONTROL_POINT_ENTITY.get(), pos, blockState);
		// TODO Auto-generated constructor stub
	}

}
