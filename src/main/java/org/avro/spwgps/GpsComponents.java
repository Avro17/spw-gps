package org.avro.spwgps.ui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.avro.spwgps.SpwGpsClient;
import org.avro.spwgps.config.GpsConfig;

public class GpsComponents {

    public static void drawPanel(GuiGraphicsExtractor graphics, int x, int y, int width, int height) {
        try {
            if (!SpwGpsClient.shouldShowHud()) {
                return;
            }

            GpsConfig config = GpsConfig.INSTANCE;
            int color = (config != null && config.navbarColor != null)
                    ? config.navbarColor.getRGB()
                    : 0x80000000;

            graphics.fill(x, y, x + width, y + height, color);
        } catch (Exception e) {
            graphics.fill(x, y, x + width, y + height, 0x80000000);
        }
    }
}