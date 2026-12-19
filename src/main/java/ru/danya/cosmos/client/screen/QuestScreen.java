package ru.danya.cosmos.client.screen;

import java.util.List;
import java.util.function.Supplier;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import ru.danya.cosmos.block.ModBlocks;
import ru.danya.cosmos.item.ModItems;

/** Client-side quest journal. Progress is calculated from the synced player inventory. */
public final class QuestScreen extends Screen {
    private static final int PANEL_WIDTH = 310;
    private static final int CARD_HEIGHT = 40;
    private static final int CARD_GAP = 4;

    private static final List<Quest> QUESTS = List.of(
            quest("lunar", objective(() -> ModBlocks.LUNAR_STONE_ITEM.get(), 8),
                    objective(() -> ModItems.LUNAR_CRYSTAL.get(), 2)),
            quest("meteorite", objective(() -> ModItems.RAW_METEORITE.get(), 4),
                    objective(() -> ModItems.METEORITE_DUST.get(), 8)),
            quest("metallurgy", objective(() -> ModItems.METEORITE_INGOT.get(), 4),
                    objective(() -> ModItems.STARSTEEL_INGOT.get(), 2)),
            quest("framework", objective(() -> ModBlocks.STATION_HULL_ITEM.get(), 4),
                    objective(() -> ModItems.SPACE_FRAME_PLATE.get(), 8)),
            quest("dome", objective(() -> ModBlocks.LUNAR_BRICKS_ITEM.get(), 16),
                    objective(() -> ModBlocks.STAR_GLASS_ITEM.get(), 8)),
            quest("power", objective(() -> ModBlocks.SOLAR_PANEL_ITEM.get(), 1),
                    objective(() -> ModBlocks.OXYGEN_DISTRIBUTOR_ITEM.get(), 1)),
            quest("life", objective(() -> ModItems.OXYGEN_CELL.get(), 4),
                    objective(() -> ModBlocks.OXYGEN_TANK_ITEM.get(), 1)),
            quest("landing", objective(() -> ModBlocks.MAGNETIC_LANDING_PAD_ITEM.get(), 1),
                    objective(() -> ModItems.STELLAR_CORE.get(), 1)),
            quest("airlock", objective(() -> ModBlocks.AIRLOCK_FRAME_ITEM.get(), 4),
                    objective(() -> ModBlocks.SPACE_FRAME_ITEM.get(), 8))
    );

    private final Screen parent;
    private int scrollOffset;

    public QuestScreen(Screen parent) {
        super(Component.translatable("gui.cosmos.quests.title"));
        this.parent = parent;
    }

    private static Quest quest(String id, Objective... objectives) {
        return new Quest(id, List.of(objectives));
    }

    private static Objective objective(Supplier<? extends ItemLike> item, int required) {
        return new Objective(item, required);
    }

    @Override
    protected void init() {
        int buttonY = this.height - 28;
        this.addRenderableWidget(Button.builder(Component.translatable("gui.cosmos.quests.back"),
                        button -> this.onClose())
                .bounds(this.width / 2 - 42, buttonY, 84, 20)
                .build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = 18;
        int bottom = this.height - 38;
        graphics.fill(left - 2, top - 2, left + PANEL_WIDTH + 2, bottom + 2, 0xFF07111E);
        graphics.fill(left, top, left + PANEL_WIDTH, bottom, 0xE91A2B3C);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 3, 0xFF42D6D0);

        graphics.drawCenteredString(this.font, this.title, this.width / 2, top + 10, 0xFFFFFFFF);
        graphics.drawCenteredString(this.font,
                Component.translatable("gui.cosmos.quests.subtitle"),
                this.width / 2, top + 25, 0xFF9CD7E4);

        Player player = Minecraft.getInstance().player;
        int completed = 0;
        if (player != null) {
            for (Quest quest : QUESTS) {
                if (getProgress(player, quest).complete()) {
                    completed++;
                }
            }
        }
        Component counter = Component.literal(completed + " / " + QUESTS.size())
                .append("  ")
                .append(Component.translatable("gui.cosmos.quests.complete"));
        graphics.drawString(this.font, counter, left + 12, top + 43, 0xFFB6C6D6);

        int listTop = top + 58;
        int listBottom = bottom - 25;
        int visible = Math.max(1, (listBottom - listTop) / (CARD_HEIGHT + CARD_GAP));
        int maxScroll = Math.max(0, QUESTS.size() - visible);
        scrollOffset = Math.max(0, Math.min(scrollOffset, maxScroll));

        for (int index = scrollOffset; index < Math.min(QUESTS.size(), scrollOffset + visible); index++) {
            int row = index - scrollOffset;
            int y = listTop + row * (CARD_HEIGHT + CARD_GAP);
            renderQuestCard(graphics, left + 9, y, PANEL_WIDTH - 18, QUESTS.get(index), player);
        }

        if (maxScroll > 0) {
            graphics.drawCenteredString(this.font,
                    Component.literal("▲ / ▼  " + (scrollOffset + 1) + "–" + Math.min(QUESTS.size(), scrollOffset + visible)
                            + " / " + QUESTS.size()),
                    this.width / 2, bottom - 17, 0xFF8EA7BD);
        }

        graphics.drawCenteredString(this.font,
                Component.translatable("gui.cosmos.quests.hint"),
                this.width / 2, bottom - 8, 0xFF9DAFBD);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private void renderQuestCard(GuiGraphics graphics, int x, int y, int width, Quest quest, Player player) {
        graphics.fill(x, y, x + width, y + CARD_HEIGHT, 0xFF22364A);
        graphics.fill(x, y, x + 3, y + CARD_HEIGHT, 0xFF3B8295);

        Component title = Component.translatable("gui.cosmos.quest." + quest.id() + ".title");
        Component description = Component.translatable("gui.cosmos.quest." + quest.id() + ".desc");
        graphics.drawString(this.font, title, x + 9, y + 5, 0xFFFFFFFF);
        graphics.drawString(this.font, description, x + 9, y + 17, 0xFFB9C9D7, false);

        Progress progress = player == null ? new Progress(0, quest.totalRequired(), false)
                : getProgress(player, quest);
        String progressText = Component.translatable("gui.cosmos.quests.progress",
                progress.current(), progress.required()).getString();
        graphics.drawString(this.font, progressText, x + 9, y + 27, 0xFFCEDAE4, false);

        int barX = x + width - 91;
        int barY = y + 31;
        int barWidth = 80;
        graphics.fill(barX, barY, barX + barWidth, barY + 5, 0xFF111B27);
        int fill = progress.required() <= 0 ? barWidth
                : (int) ((long) barWidth * progress.current() / progress.required());
        if (fill > 0) {
            graphics.fill(barX, barY, barX + fill, barY + 5,
                    progress.complete() ? 0xFF75D69A : 0xFF43C8D0);
        }
    }

    private Progress getProgress(Player player, Quest quest) {
        int current = 0;
        int required = 0;
        for (Objective objective : quest.objectives()) {
            Item item = objective.item().get().asItem();
            int amount = countItem(player.getInventory(), item);
            current += Math.min(amount, objective.required());
            required += objective.required();
        }
        return new Progress(current, required, current >= required);
    }

    private int countItem(Inventory inventory, Item item) {
        int count = 0;
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (!stack.isEmpty() && stack.is(item)) {
                count += stack.getCount();
            }
        }
        return count;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (scrollY != 0) {
            scrollOffset = Math.max(0, Math.min(QUESTS.size() - 1,
                    scrollOffset + (scrollY < 0 ? 1 : -1)));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public void onClose() {
        Minecraft.getInstance().setScreen(parent);
    }

    private record Objective(Supplier<? extends ItemLike> item, int required) {
    }

    private record Quest(String id, List<Objective> objectives) {
        int totalRequired() {
            return objectives.stream().mapToInt(Objective::required).sum();
        }
    }

    private record Progress(int current, int required, boolean complete) {
    }
}
