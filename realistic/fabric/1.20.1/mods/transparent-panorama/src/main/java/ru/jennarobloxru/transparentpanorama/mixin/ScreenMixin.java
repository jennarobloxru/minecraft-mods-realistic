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
            method = "renderBackgroundTexture",
            at = @At("HEAD"),
            cancellable = true
    )
    private void transparentPanorama$replaceDirtBackground(
            DrawContext context,
            CallbackInfo ci
    ) {
        MinecraftClient client = MinecraftClient.getInstance();

        // This method is used for menu screens when no world is active.
        if (client.world == null) {
            PanoramaRenderer.render(client.getTickDelta());
            ci.cancel();
        }
    }
}
