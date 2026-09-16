package io.github.xfacthd.atlasviewer.client.screen.state;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

public record FloatColoredRectangleRenderState(
        RenderPipeline pipeline,
        Matrix3x2f pose,
        float x0,
        float y0,
        float x1,
        float y1,
        int col1,
        int col2,
        @Nullable ScreenRectangle scissorArea,
        @Nullable ScreenRectangle bounds
) implements GuiElementRenderState {
    @Override
    public void buildVertices(VertexConsumer consumer) {
        consumer.addVertexWith2DPose(pose(), x0(), y0()).setColor(col1());
        consumer.addVertexWith2DPose(pose(), x0(), y1()).setColor(col2());
        consumer.addVertexWith2DPose(pose(), x1(), y1()).setColor(col2());
        consumer.addVertexWith2DPose(pose(), x1(), y0()).setColor(col1());
    }

    @Override
    public TextureSetup textureSetup() {
        return TextureSetup.noTexture();
    }
}
