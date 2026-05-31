package org.andengine.entity.sprite;

import android.opengl.GLES30;
import android.opengl.Matrix;
import org.andengine.entity.Entity;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * Sprite 2D con soporte OpenGL ES 3.0.
 * Renderiza texturas usando shaders modernos.
 */
public class Sprite extends Entity {
    private FloatBuffer mVertexBuffer;
    private int mTextureId = -1;
    private boolean mFlipX = false, mFlipY = false;

    private static final float[] VERTICES = {
        -0.5f, -0.5f, 0.0f, 0.0f, 0.0f,  // bottom-left
         0.5f, -0.5f, 0.0f, 1.0f, 0.0f,  // bottom-right
        -0.5f,  0.5f, 0.0f, 0.0f, 1.0f,  // top-left
         0.5f,  0.5f, 0.0f, 1.0f, 1.0f   // top-right
    };

    public Sprite() {
        initBuffer();
    }

    public Sprite(float x, float y, float width, float height) {
        super(x, y, width, height);
        initBuffer();
    }

    private void initBuffer() {
        ByteBuffer bb = ByteBuffer.allocateDirect(VERTICES.length * 4);
        bb.order(ByteOrder.nativeOrder());
        mVertexBuffer = bb.asFloatBuffer();
        mVertexBuffer.put(VERTICES);
        mVertexBuffer.position(0);
    }

    public void setTexture(int textureId) { mTextureId = textureId; }
    public int getTextureId() { return mTextureId; }

    public void setFlipX(boolean flip) { mFlipX = flip; }
    public void setFlipY(boolean flip) { mFlipY = flip; }

    @Override
    public void onDraw(float[] mvpMatrix) {
        if (mTextureId < 0 || !isVisible()) return;

        GLES30.glBindTexture(GLES30.GL_TEXTURE_2D, mTextureId);
        GLES30.glUniformMatrix4fv(0, 1, false, mvpMatrix, 0);

        // Vertex attributes
        GLES30.glVertexAttribPointer(0, 3, GLES30.GL_FLOAT, false, 20, mVertexBuffer);
        GLES30.glEnableVertexAttribArray(0);
        mVertexBuffer.position(3);
        GLES30.glVertexAttribPointer(1, 2, GLES30.GL_FLOAT, false, 20, mVertexBuffer);
        GLES30.glEnableVertexAttribArray(1);

        GLES30.glDrawArrays(GLES30.GL_TRIANGLE_STRIP, 0, 4);

        GLES30.glDisableVertexAttribArray(0);
        GLES30.glDisableVertexAttribArray(1);

        // Draw children
        super.onDraw(mvpMatrix);
    }
}