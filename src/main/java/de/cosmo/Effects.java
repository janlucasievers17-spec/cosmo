package de.cosmo;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.DustParticleOptions;

public class Effects {
    // Eine Flügelhälfte: links ist am Rücken, rechts ist außen
    private static final String[][] WINGS = {
        { // Engel
            "......####",
            "...#######",
            ".#########",
            "########.#",
            "######.#..",
            "####.#....",
            ".#.#......"},
        { // Drache
            "....######",
            "..####..##",
            "####..##.#",
            "###.##.#.#",
            "##.#..#..#",
            "#..#..#...",
            "#........."},
        { // Schmetterling
            "..####....",
            ".#....##..",
            "##..#..#..",
            "#######...",
            "##..#.....",
            "#...#.....",
            ".###......"}
    };
    private static int tick;

    public static void tick(Minecraft mc) {
        if (mc.player == null || mc.level == null || mc.isPaused()) return;
        if (++tick % 3 != 0 || mc.options.getCameraType().isFirstPerson()) return;
        if (mc.player.isInvisible() || mc.player.isSpectator()) return;

        double yaw = Math.toRadians(mc.player.yBodyRot);
        double fx = -Math.sin(yaw), fz = Math.cos(yaw);
        double rx = -fz, rz = fx;
        double x = mc.player.getX(), y = mc.player.getY(), z = mc.player.getZ();
        if (mc.player.isCrouching()) y -= 0.25;

        if (Config.wings > 0) {
            String[] shape = WINGS[Config.wings - 1];
            double flap = 0.45 + 0.25 * Math.sin(System.currentTimeMillis() / 300.0);
            for (int row = 0; row < shape.length; row++) {
                for (int col = 0; col < shape[row].length(); col++) {
                    if (shape[row].charAt(col) != '#') continue;
                    double out = 0.12 + col * 0.13;
                    double side = out * Math.cos(flap);
                    double back = 0.25 + out * Math.sin(flap);
                    double height = y + 1.85 - row * 0.15;
                    for (int s = -1; s <= 1; s += 2) {
                        dust(mc, x + rx * side * s - fx * back, height, z + rz * side * s - fz * back,
                             Style.color(Config.wingColor, col / 10f));
                    }
                }
            }
        }
        if (Config.cape == 1) {
            for (int row = 0; row < 8; row++) {
                for (int col = -2; col <= 2; col++) {
                    double back = 0.22 + row * 0.02;
                    dust(mc, x + rx * col * 0.11 - fx * back, y + 1.35 - row * 0.13,
                         z + rz * col * 0.11 - fz * back, Style.color(Config.capeColor, row / 8f));
                }
            }
        }
        if (Config.halo == 1) {
            for (int i = 0; i < 16; i++) {
                double a = i * Math.PI / 8;
                dust(mc, x + Math.cos(a) * 0.32, y + 2.15, z + Math.sin(a) * 0.32, 0xFFD700);
            }
        }
    }

    private static void dust(Minecraft mc, double x, double y, double z, int color) {
        mc.level.addParticle(new DustParticleOptions(color, 0.45f), x, y, z, 0, 0, 0);
    }
}
