package io.github.xfacthd.atlasviewer.client.util;

import com.mojang.renderpearl.api.textures.GpuTextureView;

public interface IMipAwareTextureAtlas {
    default GpuTextureView atlasview$getMippedTextureView(int mipLevel) {
        throw new UnsupportedOperationException("Not injected");
    }
}
