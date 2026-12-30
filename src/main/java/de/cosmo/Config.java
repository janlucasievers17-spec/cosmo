package de.cosmo;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public class Config {
    public static int wings = 1, wingColor = 1, cape = 0, capeColor = 2, halo = 0, name = 1;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("cosmo.properties");

    public static void load() {
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) { p.load(in); } catch (IOException e) { return; }
        wings = get(p, "wings", wings, 4);
        wingColor = get(p, "wingColor", wingColor, Style.NAMES.length);
        cape = get(p, "cape", cape, 2);
        capeColor = get(p, "capeColor", capeColor, Style.NAMES.length);
        halo = get(p, "halo", halo, 2);
        name = get(p, "name", name, Style.NAMES.length + 1);
    }

    private static int get(Properties p, String key, int fallback, int size) {
        try { return Math.floorMod(Integer.parseInt(p.getProperty(key)), size); }
        catch (NumberFormatException e) { return fallback; }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("wings", "" + wings);
        p.setProperty("wingColor", "" + wingColor);
        p.setProperty("cape", "" + cape);
        p.setProperty("capeColor", "" + capeColor);
        p.setProperty("halo", "" + halo);
        p.setProperty("name", "" + name);
        try (OutputStream out = Files.newOutputStream(FILE)) { p.store(out, "Cosmo"); }
        catch (IOException e) { e.printStackTrace(); }
    }
}
