package ru.jennarobloxru.transparentpanorama;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.CubeMapRenderer;
import net.minecraft.client.gui.RotatingCubeMapRenderer;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

public final class PanoramaRenderer {
    private static final Identifier PANORAMA_TEXTURE =
            new Identifier("minecraft", "textures/gui/title/background/panorama");

    private static CubeMapRenderer cubeMap;
    private static RotatingCubeMapRenderer rotatingRenderer;
    private static boolean initialized;

    private PanoramaRenderer() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();

        cubeMap = new CubeMapRenderer(PANORAMA_TEXTURE);
        rotatingRenderer = new RotatingCubeMapRenderer(cubeMap);

        cubeMap.loadTexturesAsync(
                client.getTextureManager(),
                Util.getMainWorkerExecutor()
        );

        initialized = true;
    }

    public static void render(float tickDelta) {
        if (!initialized || rotatingRenderer == null) {
            return;
        }

        rotatingRenderer.render(tickDelta, 1.0F);
    }
}
