package org.avro.spwgps.ui;

import io.wispforest.owo.ui.core.Surface;
import io.wispforest.owo.ui.core.ParentUIComponent;
import io.wispforest.owo.ui.core.OwoUIGraphics;
import org.avro.spwgps.SpwGpsClient;
import org.avro.spwgps.config.GpsConfig;

public class GpsComponents {

    public static final Surface ROUNDED_PANEL = new Surface() {
        @Override
        public void draw(OwoUIGraphics context, ParentUIComponent component) {
            try {
                if (!SpwGpsClient.shouldShowHud()) {
                    return;
                }

                GpsConfig config = GpsConfig.INSTANCE;
                if (config == null || config.navbarColor == null) {
                    context.fill(0, 0, component.width(), component.height(), 0x80000000);
                    return;
                }

                int color = config.navbarColor.getRGB();
                drawRoundedRectangle(context, 0, 0, component.width(), component.height(), 5, color);
            } catch (Exception e) {
                context.fill(0, 0, component.width(), component.height(), 0x80000000);
            }
        }
    };

    public static final Surface SIMPLE_PANEL = ROUNDED_PANEL;

    private static void drawRoundedRectangle(OwoUIGraphics context, int x, int y, int width, int height, int radius, int color) {
        context.fill(x + radius, y, x + width - radius, y + height, color);
        context.fill(x, y + radius, x + width, y + height - radius, color);

        context.fill(x + radius, y + radius, x + radius + 1, y + radius + 1, color);
        context.fill(x + width - radius - 1, y + radius, x + width - radius, y + radius + 1, color);
        context.fill(x + radius, y + height - radius - 1, x + radius + 1, y + height - radius, color);
        context.fill(x + width - radius - 1, y + height - radius - 1, x + width - radius, y + height - radius, color);
    }
}
