package ru.jennarobloxru.transparentpanorama;

import net.fabricmc.api.ClientModInitializer;

public final class TransparentPanorama implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        PanoramaRenderer.initialize();
    }
}
