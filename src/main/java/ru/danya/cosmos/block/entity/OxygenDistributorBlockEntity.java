package ru.danya.cosmos.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.particles.ParticleTypes;

/** Draws charge from an adjacent solar panel and supplies breathable air in a small radius. */
public final class OxygenDistributorBlockEntity extends BlockEntity {
    public static final int RADIUS = 8;
    private static final int WORK_INTERVAL = 20;
    private static final int EFFECT_DURATION = 45;

    public OxygenDistributorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.OXYGEN_DISTRIBUTOR.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, OxygenDistributorBlockEntity distributor) {
        if (level.isClientSide || level.getGameTime() % WORK_INTERVAL != 0L) {
            return;
        }

        if (!drawOneEnergyUnit(level, pos)) {
            return;
        }

        AABB oxygenZone = new AABB(pos).inflate(RADIUS);
        double centerX = pos.getX() + 0.5D;
        double centerY = pos.getY() + 0.5D;
        double centerZ = pos.getZ() + 0.5D;
        for (Player player : level.getEntitiesOfClass(Player.class, oxygenZone)) {
            if (!player.isSpectator()
                    && player.distanceToSqr(centerX, centerY, centerZ) <= (double) RADIUS * RADIUS) {
                player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING,
                        EFFECT_DURATION, 0, true, false, true));
            }
        }

        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.END_ROD,
                    pos.getX() + 0.5D, pos.getY() + 1.15D, pos.getZ() + 0.5D,
                    2, 0.22D, 0.08D, 0.22D, 0.005D);
        }

    }

    private static boolean drawOneEnergyUnit(Level level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            BlockEntity adjacent = level.getBlockEntity(pos.relative(direction));
            if (adjacent instanceof SolarPanelBlockEntity solar && solar.extractEnergy(1)) {
                return true;
            }
        }
        return false;
    }

}
