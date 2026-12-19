package ru.danya.cosmos.sound;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import ru.danya.cosmos.CosmosMod;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, CosmosMod.MOD_ID);
    public static final DeferredHolder<SoundEvent, SoundEvent> ROCKET_LAUNCH = sound("rocket_launch");
    public static final DeferredHolder<SoundEvent, SoundEvent> ROCKET_LANDING = sound("rocket_landing");
    public static final DeferredHolder<SoundEvent, SoundEvent> DOCKING = sound("docking");
    public static final DeferredHolder<SoundEvent, SoundEvent> CRUSHER = sound("crusher");
    public static final DeferredHolder<SoundEvent, SoundEvent> SEPARATOR = sound("separator");
    public static final DeferredHolder<SoundEvent, SoundEvent> FURNACE = sound("furnace");
    public static final DeferredHolder<SoundEvent, SoundEvent> PRESS = sound("press");
    public static final DeferredHolder<SoundEvent, SoundEvent> ASSEMBLER = sound("assembler");
    public static final DeferredHolder<SoundEvent, SoundEvent> SOLAR_TRACKER = sound("solar_tracker");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENERGY_BANK = sound("energy_bank");
    public static final DeferredHolder<SoundEvent, SoundEvent> CONDENSER = sound("condenser");
    public static final DeferredHolder<SoundEvent, SoundEvent> AIRLOCK_CONTROLLER = sound("airlock_controller");
    public static final DeferredHolder<SoundEvent, SoundEvent> DOCKING_CLAMP = sound("docking_clamp");
    public static final DeferredHolder<SoundEvent, SoundEvent> ROCKET_ASSEMBLER = sound("rocket_assembler");
    public static final DeferredHolder<SoundEvent, SoundEvent> FUEL_REFINERY = sound("fuel_refinery");

    public static final DeferredHolder<SoundEvent, SoundEvent> SEISMIC_SCANNER = sound("seismic_scanner");
    public static final DeferredHolder<SoundEvent, SoundEvent> QUARRY_DRILL = sound("quarry_drill");
    public static final DeferredHolder<SoundEvent, SoundEvent> DEEP_MINEHEAD = sound("deep_minehead");
    public static final DeferredHolder<SoundEvent, SoundEvent> OIL_PUMPJACK = sound("oil_pumpjack");
    public static final DeferredHolder<SoundEvent, SoundEvent> GAS_WELLHEAD = sound("gas_wellhead");
    public static final DeferredHolder<SoundEvent, SoundEvent> WATER_PUMP = sound("water_pump");
    public static final DeferredHolder<SoundEvent, SoundEvent> ATMOSPHERE_INTAKE = sound("atmosphere_intake");
    public static final DeferredHolder<SoundEvent, SoundEvent> ORE_WASHER = sound("ore_washer");
    public static final DeferredHolder<SoundEvent, SoundEvent> BLAST_FURNACE = sound("blast_furnace");
    public static final DeferredHolder<SoundEvent, SoundEvent> ARC_FURNACE = sound("arc_furnace");
    public static final DeferredHolder<SoundEvent, SoundEvent> ALUMINA_PLANT = sound("alumina_plant");
    public static final DeferredHolder<SoundEvent, SoundEvent> ELECTROLYZER = sound("electrolyzer");
    public static final DeferredHolder<SoundEvent, SoundEvent> TITANIUM_REACTOR = sound("titanium_reactor");
    public static final DeferredHolder<SoundEvent, SoundEvent> ROLLING_MILL = sound("rolling_mill");
    public static final DeferredHolder<SoundEvent, SoundEvent> FOUNDRY = sound("foundry");
    public static final DeferredHolder<SoundEvent, SoundEvent> OIL_REFINERY = sound("oil_refinery");
    public static final DeferredHolder<SoundEvent, SoundEvent> GAS_PROCESSOR = sound("gas_processor");
    public static final DeferredHolder<SoundEvent, SoundEvent> CRYOGENIC_PLANT = sound("cryogenic_plant");
    public static final DeferredHolder<SoundEvent, SoundEvent> SILICON_PURIFIER = sound("silicon_purifier");
    public static final DeferredHolder<SoundEvent, SoundEvent> CHIP_FABRICATOR = sound("chip_fabricator");
    public static final DeferredHolder<SoundEvent, SoundEvent> PCB_PLANT = sound("pcb_plant");
    public static final DeferredHolder<SoundEvent, SoundEvent> AVIONICS_LAB = sound("avionics_lab");
    public static final DeferredHolder<SoundEvent, SoundEvent> BATTERY_FACTORY = sound("battery_factory");
    public static final DeferredHolder<SoundEvent, SoundEvent> COMPOSITE_AUTOCLAVE = sound("composite_autoclave");
    public static final DeferredHolder<SoundEvent, SoundEvent> CERAMIC_KILN = sound("ceramic_kiln");
    public static final DeferredHolder<SoundEvent, SoundEvent> CNC_MILL = sound("cnc_mill");
    public static final DeferredHolder<SoundEvent, SoundEvent> METAL_PRINTER = sound("metal_printer");
    public static final DeferredHolder<SoundEvent, SoundEvent> TANK_WELDER = sound("tank_welder");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENGINE_ASSEMBLY = sound("engine_assembly");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENGINE_TEST_STAND = sound("engine_test_stand");
    public static final DeferredHolder<SoundEvent, SoundEvent> VERTICAL_ASSEMBLY_HALL = sound("vertical_assembly_hall");
    public static final DeferredHolder<SoundEvent, SoundEvent> ROCKET_TRANSPORTER = sound("rocket_transporter");
    public static final DeferredHolder<SoundEvent, SoundEvent> LAUNCH_TABLE = sound("launch_table");
    public static final DeferredHolder<SoundEvent, SoundEvent> SERVICE_TOWER = sound("service_tower");
    public static final DeferredHolder<SoundEvent, SoundEvent> CRYOGENIC_STORAGE = sound("cryogenic_storage");
    public static final DeferredHolder<SoundEvent, SoundEvent> DELUGE_SYSTEM = sound("deluge_system");
    public static final DeferredHolder<SoundEvent, SoundEvent> FLAME_TRENCH = sound("flame_trench");
    public static final DeferredHolder<SoundEvent, SoundEvent> MISSION_CONTROL = sound("mission_control");
    public static final DeferredHolder<SoundEvent, SoundEvent> TRACKING_RADAR = sound("tracking_radar");

    private static DeferredHolder<SoundEvent, SoundEvent> sound(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(CosmosMod.MOD_ID, name);
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }
    private ModSounds() {}
}
