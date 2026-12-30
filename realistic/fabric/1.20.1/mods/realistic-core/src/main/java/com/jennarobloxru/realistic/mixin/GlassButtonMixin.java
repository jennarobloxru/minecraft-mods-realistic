package com.jennarobloxru.realistic.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Gives vanilla clickable buttons an original glossy, glass-like appearance.
 */
@Mixin(ButtonWidget.class)
public abstract class GlassButtonMixin {
    @Inject(method = "renderButton", at = @At("HEAD"), cancellable = true)
    private void realisticCore$renderGlassButton(
            DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci
    ) {
        ButtonWidget button = (ButtonWidget) (Object) this;
        int x = button.getX();
        int y = button.getY();
        int width = button.getWidth();
        int height = button.getHeight();
        boolean hovered = button.isHovered();
        boolean enabled = button.active;

        int top = enabled ? (hovered ? 0xE86B879C : 0xD94A6075) : 0xA8323B46;
        int bottom = enabled ? (hovered ? 0xE82A4057 : 0xD9223448) : 0xA8202730;
        int edge = hovered ? 0xE8D9F3FF : 0xB8C5D8E8;

        // Rounded silhouette built from narrow horizontal bands.
        int radius = Math.min(7, Math.max(2, height / 3));
        for (int row = 0; row < height; row++) {
            int inset = 0;
            if (row < radius) {
                double dy = radius - row - 0.5;
                inset = radius - (int) Math.floor(Math.sqrt(Math.max(0, radius * radius - dy * dy)));
            } else if (row >= height - radius) {
                double dy = row - (height - radius) + 0.5;
                inset = radius - (int) Math.floor(Math.sqrt(Math.max(0, radius * radius - dy * dy)));
            }
            int left = x + inset;
            int right = x + width - inset;
            int color = row < height / 2 ? top : bottom;
            context.fill(left, y + row, right, y + row + 1, color);
        }

        // Fine reflective rim and a soft highlight across the upper glass surface.
        context.fill(x + radius, y, x + width - radius, y + 1, edge);
        context.fill(x + radius + 1, y + 2, x + width - radius - 1, y + Math.max(3, height / 3),
                hovered ? 0x38FFFFFF : 0x24FFFFFF);
        context.fill(x + radius + 2, y + height - 2, x + width - radius - 2, y + height - 1,
                0x287FA6C8);

        if (button.isFocused()) {
            context.fill(x + radius, y + height - 1, x + width - radius, y + height, 0xFFF0FAFF);
        }

        Text label = button.getMessage();
        int textColor = enabled ? 0xFFF5FAFF : 0xFF9AA6B2;
        context.drawCenteredTextWithShadow(
                MinecraftClient.getInstance().textRenderer,
                label,
                x + width / 2,
                y + (height - 8) / 2,
                textColor
        );
        ci.cancel();
    }
}
