package ru.danya.cosmos.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/** Stores solar charge for nearby oxygen-distribution equipment. */
public final class SolarPanelBlockEntity extends BlockEntity {
    public static final int MAX_ENERGY = 2400;
    private static final int GENERATION_INTERVAL = 20;
    private static final int ENERGY_PER_INTERVAL = 2;

    private int energy;

    public SolarPanelBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SOLAR_PANEL.get(), pos, state);
    }

    public int getEnergy() {
        return energy;
    }

    public boolean extractEnergy(int amount) {
        if (amount <= 0 || energy < amount) {
            return false;
        }
        energy -= amount;
        setChanged();
        return true;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, SolarPanelBlockEntity panel) {
        if (level.isClientSide || level.getGameTime() % GENERATION_INTERVAL != 0L) {
            return;
        }

        boolean daytime = level.getDayTime() % 24000L < 12000L;
        boolean exposedToSky = level.canSeeSky(pos.above());
        boolean brightEnough = level.getMaxLocalRawBrightness(pos.above()) >= 12;
        if (daytime && exposedToSky && brightEnough && panel.energy < MAX_ENERGY) {
            panel.energy = Math.min(MAX_ENERGY, panel.energy + ENERGY_PER_INTERVAL);
            panel.setChanged();
        }
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        energy = Math.max(0, Math.min(MAX_ENERGY, tag.getInt("SolarEnergy")));
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("SolarEnergy", energy);
    }
}
