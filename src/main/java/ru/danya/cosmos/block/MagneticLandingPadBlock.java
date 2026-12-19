package ru.danya.cosmos.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * A landing surface for moving bases and aircraft-style builds.
 * Entities landing directly on this block do not take fall damage.
 */
public final class MagneticLandingPadBlock extends Block {
    public MagneticLandingPadBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
        // Intentionally empty: the magnetic field absorbs the landing impact.
    }
}
