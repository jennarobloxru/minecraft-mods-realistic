package ru.jennarobloxru.transparentpanorama.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.EntryListWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntryListWidget.class)
public abstract class EntryListWidgetMixin {
    @Shadow
    private boolean renderBackground;

    @Shadow
    private boolean renderHorizontalShadows;

    @Inject(method = "render", at = @At("HEAD"))
    private void transparentPanorama$disableListBackground(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta,
            CallbackInfo ci
    ) {
        renderBackground = false;
        renderHorizontalShadows = false;
    }

    @Inject(
            method = "renderBackground",
            at = @At("HEAD"),
            cancellable = true
    )
    private void transparentPanorama$cancelListBackground(
            DrawContext context,
            CallbackInfo ci
    ) {
        ci.cancel();
    }
}
