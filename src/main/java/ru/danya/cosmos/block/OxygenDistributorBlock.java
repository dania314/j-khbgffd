package ru.danya.cosmos.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.Nullable;
import ru.danya.cosmos.block.entity.ModBlockEntities;
import ru.danya.cosmos.block.entity.OxygenDistributorBlockEntity;

public final class OxygenDistributorBlock extends Block implements EntityBlock {
    public OxygenDistributorBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new OxygenDistributorBlockEntity(pos, state);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide || type != ModBlockEntities.OXYGEN_DISTRIBUTOR.get()) {
            return null;
        }
        return (BlockEntityTicker<T>) (BlockEntityTicker<OxygenDistributorBlockEntity>) OxygenDistributorBlockEntity::tick;
    }
}
