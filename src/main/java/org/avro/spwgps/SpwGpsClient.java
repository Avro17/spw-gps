package org.avro.spwgps;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import org.avro.spwgps.client.ui.NavigationHud;
import org.avro.spwgps.config.GpsConfig;

import java.awt.Color;
import java.util.Arrays;
import java.util.List;

public class SpwGpsClient implements ClientModInitializer {

    public static final String MOD_ID = "spw-gps";
    public static final String AUTHOR = "Avro170";

    @Override
    public void onInitializeClient() {
        GpsConfig.load();
        NavigationHud.register();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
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

        public Component getText(double x, double z) {
            GpsConfig config = GpsConfig.INSTANCE;
            if (config == null) return Component.literal("Error");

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

            return Component.literal(String.format("%s %s %d", name, sep, Math.round(coord)))
                    .withStyle(style -> style.withColor(color.getRGB()));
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
                Minecraft client = Minecraft.getInstance();
                if (client == null) return null;
                ServerData serverData = client.getCurrentServer();
                return (serverData != null) ? Arrays.stream(values())
                        .filter(server -> server.addresses.contains(serverData.ip))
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
            if (config == null || !config.showHud) return false;

            LocalPlayer player = Minecraft.getInstance().player;
            if (player == null || player.level() == null) {
                return false;
            }

            if (player.level().dimension() != Level.NETHER) {
                return false;
            }

            return Server.getServer() != null;
        } catch (Exception e) {
            return false;
        }
    }
}