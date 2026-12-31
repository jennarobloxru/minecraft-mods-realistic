package ru.jennarobloxru.transparentpanorama;

import net.minecraft.client.gui.DrawContext;

/**
 * An original, asset-free sunset panorama for menu screens.
 * It uses a small number of large GUI shapes and gradients so it stays
 * inexpensive to render every frame.
 */
public final class PanoramaRenderer {
    private static final int DESIGN_WIDTH = 640;
    private static final int DESIGN_HEIGHT = 360;

    private PanoramaRenderer() {
    }

    public static void render(DrawContext context) {
        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();
        if (width <= 0 || height <= 0) {
            return;
        }

        // Sky gradient.
        context.fillGradient(0, 0, width, y(height, 222),
                0xFF28365F, 0xFFFFA45F);

        drawClouds(context, width, height);
        drawMountains(context, width, height);

        // Square sun with a soft rectangular glow.
        rect(context, width, height, 82, 116, 154, 188, 0x25FFE3A2);
        rect(context, width, height, 98, 132, 138, 172, 0x65FFE7AE);
        rect(context, width, height, 106, 140, 130, 164, 0xFFFFF0C4);

        // Lake and broad sunset reflection.
        context.fillGradient(0, y(height, 208), width, height,
                0xFFB96E60, 0xFF172B3A);
        drawReflections(context, width, height);
        drawFarForest(context, width, height);
        drawWaterfall(context, width, height);
        drawShore(context, width, height);

        // Gentle dark tint improves contrast behind vanilla white text.
        rect(context, width, height, 0, 0, DESIGN_WIDTH, DESIGN_HEIGHT, 0x16000817);
    }

    private static void drawClouds(DrawContext c, int w, int h) {
        rect(c, w, h, 18, 38, 124, 45, 0x37FFE0C2);
        rect(c, w, h, 40, 29, 142, 36, 0x30FFD8C3);
        rect(c, w, h, 205, 52, 306, 59, 0x29FFD8C3);
        rect(c, w, h, 392, 24, 504, 32, 0x32D8C8EA);
        rect(c, w, h, 526, 62, 626, 70, 0x30FFD4BB);
    }

    private static void drawMountains(DrawContext c, int w, int h) {
        // Dark distant ridge gives the horizon depth.
        rect(c, w, h, 0, 190, 640, 220, 0xFF47556B);

        drawMountain(c, w, h, 84, 218, 139, 70, 0xFF52627A);
        drawMountain(c, w, h, 224, 218, 153, 60, 0xFF647086);
        drawMountain(c, w, h, 414, 218, 111, 78, 0xFF53617A);
        drawMountain(c, w, h, 552, 218, 145, 64, 0xFF46566D);

        // Snow caps.
        rect(c, w, h, 70, 139, 84, 152, 0xFFE5E7E9);
        rect(c, w, h, 83, 139, 98, 151, 0xFFDCE1E8);
        rect(c, w, h, 211, 153, 225, 165, 0xFFE6E8EA);
        rect(c, w, h, 225, 153, 238, 165, 0xFFDCE2E8);
        rect(c, w, h, 397, 111, 415, 128, 0xFFF0F0ED);
        rect(c, w, h, 415, 111, 433, 130, 0xFFDCE4EB);
        rect(c, w, h, 539, 145, 553, 159, 0xFFE7EAED);
        rect(c, w, h, 553, 145, 568, 160, 0xFFD9E0E6);

        // Sloped dark faces on the right sides of the peaks.
        rect(c, w, h, 84, 151, 122, 194, 0x26304058);
        rect(c, w, h, 415, 128, 468, 202, 0x30304058);
        rect(c, w, h, 553, 160, 594, 206, 0x26304058);
    }

    private static void drawMountain(
            DrawContext c, int w, int h,
            int centerX, int baseY, int peakY, int halfWidth, int color
    ) {
        int layers = 6;
        for (int layer = 0; layer < layers; layer++) {
            float t1 = (float) layer / layers;
            float t2 = (float) (layer + 1) / layers;
            int top = Math.round(peakY + (baseY - peakY) * t1);
            int bottom = Math.round(peakY + (baseY - peakY) * t2) + 1;
            int spread = Math.max(2, Math.round(halfWidth * t2));
            int shade = layer % 2 == 0
                    ? color
                    : mix(color, 0xFF35445B, 0.12F);
            rect(c, w, h, centerX - spread, top, centerX + spread, bottom, shade);
        }
    }

    private static void drawReflections(DrawContext c, int w, int h) {
        rect(c, w, h, 104, 210, 144, 214, 0xBFFFF0AE);
        rect(c, w, h, 112, 220, 151, 223, 0xA0FFD58B);
        rect(c, w, h, 122, 231, 160, 234, 0x90F5B879);
        rect(c, w, h, 130, 244, 169, 247, 0x80F8C58A);
        rect(c, w, h, 145, 259, 181, 262, 0x70E6A978);
        rect(c, w, h, 158, 276, 194, 279, 0x60E9A679);
        rect(c, w, h, 265, 226, 302, 228, 0x263D7085);
        rect(c, w, h, 350, 241, 394, 243, 0x263D7085);
        rect(c, w, h, 430, 260, 464, 262, 0x263D7085);
    }

    private static void drawFarForest(DrawContext c, int w, int h) {
        rect(c, w, h, 0, 198, 640, 224, 0xFF1B3938);
        for (int i = 0; i < 18; i++) {
            int x = 5 + i * 36;
            int base = 219 + (i * 7 % 10);
            int treeHeight = 20 + (i * 9 % 16);
            drawPine(c, w, h, x, base, 5 + (i % 3), treeHeight,
                    (i % 2 == 0) ? 0xFF173B35 : 0xFF20483B);
        }
    }

    private static void drawWaterfall(DrawContext c, int w, int h) {
        rect(c, w, h, 577, 177, 640, 260, 0xFF39464C);
        rect(c, w, h, 600, 177, 615, 247, 0xAA9BC1C6);
        rect(c, w, h, 604, 181, 608, 250, 0xDCE0EEF0);
        rect(c, w, h, 612, 190, 616, 254, 0x9096BFC5);
        rect(c, w, h, 592, 249, 624, 257, 0x8058A9B0);
    }

    private static void drawShore(DrawContext c, int w, int h) {
        // Stepped shorelines rather than complex polygons keep rendering light.
        rect(c, w, h, 0, 236, 48, 260, 0xFF263B2B);
        rect(c, w, h, 0, 260, 72, 294, 0xFF263B2B);
        rect(c, w, h, 0, 294, 132, 360, 0xFF263B2B);
        rect(c, w, h, 592, 242, 640, 270, 0xFF263A2A);
        rect(c, w, h, 570, 270, 640, 306, 0xFF263A2A);
        rect(c, w, h, 520, 306, 640, 360, 0xFF263A2A);

        // Foreground spruce trees.
        for (int i = 0; i < 5; i++) {
            int x = 8 + i * 24;
            drawPine(c, w, h, x, 342 - (i % 2) * 14,
                    9 + (i % 3) * 2, 46 + (i * 7 % 20),
                    (i % 2 == 0) ? 0xFF183A2A : 0xFF244A31);
        }
        for (int i = 0; i < 5; i++) {
            int x = 554 + i * 18;
            drawPine(c, w, h, x, 342 - (i % 2) * 12,
                    9 + (i % 3) * 2, 42 + (i * 9 % 20),
                    (i % 2 == 0) ? 0xFF173728 : 0xFF254A30);
        }

        // Cherry blossom canopy and a few flower patches.
        rect(c, w, h, 22, 218, 30, 292, 0xFF3B2927);
        rect(c, w, h, 5, 205, 55, 224, 0xFF804A58);
        rect(c, w, h, 16, 194, 70, 212, 0xFF945568);
        rect(c, w, h, 4, 220, 39, 235, 0xFFB66B80);

        for (int i = 0; i < 12; i++) {
            int x = 12 + (i * 31 % 120);
            int y = 314 + (i * 17 % 39);
            rect(c, w, h, x, y, x + 4, y + 4,
                    (i % 2 == 0) ? 0xFFFF9DB8 : 0xFFF6C2D3);
        }
        for (int i = 0; i < 10; i++) {
            int x = 494 + (i * 13 % 130);
            int y = 310 + (i * 19 % 42);
            rect(c, w, h, x, y, x + 4, y + 4,
                    (i % 2 == 0) ? 0xFFFFA6BD : 0xFFE9B7D0);
        }
    }

    private static void drawPine(
            DrawContext c, int w, int h,
            int x, int baseY, int halfWidth, int treeHeight, int leafColor
    ) {
        int crownY = baseY - treeHeight;
        int crownHeight = Math.max(6, treeHeight / 3);
        rect(c, w, h, x - 2, baseY - treeHeight / 3,
                x + 2, baseY, 0xFF49362A);
        rect(c, w, h, x - halfWidth, crownY + crownHeight,
                x + halfWidth, baseY - treeHeight / 3, leafColor);
        rect(c, w, h, x - Math.max(2, halfWidth / 2), crownY,
                x + Math.max(2, halfWidth / 2), crownY + crownHeight + 3,
                mix(leafColor, 0xFF6F9360, 0.18F));
    }

    private static int mix(int a, int b, float t) {
        t = Math.max(0.0F, Math.min(1.0F, t));
        int aa = (a >>> 24) & 255;
        int ar = (a >>> 16) & 255;
        int ag = (a >>> 8) & 255;
        int ab = a & 255;
        int ba = (b >>> 24) & 255;
        int br = (b >>> 16) & 255;
        int bg = (b >>> 8) & 255;
        int bb = b & 255;
        int alpha = Math.round(aa + (ba - aa) * t);
        int red = Math.round(ar + (br - ar) * t);
        int green = Math.round(ag + (bg - ag) * t);
        int blue = Math.round(ab + (bb - ab) * t);
        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }

    private static void rect(
            DrawContext context, int width, int height,
            int x1, int y1, int x2, int y2, int color
    ) {
        int left = x1 * width / DESIGN_WIDTH;
        int top = y1 * height / DESIGN_HEIGHT;
        int right = (x2 * width + DESIGN_WIDTH - 1) / DESIGN_WIDTH;
        int bottom = (y2 * height + DESIGN_HEIGHT - 1) / DESIGN_HEIGHT;
        if (right > left && bottom > top) {
            context.fill(left, top, right, bottom, color);
        }
    }

    private static int y(int height, int designY) {
        return designY * height / DESIGN_HEIGHT;
    }
}
