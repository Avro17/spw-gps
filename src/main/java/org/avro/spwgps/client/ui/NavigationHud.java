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
    public void draw(OwoUIGraphics context, int mouseX, int mouseY, float partialTicks, float delta) {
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
                if (player == null || player.getEntityWorld() == null) {
                    this.text = Text.empty();
                    return;
                }

                GpsConfig config = GpsConfig.INSTANCE;
                if (config == null) {
                    this.text = Text.empty();
                    return;
                }

                World world = (World) player.getEntityWorld();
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
}
