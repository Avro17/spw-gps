package org.avro.spwgps.ui;

import io.wispforest.owo.ui.component.LabelComponent;
import io.wispforest.owo.ui.container.FlowLayout;
import io.wispforest.owo.ui.core.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import org.avro.spwgps.SpwGpsClient;
import org.avro.spwgps.config.GpsConfig;

public class NavigationHud extends FlowLayout {

    private final DynamicLabel label;

    public NavigationHud() {
        super(Sizing.content(), Sizing.content(), Algorithm.VERTICAL);
        this.surface(GpsComponents.ROUNDED_PANEL);
        this.positioning(SpwGpsClient.getPositioning());
        this.label = new DynamicLabel();
        this.children.add(this.label.margins(Insets.of(2, 2, 6, 6)));
    }

    @Override
    protected void updateLayout() {
        super.updateLayout();
        this.positioning(SpwGpsClient.getPositioning());
    }

    @Override
    public void draw(OwoUIDrawContext context, int mouseX, int mouseY, float partialTicks, float delta) {
        if (SpwGpsClient.shouldShowHud()) {
            super.draw(context, mouseX, mouseY, partialTicks, delta);
        }
    }

    public static class DynamicLabel extends LabelComponent {

        public DynamicLabel() {
            super(Text.literal(""));
            this.shadow(true);
        }

        @Override
        public void update(float delta, int mouseX, int mouseY) {
            super.update(delta, mouseX, mouseY);

            try {
                if (!SpwGpsClient.shouldShowHud()) {
                    this.text = Text.empty();
                    return;
                }

                ClientPlayerEntity player = MinecraftClient.getInstance().player;
                if (player == null || player.clientWorld == null) {
                    this.text = Text.empty();
                    return;
                }

                GpsConfig config = GpsConfig.INSTANCE;
                if (config == null) {
                    this.text = Text.empty();
                    return;
                }

                World world = player.clientWorld;
                double x = player.getX();
                double z = player.getZ();

                SpwGpsClient.Thread thread = SpwGpsClient.getThread(x, z);
                if (thread != null) {
                    this.text = thread.getText(x, z);
                } else {
                    this.text = Text.empty();
                }

                this.notifyParentIfMounted();
            } catch (Exception e) {
                this.text = Text.empty();
            }
        }
    }

    public static class GpsComponents {
        public static final Surface ROUNDED_PANEL = (context, component) -> {
            try {
                if (!SpwGpsClient.shouldShowHud()) {
                    return;
                }

                GpsConfig config = GpsConfig.INSTANCE;
                if (config == null || config.navbarColor == null) {
                    context.fill(component.x(), component.y(), component.x() + component.width(), component.y() + component.height(), 0x80000000);
                    return;
                }

                int color = config.navbarColor.getRGB();
                int x = component.x();
                int y = component.y();
                int width = component.width();
                int height = component.height();
                int radius = 3;

                // Скругленные углы
                context.fill(x + radius, y, x + width - radius, y + height, color);
                context.fill(x, y + radius, x + width, y + height - radius, color);

                // Углы
                context.fill(x, y, x + radius, y + radius, color);
                context.fill(x + width - radius, y, x + width, y + radius, color);
                context.fill(x, y + height - radius, x + radius, y + height, color);
                context.fill(x + width - radius, y + height - radius, x + width, y + height, color);
            } catch (Exception e) {
                context.fill(component.x(), component.y(), component.x() + component.width(), component.y() + component.height(), 0x80000000);
            }
        };
    }
}
