package com.hollowsmp.hollowvisuals.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class HollowConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("hollowvisuals.json");

    public boolean skyboxEnabled = true;
    public boolean killEffectsEnabled = true;
    public boolean hitEffectsEnabled = true;
    public boolean landingWaveEnabled = true;
    public int accentColor = 0xFFD52B3A;
    public float waveSize = 1.0f;
    public float waveOpacity = 0.8f;
    public float waveDuration = 1.0f;

    private static HollowConfig INSTANCE = new HollowConfig();

    private HollowConfig() {}

    public static HollowConfig get() {
        return INSTANCE;
    }

    public static void load() {
        if (Files.exists(FILE)) {
            try {
                INSTANCE = GSON.fromJson(Files.readString(FILE), HollowConfig.class);
                if (INSTANCE == null) INSTANCE = new HollowConfig();
            } catch (Exception ignored) {
                INSTANCE = new HollowConfig();
            }
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(INSTANCE));
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }
}
