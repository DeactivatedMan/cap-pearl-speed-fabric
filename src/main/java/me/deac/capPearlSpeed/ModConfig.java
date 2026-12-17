package me.deac.capPearlSpeed;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ModConfig {
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "cappearlspeed.json");
    private static ModConfig INSTANCE = new ModConfig();

    public double maxSpeed = 3;         // Ender pearls below this speed are unaffected, anything over 3 is practically impossible *without* a cannon
    public boolean killPearls = false;  // How many ticks between speed checks, 20 = 1 second
    public boolean devMode = false;     // Just logs every pearls speed, keep disabled unless you want to change the max-speed value
    public transient double sqrMaxSpeed = 9;

    public static ModConfig get() {return INSTANCE;}
    public static void load() {
        if (!CONFIG_FILE.exists()) {
            save();
            return;
        }

        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            INSTANCE = gson.fromJson(reader, ModConfig.class);
            if (INSTANCE == null) {INSTANCE = new ModConfig();}
            if (INSTANCE.maxSpeed <= 0) INSTANCE.maxSpeed = 3; // Reset maxSpeed to default if 0 or less
            INSTANCE.sqrMaxSpeed = INSTANCE.maxSpeed*INSTANCE.maxSpeed; // Calculate sqrMaxSpeed
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(INSTANCE, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
