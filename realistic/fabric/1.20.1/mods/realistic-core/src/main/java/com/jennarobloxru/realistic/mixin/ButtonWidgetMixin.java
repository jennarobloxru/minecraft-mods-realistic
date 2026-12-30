package com.jennarobloxru.realistic.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ButtonWidget.class)
public abstract class ButtonWidgetMixin {
    @Inject(method = "renderWidget", at = @At("HEAD"), cancellable = true)
    private void realisticCore$renderButton(DrawContext context, int mouseX, int mouseY,
                                             float delta, CallbackInfo ci) {
        ButtonWidget button = (ButtonWidget) (Object) this;
        int x = button.getX(), y = button.getY();
        int width = button.getWidth(), height = button.getHeight();
        boolean hovered = button.isHovered();
        boolean active = button.active;
        int border = !active ? 0xFF34383F : hovered ? 0xFF8CCBFF : 0xFF526579;
        int fill = !active ? 0xFF20242A : hovered ? 0xFF263F55 : 0xFF202B36;
        int text = active ? 0xFFF4F8FC : 0xFF9299A1;
        roundedRect(context, x, y, width, height, 4, border);
        roundedRect(context, x + 1, y + 1, width - 2, height - 2, 3, fill);
        if (hovered && active) {
            context.fill(x + 5, y + height - 3, x + width - 5, y + height - 2, 0xFF8CCBFF);
        }
        MinecraftClient client = MinecraftClient.getInstance();
        context.drawCenteredTextWithShadow(client.textRenderer, button.getMessage(),
                x + width / 2, y + (height - 8) / 2, text);
        ci.cancel();
    }

    private static void roundedRect(DrawContext context, int x, int y, int width,
                                    int height, int radius, int color) {
        if (width <= 0 || height <= 0) return;
        int r = Math.min(radius, Math.min(width / 2, height / 2));
        for (int row = 0; row < height; row++) {
            int inset = row < r ? r - row : row >= height - r ? row - (height - r) + 1 : 0;
            context.fill(x + inset, y + row, x + width - inset, y + row + 1, color);
        }
    }
}
