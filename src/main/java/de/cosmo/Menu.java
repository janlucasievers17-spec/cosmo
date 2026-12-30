package de.cosmo;

import java.util.function.Supplier;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class Menu extends Screen {
    public Menu() { super(Component.literal("Cosmo Cosmetics")); }

    @Override
    protected void init() {
        String[] wings = {"Aus", "Engel", "Drache", "Schmetterling"};
        String[] onOff = {"Aus", "An"};
        add(0, () -> "Flügel: " + wings[Config.wings], () -> Config.wings = (Config.wings + 1) % 4);
        add(1, () -> "Flügelfarbe: " + Style.NAMES[Config.wingColor], () -> Config.wingColor = next(Config.wingColor));
        add(2, () -> "Cape: " + onOff[Config.cape], () -> Config.cape ^= 1);
        add(3, () -> "Capefarbe: " + Style.NAMES[Config.capeColor], () -> Config.capeColor = next(Config.capeColor));
        add(4, () -> "Heiligenschein: " + onOff[Config.halo], () -> Config.halo ^= 1);
        add(5, () -> "Name: " + (Config.name == 0 ? "Normal" : Style.NAMES[Config.name - 1]),
            () -> Config.name = (Config.name + 1) % (Style.NAMES.length + 1));
    }

    private static int next(int i) { return (i + 1) % Style.NAMES.length; }

    private void add(int row, Supplier<String> label, Runnable click) {
        addRenderableWidget(Button.builder(Component.literal(label.get()), b -> {
            click.run();
            Config.save();
            b.setMessage(Component.literal(label.get()));
        }).bounds(width / 2 - 100, 30 + row * 24, 200, 20).build());
    }
}
