package ru.danya.cosmos.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** A walk-through U-shaped frame for modular station corridors. */
public final class AirlockFrameBlock extends Block {
    private static final VoxelShape FRAME_SHAPE = Shapes.or(
            Block.box(0, 0, 0, 3, 16, 16),
            Block.box(13, 0, 0, 16, 16, 16),
            Block.box(3, 13, 0, 13, 16, 16)
    );

    public AirlockFrameBlock(Properties properties) {
        super(properties.noOcclusion());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return FRAME_SHAPE;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return FRAME_SHAPE;
    }
}
