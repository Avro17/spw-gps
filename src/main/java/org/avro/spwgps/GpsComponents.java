package org.avro.spwgps.ui;

import io.wispforest.owo.ui.core.Surface;
import io.wispforest.owo.ui.core.OwoUIDrawContext;
import io.wispforest.owo.ui.core.ParentComponent;
import net.minecraft.client.render.RenderLayer;

public class GpsComponents {

    public static final Surface ROUNDED_PANEL = new Surface() {
        @Override
        public void draw(OwoUIDrawContext context, ParentComponent component) {
            drawRoundedRectangle(context, 0, 0, component.width(), component.height(), 5, 0xFF2B2B2B);
        }
    };

    public static final Surface SIMPLE_PANEL = ROUNDED_PANEL;

    private static void drawRoundedRectangle(OwoUIDrawContext context, int x, int y, int width, int height, int radius, int color) {
        context.fill(x + radius, y, x + width - radius, y + height, color);
        context.fill(x, y + radius, x + width, y + height - radius, color);

        context.fill(x + radius, y + radius, x + radius + 1, y + radius + 1, color);
        context.fill(x + width - radius - 1, y + radius, x + width - radius, y + radius + 1, color);
        context.fill(x + radius, y + height - radius - 1, x + radius + 1, y + height - radius, color);
        context.fill(x + width - radius - 1, y + height - radius - 1, x + width - radius, y + height - radius, color);
    }
}
