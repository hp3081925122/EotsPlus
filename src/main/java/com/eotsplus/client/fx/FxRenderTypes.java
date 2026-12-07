package com.eotsplus.client.fx;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

// 特效渲染类型定义：使用原版粒子着色器（gbuffers_textured_lit），兼容所有光影并保持顶点染色不发白。
public final class FxRenderTypes extends RenderType {
    private static final ResourceLocation WHITE = new ResourceLocation("minecraft", "textures/misc/white.png");
    private static final ShaderStateShard PARTICLE_VFX_SHADER = new ShaderStateShard(GameRenderer::getParticleShader);

    public static final RenderType FX = create("eotsplus_fx", DefaultVertexFormat.PARTICLE, VertexFormat.Mode.QUADS, 65536, false, true,
            CompositeState.builder()
                    .setShaderState(PARTICLE_VFX_SHADER)
                    .setTextureState(new TextureStateShard(WHITE, false, false))
                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                    .setCullState(NO_CULL)
                    .setLightmapState(LIGHTMAP)
                    .setWriteMaskState(COLOR_WRITE)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .setOutputState(PARTICLES_TARGET)
                    .createCompositeState(false));

    public static final RenderType GLOW = create("eotsplus_glow", DefaultVertexFormat.PARTICLE, VertexFormat.Mode.QUADS, 65536, false, true,
            CompositeState.builder()
                    .setShaderState(PARTICLE_VFX_SHADER)
                    .setTextureState(new TextureStateShard(WHITE, false, false))
                    .setTransparencyState(LIGHTNING_TRANSPARENCY)
                    .setCullState(NO_CULL)
                    .setLightmapState(LIGHTMAP)
                    .setWriteMaskState(COLOR_WRITE)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .setOutputState(PARTICLES_TARGET)
                    .createCompositeState(false));

    private FxRenderTypes() {
        super("", DefaultVertexFormat.PARTICLE, VertexFormat.Mode.QUADS, 256, false, false, () -> {}, () -> {});
    }
}
