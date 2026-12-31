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

        // Do not replace the in-world pause/menu background.
        if (client.world == null) {
            PanoramaRenderer.render(context);
            ci.cancel();
        }
    }
}
