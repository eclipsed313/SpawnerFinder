package com.example.spawnerfinder.client;

import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;

/** Line render type with depth testing disabled so outlines show through blocks. */
public final class SpawnerFinderRenderTypes extends RenderStateShard {
    public static final RenderType XRAY_LINES = RenderType.create(
            "spawnerfinder_xray_lines",
            DefaultVertexFormat.POSITION_COLOR_NORMAL,
            VertexFormat.Mode.LINES,
            256,
            false,
            false,
            RenderType.CompositeState.builder()
                    .setShaderState(RENDERTYPE_LINES_SHADER)
                    .setDepthTestState(NO_DEPTH_TEST)
                    .setCullState(NO_CULL)
                    .setWriteMaskState(COLOR_WRITE)
                    .createCompositeState(false)
    );

    private SpawnerFinderRenderTypes() {
        super(null, null, null);
    }
}
