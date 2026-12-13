package org.avro.spwgps.client.ui;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.avro.spwgps.SpwGpsClient;
import org.avro.spwgps.config.GpsConfig;
import org.avro.spwgps.ui.GpsComponents;

public class NavigationHud {

    public static final Identifier HUD_ID = Identifier.fromNamespaceAndPath(SpwGpsClient.MOD_ID, "navigation_hud");

    public static void register() {
        HudElementRegistry.addLast(HUD_ID, NavigationHud::render);
    }

    private static void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        if (!SpwGpsClient.shouldShowHud()) {
            return;
        }

        Minecraft client = Minecraft.getInstance();
        LocalPlayer player = client.player;
        Font font = client.font;
        GpsConfig config = GpsConfig.INSTANCE;

        if (player == null || font == null || config == null) {
            return;
        }

        double x = player.getX();
        double z = player.getZ();
        SpwGpsClient.Thread thread = SpwGpsClient.getThread(x, z);
        if (thread == null) {
            return;
        }

        Component text = thread.getText(x, z);
        int textWidth = font.width(text);
        int textHeight = font.lineHeight;

        int padX = 6;
        int padY = 3;
        int panelWidth = textWidth + padX * 2;
        int panelHeight = textHeight + padY * 2;

        int screenWidth = graphics.guiWidth();
        int screenHeight = graphics.guiHeight();

        int maxX = Math.max(0, screenWidth - panelWidth);
        int maxY = Math.max(0, screenHeight - panelHeight);

        int posX = (int) Math.round((config.navbarX / 100.0) * maxX);
        int posY = (int) Math.round((config.navbarY / 100.0) * maxY);

        GpsComponents.drawPanel(graphics, posX, posY, panelWidth, panelHeight);
        graphics.text(font, text, posX + padX, posY + padY, 0xFFFFFFFF, true);
    }
}