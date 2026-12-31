package ru.jennarobloxru.transparentpanorama.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.jennarobloxru.transparentpanorama.PanoramaRenderer;

@Mixin(Screen.class)
public abstract class ScreenMixin {
    /**
     * Replace the complete vanilla dirt/background pass, rather than only
     * renderBackgroundTexture(). This covers screens such as Create World,
     * Select World, and Options that call Screen.renderBackground().
     */
    @Inject(
            method = "renderBackground(Lnet/minecraft/client/gui/DrawContext;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void transparentPanorama$replaceScreenBackground(
            DrawContext context,
            CallbackInfo ci
    ) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            PanoramaRenderer.render(client.getTickDelta());
            ci.cancel();
        }
    }
}
