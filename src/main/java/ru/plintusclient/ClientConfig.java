package ru.plintusclient;

import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.Path;
import java.util.Properties;

public final class ClientConfig {
    private static final Properties DATA = new Properties();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("plintusclient.properties");

    public static boolean hud = true;
    public static boolean showFps = true;
    public static boolean showCoords = true;
    public static boolean showPing = true;
    public static boolean showWatermark = true;

    private ClientConfig() {}

    public static void load() {
        if (!FILE.toFile().exists()) return;
        try (InputStream in = new FileInputStream(FILE.toFile())) {
            DATA.load(in);
            hud = Boolean.parseBoolean(DATA.getProperty("hud", "true"));
            showFps = Boolean.parseBoolean(DATA.getProperty("showFps", "true"));
            showCoords = Boolean.parseBoolean(DATA.getProperty("showCoords", "true"));
            showPing = Boolean.parseBoolean(DATA.getProperty("showPing", "true"));
            showWatermark = Boolean.parseBoolean(DATA.getProperty("showWatermark", "true"));
        } catch (IOException ignored) {}
    }

    public static void save() {
        DATA.setProperty("hud", Boolean.toString(hud));
        DATA.setProperty("showFps", Boolean.toString(showFps));
        DATA.setProperty("showCoords", Boolean.toString(showCoords));
        DATA.setProperty("showPing", Boolean.toString(showPing));
        DATA.setProperty("showWatermark", Boolean.toString(showWatermark));
        try (OutputStream out = new FileOutputStream(FILE.toFile())) {
            DATA.store(out, "PlintusClient settings");
        } catch (IOException ignored) {}
    }
}
