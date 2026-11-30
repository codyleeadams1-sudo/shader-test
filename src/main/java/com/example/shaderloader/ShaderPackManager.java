package com.example.shaderloader;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;

/** Manages the .minecraft/shaderpacks folder, pack discovery and the active selection. */
public final class ShaderPackManager {
    public static final String NONE = "(off)";

    private static final Path PACK_DIR = FabricLoader.getInstance().getGameDir().resolve("shaderpacks");
    private static final Path CONFIG = FabricLoader.getInstance().getConfigDir().resolve("shaderloader.txt");

    private static String active = NONE;

    private ShaderPackManager() {}

    public static Path getPackDir() { return PACK_DIR; }

    public static void init() {
        try {
            Files.createDirectories(PACK_DIR);
            if (Files.exists(CONFIG)) {
                active = Files.readString(CONFIG).trim();
                if (active.isEmpty()) active = NONE;
            }
        } catch (IOException e) {
            ShaderLoaderClient.LOGGER.error("Could not set up shaderpacks folder", e);
        }
        if (!active.equals(NONE) && !list().contains(active)) active = NONE;
    }

    /** Folders containing a "shaders" subfolder, and .zip files. */
    public static List<String> list() {
        List<String> out = new ArrayList<>();
        try (Stream<Path> s = Files.list(PACK_DIR)) {
            s.forEach(p -> {
                String name = p.getFileName().toString();
                if (Files.isDirectory(p) && Files.isDirectory(p.resolve("shaders"))) out.add(name);
                else if (Files.isRegularFile(p) && name.toLowerCase().endsWith(".zip")) out.add(name);
            });
        } catch (IOException e) {
            ShaderLoaderClient.LOGGER.error("Could not list shader packs", e);
        }
        Collections.sort(out, String.CASE_INSENSITIVE_ORDER);
        return out;
    }

    public static String getActive() { return active; }

    public static Path getActivePath() {
        return active.equals(NONE) ? null : PACK_DIR.resolve(active);
    }

    public static void setActive(String name) {
        active = name;
        try {
            Files.writeString(CONFIG, name);
        } catch (IOException e) {
            ShaderLoaderClient.LOGGER.error("Could not save shader selection", e);
        }
        ShaderRenderer.onPackChanged(getActivePath());
    }
}
