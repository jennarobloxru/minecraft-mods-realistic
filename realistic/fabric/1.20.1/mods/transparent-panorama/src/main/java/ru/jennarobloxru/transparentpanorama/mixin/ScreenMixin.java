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
     * Handles screens which call Screen.renderBackground(DrawContext).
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
            PanoramaRenderer.render(context);
            ci.cancel();
        }
    }

    /**
     * Fallback for screens that draw the dirt texture directly instead of
     * going through renderBackground(). The resource-pack selector and
     * third-party screens can use this path.
     */
    @Inject(
            method = "renderBackgroundTexture(Lnet/minecraft/client/gui/DrawContext;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void transparentPanorama$replaceBackgroundTexture(
            DrawContext context,
            CallbackInfo ci
    ) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            PanoramaRenderer.render(context);
            ci.cancel();
        }
    }
}
