package org.avro.spwgps;

import io.wispforest.owo.ui.core.*;
import io.wispforest.owo.ui.hud.*;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.avro.spwgps.config.GpsConfig;
import org.avro.spwgps.ui.NavigationHud;

import java.awt.Color;
import java.util.Arrays;
import java.util.List;

public class SpwGpsClient implements ClientModInitializer {

    public static final String MOD_ID = "spw-gps";
    public static final String AUTHOR = "Avro170";

    @Override
    public void onInitializeClient() {
        GpsConfig.load();
        Hud.add(Identifier.of(MOD_ID, "navigation_hud"), NavigationHud::new);
    }

    public enum Thread {
        RED, GREEN, YELLOW, BLUE;

        public Color getColor() {
            GpsConfig config = GpsConfig.INSTANCE;
            if (config == null) return new Color(255, 255, 255);
            return switch (this) {
                case RED -> config.redColor != null ? config.redColor : new Color(255, 0, 0);
                case GREEN -> config.greenColor != null ? config.greenColor : new Color(0, 255, 0);
                case YELLOW -> config.yellowColor != null ? config.yellowColor : new Color(255, 255, 0);
                case BLUE -> config.blueColor != null ? config.blueColor : new Color(0, 100, 255);
            };
        }

        public Text getText(double x, double z) {
            GpsConfig config = GpsConfig.INSTANCE;
            if (config == null) return Text.literal("Error");

            Color color = getColor();
            String name = switch (this) {
                case RED -> config.redName != null ? config.redName : "Красная";
                case GREEN -> config.greenName != null ? config.greenName : "Зеленая";
                case YELLOW -> config.yellowName != null ? config.yellowName : "Желтая";
                case BLUE -> config.blueName != null ? config.blueName : "Синяя";
            };
            String sep = switch (this) {
                case RED -> config.redSeparator != null ? config.redSeparator : "|";
                case GREEN -> config.greenSeparator != null ? config.greenSeparator : "|";
                case YELLOW -> config.yellowSeparator != null ? config.yellowSeparator : "|";
                case BLUE -> config.blueSeparator != null ? config.blueSeparator : "|";
            };

            double coord = switch (this) {
                case RED, YELLOW -> Math.abs(z);
                case GREEN, BLUE -> Math.abs(x);
            };

            return Text.literal(String.format("%s %s %d", name, sep, Math.round(coord)))
                    .styled(style -> style.withColor(color.getRGB()));
        }
    }

    public enum Server {
        SP("sp.spworlds.ru", "sp.spworlds.org"),
        SPm("spm.spworlds.ru", "spm.spworlds.org");

        public final List<String> addresses;

        Server(String... addresses) {
            this.addresses = List.of(addresses);
        }

        public static Server getServer() {
            try {
                MinecraftClient client = MinecraftClient.getInstance();
                if (client == null) return null;
                ServerInfo serverInfo = client.getCurrentServerEntry();
                return (serverInfo != null) ? Arrays.stream(values())
                        .filter(server -> server.addresses.contains(serverInfo.address))
                        .findFirst()
                        .orElse(null) : null;
            } catch (Exception e) {
                return null;
            }
        }
    }

    public static Thread getThread(double x, double z) {
        try {
            if (z <= 0 && Math.abs(z) >= Math.abs(x)) {
                return Thread.RED;
            } else if (x >= 0 && x >= Math.abs(z)) {
                return Thread.GREEN;
            } else if (z >= 0 && z >= Math.abs(x)) {
                return Thread.YELLOW;
            } else {
                return Thread.BLUE;
            }
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean shouldShowHud() {
        try {
            GpsConfig config = GpsConfig.INSTANCE;
            if (!config.showHud) return false;

            ClientPlayerEntity player = MinecraftClient.getInstance().player;
            if (player == null || player.getEntityWorld() == null) {
                return false;
            }

            // Только в Nether
            if (player.getEntityWorld().getRegistryKey() != World.NETHER) {
                return false;
            }

            return Server.getServer() != null;
        } catch (Exception e) {
            return false;
        }
    }

    public static Positioning getPositioning() {
        GpsConfig config = GpsConfig.INSTANCE;
        if (config == null) return Positioning.relative(50, 1);
        return Positioning.relative((int) config.navbarX, (int) config.navbarY);
    }
}
