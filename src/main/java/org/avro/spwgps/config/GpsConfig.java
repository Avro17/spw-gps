package org.avro.spwgps.config;

import com.google.gson.GsonBuilder;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.autogen.*;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.Identifier;

import java.awt.Color;

public class GpsConfig {

    public static ConfigClassHandler HANDLER = ConfigClassHandler.createBuilder(GpsConfig.class)
            .id(Identifier.of("spw-gps", "config"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(FabricLoader.getInstance().getConfigDir().resolve("spw-gps-config.json"))
                    .setJson5(true)
                    .appendGsonBuilder(GsonBuilder::setPrettyPrinting)
                    .build()
            ).build();

    public static GpsConfig INSTANCE;

    static {
        HANDLER.load();
        INSTANCE = (GpsConfig) HANDLER.instance();
    }

    @AutoGen(category = "main")
    @dev.isxander.yacl3.config.v2.api.autogen.Boolean(formatter = dev.isxander.yacl3.config.v2.api.autogen.Boolean.Formatter.YES_NO, colored = true)
    @SerialEntry
    public boolean showHud = true;

    @AutoGen(category = "main")
    @IntSlider(min = 0, max = 100, step = 1)
    @SerialEntry
    public int navbarX = 50;

    @AutoGen(category = "main")
    @IntSlider(min = 0, max = 100, step = 1)
    @SerialEntry
    public int navbarY = 1;

    @AutoGen(category = "main")
    @ColorField(allowAlpha = true)
    @SerialEntry
    public Color navbarColor = new Color(0x80000000, true);

    @AutoGen(category = "main")
    @ColorField(allowAlpha = true)
    @SerialEntry
    public Color redColor = new Color(-43691, true);

    @AutoGen(category = "main")
    @StringField
    @SerialEntry
    public String redName = "Красная";

    @AutoGen(category = "main")
    @StringField
    @SerialEntry
    public String redSeparator = "|";

    @AutoGen(category = "main")
    @ColorField(allowAlpha = true)
    @SerialEntry
    public Color greenColor = new Color(-16733696, true);

    @AutoGen(category = "main")
    @StringField
    @SerialEntry
    public String greenName = "Зеленая";

    @AutoGen(category = "main")
    @StringField
    @SerialEntry
    public String greenSeparator = "|";

    @AutoGen(category = "main")
    @ColorField(allowAlpha = true)
    @SerialEntry
    public Color yellowColor = new Color(-22016, true);

    @AutoGen(category = "main")
    @StringField
    @SerialEntry
    public String yellowName = "Желтая";

    @AutoGen(category = "main")
    @StringField
    @SerialEntry
    public String yellowSeparator = "|";

    @AutoGen(category = "main")
    @ColorField(allowAlpha = true)
    @SerialEntry
    public Color blueColor = new Color(-11184641, true);

    @AutoGen(category = "main")
    @StringField
    @SerialEntry
    public String blueName = "Синяя";

    @AutoGen(category = "main")
    @StringField
    @SerialEntry
    public String blueSeparator = "|";

    public static void load() {
        HANDLER.load();
        INSTANCE = (GpsConfig) HANDLER.instance();
    }

    public static void save() {
        HANDLER.save();
    }

    public static Screen generateScreen(Screen parent) {
        return HANDLER.generateGui().generateScreen(parent);
    }
}
