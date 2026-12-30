package de.cosmo;

public class Style {
    public static final String[] NAMES = {"Weiß", "Regenbogen", "Chrom", "Feuer", "Eis", "Galaxie"};

    /** Farbe als RGB; pos verschiebt den Farbverlauf, die Zeit animiert ihn. */
    public static int color(int style, float pos) {
        float t = (System.currentTimeMillis() % 3000L) / 3000f;
        float x = pos - t;
        float wave = 0.5f + 0.5f * (float) Math.sin(x * Math.PI * 2);
        return switch (style) {
            case 1 -> java.awt.Color.HSBtoRGB(x - (float) Math.floor(x), 0.85f, 1f) & 0xFFFFFF;
            case 2 -> mix(0x5A6472, 0xFFFFFF, wave * wave);
            case 3 -> mix(0xFF2000, 0xFFD000, wave);
            case 4 -> mix(0x2E7BFF, 0xD8FAFF, wave);
            case 5 -> mix(0x3A0CA3, 0xF72585, wave);
            default -> 0xFFFFFF;
        };
    }

    private static int mix(int a, int b, float f) {
        int r = (int) ((a >> 16 & 255) + ((b >> 16 & 255) - (a >> 16 & 255)) * f);
        int g = (int) ((a >> 8 & 255) + ((b >> 8 & 255) - (a >> 8 & 255)) * f);
        int bl = (int) ((a & 255) + ((b & 255) - (a & 255)) * f);
        return r << 16 | g << 8 | bl;
    }
}
