package ru.danya.cosmos.item;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import ru.danya.cosmos.CosmosMod;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CosmosMod.MOD_ID);

    public static final DeferredItem<Item> RAW_METEORITE = ITEMS.registerSimpleItem("raw_meteorite");
    public static final DeferredItem<Item> METEORITE_DUST = ITEMS.registerSimpleItem("meteorite_dust");
    public static final DeferredItem<Item> METEORITE_INGOT = ITEMS.registerSimpleItem("meteorite_ingot");
    public static final DeferredItem<Item> STARSTEEL_INGOT = ITEMS.registerSimpleItem("starsteel_ingot");
    public static final DeferredItem<Item> LUNAR_CRYSTAL = ITEMS.registerSimpleItem("lunar_crystal");
    public static final DeferredItem<Item> STELLAR_CORE = ITEMS.registerSimpleItem("stellar_core");
    public static final DeferredItem<Item> STELLAR_FUEL_CELL = ITEMS.registerSimpleItem("stellar_fuel_cell");
    public static final DeferredItem<Item> SPACE_FRAME_PLATE = ITEMS.registerSimpleItem("space_frame_plate");
    public static final DeferredItem<OxygenCellItem> OXYGEN_CELL = ITEMS.register(
            "oxygen_cell", () -> new OxygenCellItem(new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> IRON_CONCENTRATE = ITEMS.registerSimpleItem("iron_concentrate");
    public static final DeferredItem<Item> COPPER_CONCENTRATE = ITEMS.registerSimpleItem("copper_concentrate");
    public static final DeferredItem<Item> ALUMINA_POWDER = ITEMS.registerSimpleItem("alumina_powder");
    public static final DeferredItem<Item> TITANIUM_SPONGE = ITEMS.registerSimpleItem("titanium_sponge");
    public static final DeferredItem<Item> STAR_ALLOY_INGOT = ITEMS.registerSimpleItem("star_alloy_ingot");
    public static final DeferredItem<Item> COMPOSITE_PANEL = ITEMS.registerSimpleItem("composite_panel");
    public static final DeferredItem<Item> THERMAL_TILE = ITEMS.registerSimpleItem("thermal_tile");
    public static final DeferredItem<Item> SILICON_WAFER = ITEMS.registerSimpleItem("silicon_wafer");
    public static final DeferredItem<Item> MICROCHIP = ITEMS.registerSimpleItem("microchip");
    public static final DeferredItem<Item> PRINTED_CIRCUIT_BOARD = ITEMS.registerSimpleItem("printed_circuit_board");
    public static final DeferredItem<Item> FLIGHT_COMPUTER = ITEMS.registerSimpleItem("flight_computer");
    public static final DeferredItem<Item> BATTERY_PACK = ITEMS.registerSimpleItem("battery_pack");
    public static final DeferredItem<Item> CRYOGENIC_CELL = ITEMS.registerSimpleItem("cryogenic_cell");
    public static final DeferredItem<Item> ENGINE_MODULE = ITEMS.registerSimpleItem("engine_module");
    public static final DeferredItem<Item> FUEL_TANK_MODULE = ITEMS.registerSimpleItem("fuel_tank_module");
    public static final DeferredItem<Item> PAYLOAD_FAIRING = ITEMS.registerSimpleItem("payload_fairing");
    public static final DeferredItem<Item> ROCKET_STAGE_MODULE = ITEMS.registerSimpleItem("rocket_stage_module");
    public static final DeferredItem<Item> LAUNCH_VEHICLE_CORE = ITEMS.registerSimpleItem("launch_vehicle_core");

    private ModItems() {
    }
}
