package ru.danya.cosmos;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import ru.danya.cosmos.block.ModBlocks;
import ru.danya.cosmos.item.ModItems;
import ru.danya.cosmos.block.entity.ModBlockEntities;
import ru.danya.cosmos.sound.ModSounds;

@Mod(CosmosMod.MOD_ID)
public final class CosmosMod {
    public static final String MOD_ID = "cosmos";

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> COSMOS_TAB =
            CREATIVE_TABS.register("cosmos_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.cosmos.main"))
                    .withTabsBefore(CreativeModeTabs.INGREDIENTS)
                    .icon(() -> new ItemStack(ModItems.STELLAR_CORE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.RAW_METEORITE.get());
                        output.accept(ModItems.METEORITE_DUST.get());
                        output.accept(ModItems.METEORITE_INGOT.get());
                        output.accept(ModItems.STARSTEEL_INGOT.get());
                        output.accept(ModItems.LUNAR_CRYSTAL.get());
                        output.accept(ModItems.STELLAR_CORE.get());
                        output.accept(ModItems.STELLAR_FUEL_CELL.get());
                        output.accept(ModItems.SPACE_FRAME_PLATE.get());
                        output.accept(ModItems.OXYGEN_CELL.get());
                        output.accept(ModItems.IRON_CONCENTRATE.get());
                        output.accept(ModItems.COPPER_CONCENTRATE.get());
                        output.accept(ModItems.ALUMINA_POWDER.get());
                        output.accept(ModItems.TITANIUM_SPONGE.get());
                        output.accept(ModItems.STAR_ALLOY_INGOT.get());
                        output.accept(ModItems.COMPOSITE_PANEL.get());
                        output.accept(ModItems.THERMAL_TILE.get());
                        output.accept(ModItems.SILICON_WAFER.get());
                        output.accept(ModItems.MICROCHIP.get());
                        output.accept(ModItems.PRINTED_CIRCUIT_BOARD.get());
                        output.accept(ModItems.FLIGHT_COMPUTER.get());
                        output.accept(ModItems.BATTERY_PACK.get());
                        output.accept(ModItems.CRYOGENIC_CELL.get());
                        output.accept(ModItems.ENGINE_MODULE.get());
                        output.accept(ModItems.FUEL_TANK_MODULE.get());
                        output.accept(ModItems.PAYLOAD_FAIRING.get());
                        output.accept(ModItems.ROCKET_STAGE_MODULE.get());
                        output.accept(ModItems.LAUNCH_VEHICLE_CORE.get());


                        output.accept(ModBlocks.LUNAR_STONE_ITEM.get());
                        output.accept(ModBlocks.LUNAR_BRICKS_ITEM.get());
                        output.accept(ModBlocks.METEORITE_ORE_ITEM.get());
                        output.accept(ModBlocks.METEORITE_BLOCK_ITEM.get());
                        output.accept(ModBlocks.STATION_HULL_ITEM.get());
                        output.accept(ModBlocks.AIRLOCK_FRAME_ITEM.get());
                        output.accept(ModBlocks.OXYGEN_TANK_ITEM.get());
                        output.accept(ModBlocks.SPACE_FRAME_ITEM.get());
                        output.accept(ModBlocks.STAR_GLASS_ITEM.get());
                        output.accept(ModBlocks.MAGNETIC_LANDING_PAD_ITEM.get());
                        output.accept(ModBlocks.SOLAR_PANEL_ITEM.get());
                        output.accept(ModBlocks.OXYGEN_DISTRIBUTOR_ITEM.get());
                        output.accept(ModBlocks.METEORITE_CRUSHER.get());
                        output.accept(ModBlocks.ORE_SEPARATOR.get());
                        output.accept(ModBlocks.ALLOY_FURNACE.get());
                        output.accept(ModBlocks.PLATE_PRESS.get());
                        output.accept(ModBlocks.AUTO_ASSEMBLER.get());
                        output.accept(ModBlocks.SOLAR_TRACKER.get());
                        output.accept(ModBlocks.ENERGY_BANK.get());
                        output.accept(ModBlocks.OXYGEN_CONDENSER.get());
                        output.accept(ModBlocks.AIRLOCK_CONTROLLER.get());
                        output.accept(ModBlocks.DOCKING_CLAMP.get());
                        output.accept(ModBlocks.ROCKET_ASSEMBLER.get());
                        output.accept(ModBlocks.STELLAR_FUEL_REFINERY.get());
                        output.accept(ModBlocks.ORBITAL_ROCKET.get());
                        output.accept(ModBlocks.SEISMIC_SCANNER.get());
                        output.accept(ModBlocks.QUARRY_DRILL.get());
                        output.accept(ModBlocks.DEEP_MINEHEAD.get());
                        output.accept(ModBlocks.OIL_PUMPJACK.get());
                        output.accept(ModBlocks.GAS_WELLHEAD.get());
                        output.accept(ModBlocks.WATER_PUMP.get());
                        output.accept(ModBlocks.ATMOSPHERE_INTAKE.get());
                        output.accept(ModBlocks.ORE_WASHER.get());
                        output.accept(ModBlocks.BLAST_FURNACE.get());
                        output.accept(ModBlocks.ARC_FURNACE.get());
                        output.accept(ModBlocks.ALUMINA_PLANT.get());
                        output.accept(ModBlocks.ELECTROLYZER.get());
                        output.accept(ModBlocks.TITANIUM_REACTOR.get());
                        output.accept(ModBlocks.ROLLING_MILL.get());
                        output.accept(ModBlocks.FOUNDRY.get());
                        output.accept(ModBlocks.OIL_REFINERY.get());
                        output.accept(ModBlocks.GAS_PROCESSOR.get());
                        output.accept(ModBlocks.CRYOGENIC_PLANT.get());
                        output.accept(ModBlocks.SILICON_PURIFIER.get());
                        output.accept(ModBlocks.CHIP_FABRICATOR.get());
                        output.accept(ModBlocks.PCB_PLANT.get());
                        output.accept(ModBlocks.AVIONICS_LAB.get());
                        output.accept(ModBlocks.BATTERY_FACTORY.get());
                        output.accept(ModBlocks.COMPOSITE_AUTOCLAVE.get());
                        output.accept(ModBlocks.CERAMIC_KILN.get());
                        output.accept(ModBlocks.CNC_MILL.get());
                        output.accept(ModBlocks.METAL_PRINTER.get());
                        output.accept(ModBlocks.TANK_WELDER.get());
                        output.accept(ModBlocks.ENGINE_ASSEMBLY.get());
                        output.accept(ModBlocks.ENGINE_TEST_STAND.get());
                        output.accept(ModBlocks.VERTICAL_ASSEMBLY_HALL.get());
                        output.accept(ModBlocks.ROCKET_TRANSPORTER.get());
                        output.accept(ModBlocks.LAUNCH_TABLE.get());
                        output.accept(ModBlocks.SERVICE_TOWER.get());
                        output.accept(ModBlocks.CRYOGENIC_STORAGE.get());
                        output.accept(ModBlocks.DELUGE_SYSTEM.get());
                        output.accept(ModBlocks.FLAME_TRENCH.get());
                        output.accept(ModBlocks.MISSION_CONTROL.get());
                        output.accept(ModBlocks.TRACKING_RADAR.get());

                    })
                    .build());

    public CosmosMod(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlocks.ITEMS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);
        ModSounds.SOUNDS.register(modEventBus);
    }
}
