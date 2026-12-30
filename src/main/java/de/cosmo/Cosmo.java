package de.cosmo;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public class Cosmo implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Config.load();
        KeyMapping open = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("Cosmo Menü", InputConstants.G, KeyMapping.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (open.consumeClick()) mc.gui.setScreen(new Menu());
            Effects.tick(mc);
        });
    }
}
