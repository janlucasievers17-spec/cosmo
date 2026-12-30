package de.cosmo.mixin;

import de.cosmo.Config;
import de.cosmo.Style;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AvatarRenderer.class)
public class NameMixin {
    // Eigenen Namen in der Außenansicht anzeigen
    @Inject(method = "shouldShowName(Lnet/minecraft/world/entity/Avatar;D)Z",
            at = @At("HEAD"), cancellable = true, require = 0)
    private void cosmo$showOwn(Avatar entity, double distance, CallbackInfoReturnable<Boolean> cir) {
        Minecraft mc = Minecraft.getInstance();
        if (Config.name > 0 && entity == mc.player && !mc.options.getCameraType().isFirstPerson()
                && !entity.isInvisible()) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At("TAIL"), require = 0)
    private void cosmo$color(Avatar entity, AvatarRenderState state, float partialTicks, CallbackInfo ci) {
        if (Config.name == 0 || entity != Minecraft.getInstance().player || state.nameTag == null) return;
        String text = state.nameTag.getString();
        MutableComponent result = Component.empty();
        for (int i = 0; i < text.length(); i++) {
            int color = Style.color(Config.name - 1, i / (float) text.length());
            result.append(Component.literal(String.valueOf(text.charAt(i))).withStyle(s -> s.withColor(color)));
        }
        state.nameTag = result;
    }
}
