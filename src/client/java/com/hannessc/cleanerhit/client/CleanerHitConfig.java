package com.hannessc.cleanerhit.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Winzige Konfiguration: config/cleanerhit.json mit {"enabled": true}.
 */
public final class CleanerHitConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("cleanerhit.json");

	public static boolean enabled = true;

	private boolean fileEnabled = true;

	private CleanerHitConfig() {
	}

	public static void load() {
		try {
			if (Files.exists(FILE)) {
				CleanerHitConfig loaded = GSON.fromJson(Files.readString(FILE), CleanerHitConfig.class);
				if (loaded != null) {
					enabled = loaded.fileEnabled;
				}
			} else {
				save();
			}
		} catch (IOException | RuntimeException e) {
			CleanerHitClient.LOGGER.warn("Konnte {} nicht lesen, nutze Standard (an).", FILE, e);
			enabled = true;
		}
	}

	public static void save() {
		try {
			CleanerHitConfig out = new CleanerHitConfig();
			out.fileEnabled = enabled;
			Files.writeString(FILE, GSON.toJson(out));
		} catch (IOException e) {
			CleanerHitClient.LOGGER.warn("Konnte {} nicht schreiben.", FILE, e);
		}
	}
}
