package ru.danya.cosmos.block;

import java.util.Map;
import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.registries.DeferredHolder;
import ru.danya.cosmos.item.ModItems;

/**
 * COSMOS multiblock controller. Build a 3x3x3 hollow shell from COSMOS Space Frames,
 * leaving the controller in the centre. Right-click with an input item to process it.
 */
public class MachineBlock extends Block {
    private final Supplier<SoundEvent> machineSound;
    private final String statusKey;
    private final Supplier<SoundEvent> alternateSound;

    private record Process(Supplier<Item> input, int count, Supplier<Item> output, int outputCount) { }

    private static final Map<String, Process> PROCESSES = Map.ofEntries(
            entry("meteorite_crusher", Items.RAW_IRON, 1, ModItems.METEORITE_DUST, 1),
            entry("ore_separator", ModItems.METEORITE_DUST, 1, ModItems.METEORITE_INGOT, 1),
            entry("alloy_furnace", ModItems.METEORITE_INGOT, 2, ModItems.STARSTEEL_INGOT, 1),
            entry("plate_press", ModItems.STARSTEEL_INGOT, 1, ModItems.SPACE_FRAME_PLATE, 2),
            entry("ore_washer", Items.RAW_COPPER, 1, ModItems.COPPER_CONCENTRATE, 2),
            entry("blast_furnace", ModItems.IRON_CONCENTRATE, 1, Items.IRON_INGOT, 2),
            entry("alumina_plant", Items.RAW_IRON, 2, ModItems.ALUMINA_POWDER, 1),
            entry("titanium_reactor", Items.RAW_GOLD, 2, ModItems.TITANIUM_SPONGE, 1),
            entry("rolling_mill", ModItems.STAR_ALLOY_INGOT, 1, ModItems.SPACE_FRAME_PLATE, 3),
            entry("foundry", ModItems.STARSTEEL_INGOT, 2, ModItems.STAR_ALLOY_INGOT, 1),
            entry("silicon_purifier", Items.QUARTZ, 2, ModItems.SILICON_WAFER, 1),
            entry("chip_fabricator", ModItems.SILICON_WAFER, 1, ModItems.MICROCHIP, 2),
            entry("pcb_plant", ModItems.MICROCHIP, 1, ModItems.PRINTED_CIRCUIT_BOARD, 1),
            entry("avionics_lab", ModItems.PRINTED_CIRCUIT_BOARD, 2, ModItems.FLIGHT_COMPUTER, 1),
            entry("battery_factory", Items.REDSTONE, 4, ModItems.BATTERY_PACK, 1),
            entry("composite_autoclave", Items.STRING, 4, ModItems.COMPOSITE_PANEL, 1),
            entry("ceramic_kiln", Items.CLAY_BALL, 4, ModItems.THERMAL_TILE, 2),
            entry("metal_printer", ModItems.STAR_ALLOY_INGOT, 1, ModItems.ENGINE_MODULE, 1),
            entry("tank_welder", ModItems.SPACE_FRAME_PLATE, 4, ModItems.FUEL_TANK_MODULE, 1),
            entry("engine_assembly", ModItems.ENGINE_MODULE, 1, ModItems.ROCKET_STAGE_MODULE, 1),
            entry("rocket_assembler", ModItems.ROCKET_STAGE_MODULE, 1, ModItems.LAUNCH_VEHICLE_CORE, 1),
            entry("stellar_fuel_refinery", Items.BLAZE_POWDER, 2, ModItems.STELLAR_FUEL_CELL, 1),
            entry("cryogenic_plant", Items.ICE, 4, ModItems.CRYOGENIC_CELL, 1),
            entry("auto_assembler", ModItems.FLIGHT_COMPUTER, 1, ModItems.LAUNCH_VEHICLE_CORE, 1)
    );

    private static Map.Entry<String, Process> entry(String id, Item input, int count, DeferredHolder<Item, ? extends Item> output, int outputCount) {
        return Map.entry(id, new Process(() -> input, count, output::get, outputCount));
    }

    private static Map.Entry<String, Process> entry(String id, DeferredHolder<Item, ? extends Item> input, int count,
                                                    DeferredHolder<Item, ? extends Item> output, int outputCount) {
        return Map.entry(id, new Process(input::get, count, output::get, outputCount));
    }

    private static Map.Entry<String, Process> entry(String id, DeferredHolder<Item, ? extends Item> input, int count,
                                                    Item output, int outputCount) {
        return Map.entry(id, new Process(input::get, count, () -> output, outputCount));
    }

    public MachineBlock(BlockBehaviour.Properties properties, Supplier<SoundEvent> machineSound, String statusKey) {
        this(properties, machineSound, machineSound, statusKey);
    }

    public MachineBlock(BlockBehaviour.Properties properties, Supplier<SoundEvent> machineSound,
                        Supplier<SoundEvent> alternateSound, String statusKey) {
        super(properties);
        this.machineSound = machineSound;
        this.alternateSound = alternateSound;
        this.statusKey = statusKey;
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        boolean valid = validateHull(level, pos);
        SoundEvent sound = (player.isShiftKeyDown() ? alternateSound : machineSound).get();
        level.playSound(null, pos, sound, SoundSource.BLOCKS, valid ? 0.95F : 0.55F, valid ? 1.0F : 0.72F);
        if (valid) {
            player.displayClientMessage(Component.translatable("message.cosmos.multiblock.valid", Component.translatable(statusKey)), true);
        } else {
            player.displayClientMessage(Component.translatable("message.cosmos.multiblock.incomplete", countMissingHull(level, pos)), true);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack held, BlockState state, Level level, BlockPos pos,
                                          Player player, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide) return ItemInteractionResult.SUCCESS;
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(this);
        Process process = PROCESSES.get(key.getPath());
        if (process == null) {
            player.displayClientMessage(Component.translatable("message.cosmos.machine.no_recipe"), true);
            return ItemInteractionResult.CONSUME;
        }
        if (!validateHull(level, pos)) {
            player.displayClientMessage(Component.translatable("message.cosmos.machine.structure_required",
                    countMissingHull(level, pos)), true);
            level.playSound(null, pos, machineSound.get(), SoundSource.BLOCKS, 0.4F, 0.65F);
            return ItemInteractionResult.CONSUME;
        }
        ItemStack input = player.getItemInHand(hand);
        Item requiredInput = process.input().get();
        if (!input.is(requiredInput) || input.getCount() < process.count()) {
            player.displayClientMessage(Component.translatable("message.cosmos.machine.input_required",
                    process.count(), requiredInput.getDescription()), true);
            return ItemInteractionResult.CONSUME;
        }
        input.shrink(process.count());
        Item resultItem = process.output().get();
        ItemStack output = new ItemStack(resultItem, process.outputCount());
        if (!player.getInventory().add(output)) player.drop(output, false);
        level.playSound(null, pos, machineSound.get(), SoundSource.BLOCKS, 0.9F, 1.0F);
        level.levelEvent(2001, pos, Block.getId(state));
        player.displayClientMessage(Component.translatable("message.cosmos.machine.processed",
                process.outputCount(), resultItem.getDescription()), true);
        return ItemInteractionResult.CONSUME;
    }

    /** A complete 3x3x3 shell: 26 space-frame blocks surrounding this controller. */
    public static boolean validateHull(Level level, BlockPos controller) {
        for (int x = -1; x <= 1; x++) for (int y = -1; y <= 1; y++) for (int z = -1; z <= 1; z++) {
            if (x == 0 && y == 0 && z == 0) continue;
            if (!level.getBlockState(controller.offset(x, y, z)).is(ModBlocks.SPACE_FRAME.get())) return false;
        }
        return true;
    }

    private static int countMissingHull(Level level, BlockPos controller) {
        int missing = 0;
        for (int x = -1; x <= 1; x++) for (int y = -1; y <= 1; y++) for (int z = -1; z <= 1; z++) {
            if (x == 0 && y == 0 && z == 0) continue;
            if (!level.getBlockState(controller.offset(x, y, z)).is(ModBlocks.SPACE_FRAME.get())) missing++;
        }
        return missing;
    }
}
