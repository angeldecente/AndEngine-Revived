package org.andengine.camera;

/**
 * Camara 2D moderna. Sin herencia compleja.
 */
public class Camera {
    private float mX, mY;
    private float mWidth, mHeight;
    private float mMinX, mMinY, mMaxX, mMaxY;
    private float mRotation = 0;
    private float mZoom = 1.0f;

    public Camera(float x, float y, float width, float height) {
        this.mX = x;
        this.mY = y;
        this.mWidth = width;
        this.mHeight = height;
        setBounds(x, y, x + width, y + height);
    }

    public void setBounds(float minX, float minY, float maxX, float maxY) {
        this.mMinX = minX;
        this.mMinY = minY;
        this.mMaxX = maxX;
        this.mMaxY = maxY;
    }

    public void setPosition(float x, float y) {
        this.mX = Math.max(mMinX, Math.min(x, mMaxX - mWidth));
        this.mY = Math.max(mMinY, Math.min(y, mMaxY - mHeight));
    }

    public void setCenter(float centerX, float centerY) {
        setPosition(centerX - mWidth / 2, centerY - mHeight / 2);
    }

    public float getX() { return mX; }
    public float getY() { return mY; }
    public float getWidth() { return mWidth; }
    public float getHeight() { return mHeight; }
    public float getCenterX() { return mX + mWidth / 2; }
    public float getCenterY() { return mY + mHeight / 2; }
    public float getRotation() { return mRotation; }
    public void setRotation(float rotation) { this.mRotation = rotation; }
    public float getZoom() { return mZoom; }
    public void setZoom(float zoom) { this.mZoom = Math.max(0.1f, zoom); }

    public boolean isVisible(float entityX, float entityY, float entityWidth, float entityHeight) {
        return entityX + entityWidth > mX && entityX < mX + mWidth
            && entityY + entityHeight > mY && entityY < mY + mHeight;
    }
}