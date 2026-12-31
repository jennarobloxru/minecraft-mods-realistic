package ru.jennarobloxru.transparentpanorama.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.RotatingCubeMapRenderer;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.jennarobloxru.transparentpanorama.PanoramaRenderer;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin {
    /**
     * Draw the custom panorama exactly where the vanilla cube-map panorama
     * would have been drawn. This avoids drawing the background once at
     * method entry and again through other screen background paths.
     */
    @Inject(
            method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/RotatingCubeMapRenderer;render(FF)V"
            )
    )
    private void transparentPanorama$drawCustomTitleBackground(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta,
            CallbackInfo ci
    ) {
        PanoramaRenderer.render(context);
    }

    @Redirect(
            method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/RotatingCubeMapRenderer;render(FF)V"
            )
    )
    private void transparentPanorama$skipVanillaPanorama(
            RotatingCubeMapRenderer renderer,
            float delta,
            float alpha
    ) {
        // Replaced by the custom panorama at the same invocation point.
    }
}
