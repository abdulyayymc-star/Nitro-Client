package com.nightclient.util;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ConfigManager {
    private static final Path CONFIG_DIR = Paths.get("config");
    private static final Path PERF_CONFIG_FILE = CONFIG_DIR.resolve("nightclient-perf.properties");
    private static final Path COSMETICS_CONFIG_FILE = CONFIG_DIR.resolve("nightclient-cosmetics.properties");
    private static Map<String, Object> allConfigs = new HashMap<>();

    public static void loadConfigs() {
        try {
            Files.createDirectories(CONFIG_DIR);
            loadProperties(PERF_CONFIG_FILE);
            loadProperties(COSMETICS_CONFIG_FILE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void loadProperties(Path file) throws IOException {
        if (Files.exists(file)) {
            Properties props = new Properties();
            try (InputStream is = Files.newInputStream(file)) {
                props.load(is);
                props.forEach((key, value) -> allConfigs.put((String) key, value));
            }
        }
    }

    public static Map<String, Object> loadSection(String section) {
        Map<String, Object> sectionMap = new HashMap<>();
        String prefix = section + ".";
        allConfigs.forEach((key, value) -> {
            if (key.startsWith(prefix)) {
                String subKey = key.substring(prefix.length());
                sectionMap.put(subKey, value);
            }
        });
        return sectionMap.isEmpty() ? null : sectionMap;
    }

    public static void saveSection(String section, Map<String, Object> data) {
        String prefix = section + ".";
        data.forEach((key, value) -> allConfigs.put(prefix + key, value));
        saveAll();
    }

    private static void saveAll() {
        try {
            Properties perfProps = new Properties();
            Properties cosmeticsProps = new Properties();

            allConfigs.forEach((key, value) -> {
                if (key.startsWith("performance.")) {
                    perfProps.put(key.substring("performance.".length()), value);
                } else if (key.startsWith("cosmetics.")) {
                    cosmeticsProps.put(key.substring("cosmetics.".length()), value);
                }
            });

            try (OutputStream os = Files.newOutputStream(PERF_CONFIG_FILE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
                perfProps.store(os, "NightClient Performance Settings");
            }

            try (OutputStream os = Files.newOutputStream(COSMETICS_CONFIG_FILE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
                cosmeticsProps.store(os, "NightClient Cosmetics Settings");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
