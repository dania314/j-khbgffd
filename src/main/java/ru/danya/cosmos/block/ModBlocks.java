package ru.danya.cosmos.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import ru.danya.cosmos.CosmosMod;
import ru.danya.cosmos.sound.ModSounds;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CosmosMod.MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CosmosMod.MOD_ID);

    public static final DeferredBlock<Block> LUNAR_STONE = BLOCKS.registerSimpleBlock(
            "lunar_stone",
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.7F, 6.0F)
                    .sound(SoundType.STONE));

    public static final DeferredBlock<Block> LUNAR_BRICKS = BLOCKS.registerSimpleBlock(
            "lunar_bricks",
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(2.2F, 7.0F)
                    .sound(SoundType.STONE));

    public static final DeferredBlock<Block> METEORITE_ORE = BLOCKS.registerSimpleBlock(
            "meteorite_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.2F, 8.0F)
                    .sound(SoundType.STONE));

    public static final DeferredBlock<Block> METEORITE_BLOCK = BLOCKS.registerSimpleBlock(
            "meteorite_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 12.0F)
                    .sound(SoundType.METAL));

    public static final DeferredBlock<Block> STATION_HULL = BLOCKS.registerSimpleBlock(
            "station_hull",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).strength(4.2F, 10.0F)
                    .sound(SoundType.METAL));

    public static final DeferredBlock<AirlockFrameBlock> AIRLOCK_FRAME = BLOCKS.register(
            "airlock_frame",
            () -> new AirlockFrameBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL).strength(3.8F, 9.0F).sound(SoundType.METAL)));

    public static final DeferredBlock<Block> OXYGEN_TANK = BLOCKS.registerSimpleBlock(
            "oxygen_tank",
            BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0F, 8.0F)
                    .sound(SoundType.METAL).lightLevel(state -> 4));

    public static final DeferredBlock<Block> SPACE_FRAME = BLOCKS.registerSimpleBlock(
            "space_frame",
            BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.5F, 8.0F)
                    .sound(SoundType.METAL));

    public static final DeferredBlock<Block> STAR_GLASS = BLOCKS.registerSimpleBlock(
            "star_glass",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).strength(0.4F)
                    .sound(SoundType.GLASS).noOcclusion());

    public static final DeferredBlock<MagneticLandingPadBlock> MAGNETIC_LANDING_PAD = BLOCKS.register(
            "magnetic_landing_pad",
            () -> new MagneticLandingPadBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL).strength(3.0F, 8.0F)
                    .sound(SoundType.METAL)));

    public static final DeferredItem<BlockItem> LUNAR_STONE_ITEM = ITEMS.registerSimpleBlockItem("lunar_stone", LUNAR_STONE);
    public static final DeferredItem<BlockItem> LUNAR_BRICKS_ITEM = ITEMS.registerSimpleBlockItem("lunar_bricks", LUNAR_BRICKS);
    public static final DeferredItem<BlockItem> METEORITE_ORE_ITEM = ITEMS.registerSimpleBlockItem("meteorite_ore", METEORITE_ORE);
    public static final DeferredItem<BlockItem> METEORITE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("meteorite_block", METEORITE_BLOCK);
    public static final DeferredItem<BlockItem> STATION_HULL_ITEM = ITEMS.registerSimpleBlockItem("station_hull", STATION_HULL);
    public static final DeferredItem<BlockItem> AIRLOCK_FRAME_ITEM = ITEMS.registerSimpleBlockItem("airlock_frame", AIRLOCK_FRAME);
    public static final DeferredItem<BlockItem> OXYGEN_TANK_ITEM = ITEMS.registerSimpleBlockItem("oxygen_tank", OXYGEN_TANK);
    public static final DeferredItem<BlockItem> SPACE_FRAME_ITEM = ITEMS.registerSimpleBlockItem("space_frame", SPACE_FRAME);
    public static final DeferredItem<BlockItem> STAR_GLASS_ITEM = ITEMS.registerSimpleBlockItem("star_glass", STAR_GLASS);
    public static final DeferredBlock<SolarPanelBlock> SOLAR_PANEL = BLOCKS.register(
            "solar_panel", () -> new SolarPanelBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE).strength(2.5F, 6.0F)
                    .sound(SoundType.METAL).lightLevel(state -> 3)));

    public static final DeferredBlock<OxygenDistributorBlock> OXYGEN_DISTRIBUTOR = BLOCKS.register(
            "oxygen_distributor", () -> new OxygenDistributorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL).strength(3.0F, 7.0F)
                    .sound(SoundType.METAL).lightLevel(state -> 5)));

    public static final DeferredItem<BlockItem> SOLAR_PANEL_ITEM = ITEMS.registerSimpleBlockItem("solar_panel", SOLAR_PANEL);
    public static final DeferredItem<BlockItem> OXYGEN_DISTRIBUTOR_ITEM = ITEMS.registerSimpleBlockItem("oxygen_distributor", OXYGEN_DISTRIBUTOR);

    public static final DeferredItem<BlockItem> MAGNETIC_LANDING_PAD_ITEM = ITEMS.registerSimpleBlockItem("magnetic_landing_pad", MAGNETIC_LANDING_PAD);


    // COSMOS original industrial machines (no Create blocks are copied or replaced).
    public static final DeferredBlock<MachineBlock> METEORITE_CRUSHER = machine("meteorite_crusher", ModSounds.CRUSHER, "message.cosmos.machine.crusher");
    public static final DeferredBlock<MachineBlock> ORE_SEPARATOR = machine("ore_separator", ModSounds.SEPARATOR, "message.cosmos.machine.separator");
    public static final DeferredBlock<MachineBlock> ALLOY_FURNACE = machine("alloy_furnace", ModSounds.FURNACE, "message.cosmos.machine.furnace");
    public static final DeferredBlock<MachineBlock> PLATE_PRESS = machine("plate_press", ModSounds.PRESS, "message.cosmos.machine.press");
    public static final DeferredBlock<MachineBlock> AUTO_ASSEMBLER = machine("auto_assembler", ModSounds.ASSEMBLER, "message.cosmos.machine.assembler");
    public static final DeferredBlock<MachineBlock> SOLAR_TRACKER = machine("solar_tracker", ModSounds.SOLAR_TRACKER, "message.cosmos.machine.solar_tracker");
    public static final DeferredBlock<MachineBlock> ENERGY_BANK = machine("energy_bank", ModSounds.ENERGY_BANK, "message.cosmos.machine.energy_bank");
    public static final DeferredBlock<MachineBlock> OXYGEN_CONDENSER = machine("oxygen_condenser", ModSounds.CONDENSER, "message.cosmos.machine.condenser");
    public static final DeferredBlock<MachineBlock> AIRLOCK_CONTROLLER = machine("airlock_controller", ModSounds.AIRLOCK_CONTROLLER, "message.cosmos.machine.airlock");
    public static final DeferredBlock<MachineBlock> DOCKING_CLAMP = machine(
            "docking_clamp", ModSounds.DOCKING_CLAMP, ModSounds.DOCKING, "message.cosmos.machine.clamp");
    public static final DeferredBlock<MachineBlock> ROCKET_ASSEMBLER = machine("rocket_assembler", ModSounds.ROCKET_ASSEMBLER, "message.cosmos.machine.rocket_assembler");
    public static final DeferredBlock<MachineBlock> STELLAR_FUEL_REFINERY = machine("stellar_fuel_refinery", ModSounds.FUEL_REFINERY, "message.cosmos.machine.fuel_refinery");
    public static final DeferredBlock<MachineBlock> ORBITAL_ROCKET = machine(
            "orbital_rocket", ModSounds.ROCKET_LAUNCH, ModSounds.ROCKET_LANDING, "message.cosmos.rocket.ready");

    // Realistic space-program production chain: COSMOS-owned blocks.
    public static final DeferredBlock<MachineBlock> SEISMIC_SCANNER = machine("seismic_scanner", ModSounds.SEISMIC_SCANNER, "message.cosmos.machine.seismic_scanner");
    public static final DeferredBlock<MachineBlock> QUARRY_DRILL = machine("quarry_drill", ModSounds.QUARRY_DRILL, "message.cosmos.machine.quarry_drill");
    public static final DeferredBlock<MachineBlock> DEEP_MINEHEAD = machine("deep_minehead", ModSounds.DEEP_MINEHEAD, "message.cosmos.machine.deep_minehead");
    public static final DeferredBlock<MachineBlock> OIL_PUMPJACK = machine("oil_pumpjack", ModSounds.OIL_PUMPJACK, "message.cosmos.machine.oil_pumpjack");
    public static final DeferredBlock<MachineBlock> GAS_WELLHEAD = machine("gas_wellhead", ModSounds.GAS_WELLHEAD, "message.cosmos.machine.gas_wellhead");
    public static final DeferredBlock<MachineBlock> WATER_PUMP = machine("water_pump", ModSounds.WATER_PUMP, "message.cosmos.machine.water_pump");
    public static final DeferredBlock<MachineBlock> ATMOSPHERE_INTAKE = machine("atmosphere_intake", ModSounds.ATMOSPHERE_INTAKE, "message.cosmos.machine.atmosphere_intake");
    public static final DeferredBlock<MachineBlock> ORE_WASHER = machine("ore_washer", ModSounds.ORE_WASHER, "message.cosmos.machine.ore_washer");
    public static final DeferredBlock<MachineBlock> BLAST_FURNACE = machine("blast_furnace", ModSounds.BLAST_FURNACE, "message.cosmos.machine.blast_furnace");
    public static final DeferredBlock<MachineBlock> ARC_FURNACE = machine("arc_furnace", ModSounds.ARC_FURNACE, "message.cosmos.machine.arc_furnace");
    public static final DeferredBlock<MachineBlock> ALUMINA_PLANT = machine("alumina_plant", ModSounds.ALUMINA_PLANT, "message.cosmos.machine.alumina_plant");
    public static final DeferredBlock<MachineBlock> ELECTROLYZER = machine("electrolyzer", ModSounds.ELECTROLYZER, "message.cosmos.machine.electrolyzer");
    public static final DeferredBlock<MachineBlock> TITANIUM_REACTOR = machine("titanium_reactor", ModSounds.TITANIUM_REACTOR, "message.cosmos.machine.titanium_reactor");
    public static final DeferredBlock<MachineBlock> ROLLING_MILL = machine("rolling_mill", ModSounds.ROLLING_MILL, "message.cosmos.machine.rolling_mill");
    public static final DeferredBlock<MachineBlock> FOUNDRY = machine("foundry", ModSounds.FOUNDRY, "message.cosmos.machine.foundry");
    public static final DeferredBlock<MachineBlock> OIL_REFINERY = machine("oil_refinery", ModSounds.OIL_REFINERY, "message.cosmos.machine.oil_refinery");
    public static final DeferredBlock<MachineBlock> GAS_PROCESSOR = machine("gas_processor", ModSounds.GAS_PROCESSOR, "message.cosmos.machine.gas_processor");
    public static final DeferredBlock<MachineBlock> CRYOGENIC_PLANT = machine("cryogenic_plant", ModSounds.CRYOGENIC_PLANT, "message.cosmos.machine.cryogenic_plant");
    public static final DeferredBlock<MachineBlock> SILICON_PURIFIER = machine("silicon_purifier", ModSounds.SILICON_PURIFIER, "message.cosmos.machine.silicon_purifier");
    public static final DeferredBlock<MachineBlock> CHIP_FABRICATOR = machine("chip_fabricator", ModSounds.CHIP_FABRICATOR, "message.cosmos.machine.chip_fabricator");
    public static final DeferredBlock<MachineBlock> PCB_PLANT = machine("pcb_plant", ModSounds.PCB_PLANT, "message.cosmos.machine.pcb_plant");
    public static final DeferredBlock<MachineBlock> AVIONICS_LAB = machine("avionics_lab", ModSounds.AVIONICS_LAB, "message.cosmos.machine.avionics_lab");
    public static final DeferredBlock<MachineBlock> BATTERY_FACTORY = machine("battery_factory", ModSounds.BATTERY_FACTORY, "message.cosmos.machine.battery_factory");
    public static final DeferredBlock<MachineBlock> COMPOSITE_AUTOCLAVE = machine("composite_autoclave", ModSounds.COMPOSITE_AUTOCLAVE, "message.cosmos.machine.composite_autoclave");
    public static final DeferredBlock<MachineBlock> CERAMIC_KILN = machine("ceramic_kiln", ModSounds.CERAMIC_KILN, "message.cosmos.machine.ceramic_kiln");
    public static final DeferredBlock<MachineBlock> CNC_MILL = machine("cnc_mill", ModSounds.CNC_MILL, "message.cosmos.machine.cnc_mill");
    public static final DeferredBlock<MachineBlock> METAL_PRINTER = machine("metal_printer", ModSounds.METAL_PRINTER, "message.cosmos.machine.metal_printer");
    public static final DeferredBlock<MachineBlock> TANK_WELDER = machine("tank_welder", ModSounds.TANK_WELDER, "message.cosmos.machine.tank_welder");
    public static final DeferredBlock<MachineBlock> ENGINE_ASSEMBLY = machine("engine_assembly", ModSounds.ENGINE_ASSEMBLY, "message.cosmos.machine.engine_assembly");
    public static final DeferredBlock<MachineBlock> ENGINE_TEST_STAND = machine("engine_test_stand", ModSounds.ENGINE_TEST_STAND, "message.cosmos.machine.engine_test_stand");
    public static final DeferredBlock<MachineBlock> VERTICAL_ASSEMBLY_HALL = machine("vertical_assembly_hall", ModSounds.VERTICAL_ASSEMBLY_HALL, "message.cosmos.machine.vertical_assembly_hall");
    public static final DeferredBlock<MachineBlock> ROCKET_TRANSPORTER = machine("rocket_transporter", ModSounds.ROCKET_TRANSPORTER, "message.cosmos.machine.rocket_transporter");
    public static final DeferredBlock<MachineBlock> LAUNCH_TABLE = machine("launch_table", ModSounds.LAUNCH_TABLE, "message.cosmos.machine.launch_table");
    public static final DeferredBlock<MachineBlock> SERVICE_TOWER = machine("service_tower", ModSounds.SERVICE_TOWER, "message.cosmos.machine.service_tower");
    public static final DeferredBlock<MachineBlock> CRYOGENIC_STORAGE = machine("cryogenic_storage", ModSounds.CRYOGENIC_STORAGE, "message.cosmos.machine.cryogenic_storage");
    public static final DeferredBlock<MachineBlock> DELUGE_SYSTEM = machine("deluge_system", ModSounds.DELUGE_SYSTEM, "message.cosmos.machine.deluge_system");
    public static final DeferredBlock<MachineBlock> FLAME_TRENCH = machine("flame_trench", ModSounds.FLAME_TRENCH, "message.cosmos.machine.flame_trench");
    public static final DeferredBlock<MachineBlock> MISSION_CONTROL = machine("mission_control", ModSounds.MISSION_CONTROL, "message.cosmos.machine.mission_control");
    public static final DeferredBlock<MachineBlock> TRACKING_RADAR = machine("tracking_radar", ModSounds.TRACKING_RADAR, "message.cosmos.machine.tracking_radar");

    private static DeferredBlock<MachineBlock> machine(String id,
            net.neoforged.neoforge.registries.DeferredHolder<net.minecraft.sounds.SoundEvent, net.minecraft.sounds.SoundEvent> sound,
            String status) {
        return machine(id, sound, sound, status);
    }

    private static DeferredBlock<MachineBlock> machine(String id,
            net.neoforged.neoforge.registries.DeferredHolder<net.minecraft.sounds.SoundEvent, net.minecraft.sounds.SoundEvent> sound,
            net.neoforged.neoforge.registries.DeferredHolder<net.minecraft.sounds.SoundEvent, net.minecraft.sounds.SoundEvent> alternateSound,
            String status) {
        DeferredBlock<MachineBlock> block = BLOCKS.register(id, () -> new MachineBlock(
                BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(4.0F, 10.0F)
                        .sound(SoundType.METAL).lightLevel(state -> id.equals("alloy_furnace") ? 8 : 0),
                sound, alternateSound, status));
        ITEMS.registerSimpleBlockItem(id, block);
        return block;
    }

    private ModBlocks() {
    }
}
