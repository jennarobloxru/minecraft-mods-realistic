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

    /**
     * The client texture manager is not available during
     * ClientModInitializer.onInitializeClient(). Initialize lazily
     * when a screen is actually being rendered instead.
     */
    private static void initializeIfNeeded() {
        if (initialized) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getTextureManager() == null) {
            return;
        }

        CubeMapRenderer newCubeMap = new CubeMapRenderer(PANORAMA_TEXTURE);
        RotatingCubeMapRenderer newRotatingRenderer =
                new RotatingCubeMapRenderer(newCubeMap);

        newCubeMap.loadTexturesAsync(
                client.getTextureManager(),
                Util.getMainWorkerExecutor()
        );

        cubeMap = newCubeMap;
        rotatingRenderer = newRotatingRenderer;
        initialized = true;
    }

    public static void render(float tickDelta) {
        initializeIfNeeded();

        if (!initialized || rotatingRenderer == null) {
            return;
        }

        rotatingRenderer.render(tickDelta, 1.0F);
    }
}
