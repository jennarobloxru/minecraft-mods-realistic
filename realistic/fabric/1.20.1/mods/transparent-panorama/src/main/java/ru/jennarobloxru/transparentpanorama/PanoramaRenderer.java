package ru.jennarobloxru.transparentpanorama;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public final class PanoramaRenderer {
    private static final Identifier PANORAMA_TEXTURE =
            new Identifier("transparent_panorama", "textures/gui/menu_panorama.jpg");

    private static final int TEXTURE_WIDTH = 800;
    private static final int TEXTURE_HEIGHT = 450;

    private PanoramaRenderer() {
    }

    /**
     * Draws the custom wide panorama while preserving its aspect ratio.
     * The source is cropped at the sides or at the top/bottom when needed,
     * so ultrawide and 4:3 displays do not stretch the landscape.
     */
    public static void render(DrawContext context) {
        int screenWidth = context.getScaledWindowWidth();
        int screenHeight = context.getScaledWindowHeight();

        if (screenWidth <= 0 || screenHeight <= 0) {
            return;
        }

        float screenAspect = (float) screenWidth / (float) screenHeight;
        float imageAspect = (float) TEXTURE_WIDTH / (float) TEXTURE_HEIGHT;

        int sourceX = 0;
        int sourceY = 0;
        int sourceWidth = TEXTURE_WIDTH;
        int sourceHeight = TEXTURE_HEIGHT;

        if (screenAspect > imageAspect) {
            sourceHeight = Math.max(1, Math.min(TEXTURE_HEIGHT,
                    Math.round(TEXTURE_WIDTH / screenAspect)));
            sourceY = (TEXTURE_HEIGHT - sourceHeight) / 2;
        } else if (screenAspect < imageAspect) {
            sourceWidth = Math.max(1, Math.min(TEXTURE_WIDTH,
                    Math.round(TEXTURE_HEIGHT * screenAspect)));
            sourceX = (TEXTURE_WIDTH - sourceWidth) / 2;
        }

        context.drawTexture(
                PANORAMA_TEXTURE,
                0,
                0,
                screenWidth,
                screenHeight,
                (float) sourceX,
                (float) sourceY,
                sourceWidth,
                sourceHeight,
                TEXTURE_WIDTH,
                TEXTURE_HEIGHT
        );

        // A gentle dark veil keeps white Minecraft text readable.
        context.fill(0, 0, screenWidth, screenHeight, 0x26000000);
    }
}
