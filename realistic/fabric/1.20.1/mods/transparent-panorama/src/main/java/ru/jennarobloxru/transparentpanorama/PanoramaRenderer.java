package ru.jennarobloxru.transparentpanorama;

import net.minecraft.client.gui.DrawContext;

/**
 * Own, asset-free panorama for the Transparent Panorama menu screens.
 *
 * The landscape is drawn in a 640x360 virtual canvas and scaled to the
 * current GUI size. Keeping it procedural means the mod never depends on
 * a missing external texture file or a vanilla panorama resource.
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

        // Deep blue sky fading into a warm sunset.
        for (int y = 0; y < 222; y += 2) {
            float t = y / 222.0F;
            int color = mix(0xFF28365F, 0xFFFFA45F, t);
            fill(context, width, height, 0, y, DESIGN_WIDTH, y + 2, color);
        }

        drawClouds(context, width, height);
        drawDistantMountains(context, width, height);

        // A square sun and the warm haze around it.
        rect(context, width, height, 90, 124, 146, 180, 0x20FFE3A2);
        rect(context, width, height, 98, 132, 138, 172, 0x45FFE7AE);
        rect(context, width, height, 106, 140, 130, 164, 0xFFFFF0C4);

        drawWater(context, width, height);
        drawFarForest(context, width, height);
        drawWaterfall(context, width, height);
        drawNearShore(context, width, height);

        // A soft veil keeps the vanilla white pixel font readable.
        rect(context, width, height, 0, 0, DESIGN_WIDTH, DESIGN_HEIGHT, 0x1A000817);
    }

    private static void drawClouds(DrawContext c, int w, int h) {
        int cloud = 0x36FFE0C2;
        rect(c, w, h, 18, 40, 106, 46, cloud);
        rect(c, w, h, 34, 32, 124, 38, cloud);
        rect(c, w, h, 190, 56, 280, 62, 0x26FFD8C3);
        rect(c, w, h, 210, 48, 304, 54, 0x26FFD8C3);
        rect(c, w, h, 386, 30, 478, 36, 0x30D8C8EA);
        rect(c, w, h, 410, 22, 500, 28, 0x30D8C8EA);
        rect(c, w, h, 520, 64, 626, 70, 0x30FFD4BB);
    }

    private static void drawDistantMountains(DrawContext c, int w, int h) {
        polygon(c, w, h, new int[][] {
                {0, 218}, {0, 185}, {54, 139}, {88, 174}, {132, 116},
                {176, 180}, {222, 142}, {267, 189}, {318, 130},
                {368, 184}, {420, 112}, {472, 177}, {530, 125},
                {584, 178}, {640, 139}, {640, 228}
        }, 0xFF53617B);

        polygon(c, w, h, new int[][] {
                {0, 226}, {68, 184}, {114, 202}, {171, 159},
                {220, 210}, {275, 172}, {330, 212}, {389, 164},
                {444, 207}, {502, 166}, {560, 208}, {640, 177},
                {640, 238}
        }, 0xFF394C63);

        // Snow caps on the tallest peaks.
        polygon(c, w, h, new int[][] {
                {101, 155}, {132, 116}, {157, 153}, {143, 145},
                {132, 151}, {122, 141}
        }, 0xFFE2E4E8);
        polygon(c, w, h, new int[][] {
                {388, 150}, {420, 112}, {449, 154}, {434, 145},
                {420, 153}, {408, 137}
        }, 0xFFE8E8E6);
        polygon(c, w, h, new int[][] {
                {500, 163}, {530, 125}, {559, 165}, {543, 153},
                {530, 161}, {518, 148}
        }, 0xFFD9E0E8);
    }

    private static void drawWater(DrawContext c, int w, int h) {
        for (int y = 208; y < DESIGN_HEIGHT; y += 2) {
            float t = (y - 208) / 152.0F;
            fill(c, w, h, 0, y, DESIGN_WIDTH, y + 2,
                    mix(0xFFB96E60, 0xFF172B3A, t));
        }

        // Long broken bands catch the sunset reflection.
        rect(c, w, h, 104, 210, 142, 214, 0xBFFFF0AE);
        rect(c, w, h, 112, 218, 150, 221, 0xA0FFD58B);
        rect(c, w, h, 122, 226, 158, 229, 0x90F5B879);
        rect(c, w, h, 130, 237, 168, 240, 0x80F8C58A);
        rect(c, w, h, 145, 250, 180, 253, 0x70E6A978);
        rect(c, w, h, 158, 266, 192, 269, 0x60E9A679);

        for (int i = 0; i < 24; i++) {
            int y = 216 + i * 5;
            int x = 70 + (i * 37 % 180);
            int len = 12 + (i * 11 % 34);
            rect(c, w, h, x, y, x + len, y + 1, 0x35FFE0B0);
        }

        // Cool reflections under the distant mountains.
        for (int i = 0; i < 20; i++) {
            int y = 224 + i * 6;
            int x = 260 + (i * 53 % 350);
            rect(c, w, h, x, y, x + 18 + (i % 5) * 7, y + 1, 0x263D7085);
        }
    }

    private static void drawFarForest(DrawContext c, int w, int h) {
        rect(c, w, h, 0, 190, DESIGN_WIDTH, 226, 0xFF1B3938);
        for (int i = 0; i < 34; i++) {
            int x = i * 20 - 8;
            int base = 213 + (i * 7 % 16);
            int treeHeight = 24 + (i * 13 % 27);
            drawPine(c, w, h, x, base, 8 + (i % 3), treeHeight,
                    (i % 2 == 0) ? 0xFF173B35 : 0xFF20483B);
        }
    }

    private static void drawWaterfall(DrawContext c, int w, int h) {
        polygon(c, w, h, new int[][] {
                {565, 172}, {640, 158}, {640, 276}, {590, 256}
        }, 0xFF39464C);
        rect(c, w, h, 600, 176, 615, 247, 0xAA9BC1C6);
        rect(c, w, h, 604, 181, 608, 250, 0xDCE0EEF0);
        rect(c, w, h, 612, 190, 616, 254, 0x9096BFC5);
        rect(c, w, h, 592, 249, 624, 257, 0x8058A9B0);
    }

    private static void drawNearShore(DrawContext c, int w, int h) {
        polygon(c, w, h, new int[][] {
                {0, 232}, {54, 226}, {97, 242}, {140, 270},
                {178, 360}, {0, 360}
        }, 0xFF263B2B);
        polygon(c, w, h, new int[][] {
                {640, 245}, {600, 232}, {568, 248}, {548, 278},
                {520, 360}, {640, 360}
        }, 0xFF263A2A);

        // Foreground grass and blocky trees.
        for (int i = 0; i < 13; i++) {
            int x = 4 + i * 13;
            drawPine(c, w, h, x, 330 + (i * 9 % 30),
                    12 + (i % 3) * 3, 50 + (i * 7 % 36),
                    (i % 2 == 0) ? 0xFF183A2A : 0xFF244A31);
        }
        for (int i = 0; i < 13; i++) {
            int x = 562 + i * 7;
            drawPine(c, w, h, x, 330 + (i * 11 % 30),
                    11 + (i % 3) * 3, 46 + (i * 9 % 35),
                    (i % 2 == 0) ? 0xFF173728 : 0xFF254A30);
        }

        // Pink flowers add a small contrasting foreground detail.
        for (int i = 0; i < 34; i++) {
            int x = 16 + (i * 29 % 164);
            int y = 304 + (i * 17 % 53);
            rect(c, w, h, x, y, x + 3, y + 3,
                    (i % 2 == 0) ? 0xFFFF9DB8 : 0xFFF6C2D3);
        }
        for (int i = 0; i < 28; i++) {
            int x = 472 + (i * 31 % 150);
            int y = 300 + (i * 13 % 55);
            rect(c, w, h, x, y, x + 3, y + 3,
                    (i % 2 == 0) ? 0xFFFFA6BD : 0xFFE9B7D0);
        }

        // A small cherry tree silhouette on the upper left shore.
        rect(c, w, h, 28, 220, 34, 290, 0xFF3B2927);
        rect(c, w, h, 12, 210, 62, 227, 0xFF633A43);
        rect(c, w, h, 5, 202, 48, 218, 0xFF804A58);
        rect(c, w, h, 20, 194, 70, 210, 0xFF945568);
        rect(c, w, h, 10, 216, 40, 231, 0xFFB66B80);
    }

    private static void drawPine(
            DrawContext c, int w, int h,
            int x, int baseY, int halfWidth, int treeHeight, int leafColor
    ) {
        int trunkWidth = Math.max(2, halfWidth / 3);
        rect(c, w, h, x - trunkWidth / 2, baseY - treeHeight / 3,
                x + (trunkWidth + 1) / 2, baseY, 0xFF49362A);
        for (int layer = 0; layer < 4; layer++) {
            int layerY = baseY - treeHeight + layer * (treeHeight / 4);
            int spread = Math.max(2, halfWidth - layer * (halfWidth / 5));
            rect(c, w, h, x - spread, layerY, x + spread + 1,
                    layerY + Math.max(5, treeHeight / 3),
                    layer % 2 == 0 ? leafColor : mix(leafColor, 0xFF4D7950, 0.2F));
        }
        rect(c, w, h, x - halfWidth / 2, baseY - treeHeight - 2,
                x + halfWidth / 2 + 1, baseY - treeHeight + 5,
                mix(leafColor, 0xFF6F9360, 0.18F));
    }

    private static void polygon(DrawContext c, int w, int h, int[][] points, int color) {
        int minY = DESIGN_HEIGHT;
        int maxY = 0;
        for (int[] point : points) {
            minY = Math.min(minY, point[1]);
            maxY = Math.max(maxY, point[1]);
        }

        for (int y = minY; y < maxY; y++) {
            float minX = Float.POSITIVE_INFINITY;
            float maxX = Float.NEGATIVE_INFINITY;
            for (int i = 0; i < points.length; i++) {
                int[] a = points[i];
                int[] b = points[(i + 1) % points.length];
                if ((a[1] <= y && b[1] > y) || (b[1] <= y && a[1] > y)) {
                    float x = a[0] + (float) (y - a[1]) * (b[0] - a[0])
                            / (float) (b[1] - a[1]);
                    minX = Math.min(minX, x);
                    maxX = Math.max(maxX, x);
                }
            }
            if (minX != Float.POSITIVE_INFINITY && maxX > minX) {
                fill(c, w, h, (int) minX, y, (int) Math.ceil(maxX), y + 1, color);
            }
        }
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
        fill(context, width, height, x1, y1, x2, y2, color);
    }

    private static void fill(
            DrawContext context, int width, int height,
            int x1, int y1, int x2, int y2, int color
    ) {
        int left = x1 * width / DESIGN_WIDTH;
        int top = y1 * height / DESIGN_HEIGHT;
        int right = (x2 * width + DESIGN_WIDTH - 1) / DESIGN_WIDTH;
        int bottom = (y2 * height + DESIGN_HEIGHT - 1) / DESIGN_HEIGHT;
        context.fill(left, top, right, bottom, color);
    }
}
