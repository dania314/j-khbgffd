package ru.danya.cosmos.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;
import ru.danya.cosmos.CosmosMod;
import ru.danya.cosmos.client.screen.QuestScreen;

/** Adds the COSMOS quest-book tab to the player's normal inventory screen. */
@EventBusSubscriber(modid = CosmosMod.MOD_ID, value = Dist.CLIENT)
public final class CosmosClientEvents {
    private CosmosClientEvents() {
    }

    @SubscribeEvent
    public static void onInventoryScreenInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof InventoryScreen inventoryScreen)) {
            return;
        }

        int x = event.getScreen().width / 2 - 84;
        int y = event.getScreen().height / 2 - 105;
        Button questButton = Button.builder(
                        Component.translatable("gui.cosmos.quests.button"),
                        button -> Minecraft.getInstance().setScreen(new QuestScreen(inventoryScreen)))
                .bounds(x, y, 76, 18)
                .build();
        event.addListener(questButton);
    }
}
