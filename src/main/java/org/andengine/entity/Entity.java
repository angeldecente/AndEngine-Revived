package org.andengine.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad base para objetos 2D en escena.
 */
public class Entity {
    protected float mX, mY;
    protected float mWidth, mHeight;
    protected float mScaleX = 1.0f, mScaleY = 1.0f;
    protected float mRotation = 0;
    protected float mRed = 1.0f, mGreen = 1.0f, mBlue = 1.0f, mAlpha = 1.0f;
    protected boolean mVisible = true;
    protected Entity mParent;
    protected List<Entity> mChildren = new ArrayList<>();
    protected Object mUserData;

    public Entity() {}
    public Entity(float x, float y) { this.mX = x; this.mY = y; }
    public Entity(float x, float y, float width, float height) {
        this.mX = x; this.mY = y; this.mWidth = width; this.mHeight = height;
    }

    public void onUpdate(float deltaSeconds) {
        if (!mVisible) return;
        for (Entity child : mChildren) {
            child.onUpdate(deltaSeconds);
        }
    }

    public void onDraw(float[] mvpMatrix) {
        if (!mVisible) return;
        // Draw self (override in subclasses)
        for (Entity child : mChildren) {
            child.onDraw(mvpMatrix);
        }
    }

    public void attachChild(Entity child) {
        child.mParent = this;
        mChildren.add(child);
    }

    public void detachChild(Entity child) {
        mChildren.remove(child);
        child.mParent = null;
    }

    public void detachSelf() {
        if (mParent != null) {
            mParent.detachChild(this);
        }
    }

    // Position
    public float getX() { return mX; }
    public void setX(float x) { this.mX = x; }
    public float getY() { return mY; }
    public void setY(float y) { this.mY = y; }
    public void setPosition(float x, float y) { this.mX = x; this.mY = y; }

    // Size
    public float getWidth() { return mWidth * mScaleX; }
    public float getHeight() { return mHeight * mScaleY; }
    public void setSize(float width, float height) { this.mWidth = width; this.mHeight = height; }

    // Scale
    public float getScaleX() { return mScaleX; }
    public float getScaleY() { return mScaleY; }
    public void setScale(float scale) { this.mScaleX = scale; this.mScaleY = scale; }
    public void setScale(float sx, float sy) { this.mScaleX = sx; this.mScaleY = sy; }

    // Rotation
    public float getRotation() { return mRotation; }
    public void setRotation(float rotation) { this.mRotation = rotation; }

    // Color
    public void setColor(float r, float g, float b) { this.mRed = r; this.mGreen = g; this.mBlue = b; }
    public void setAlpha(float alpha) { this.mAlpha = alpha; }
    public float getRed() { return mRed; }
    public float getGreen() { return mGreen; }
    public float getBlue() { return mBlue; }
    public float getAlpha() { return mAlpha; }

    // Visibility
    public boolean isVisible() { return mVisible; }
    public void setVisible(boolean visible) { this.mVisible = visible; }

    // User data
    public void setUserData(Object data) { this.mUserData = data; }
    public Object getUserData() { return mUserData; }

    // Bounds
    public float getLeft() { return mX; }
    public float getTop() { return mY; }
    public float getRight() { return mX + getWidth(); }
    public float getBottom() { return mY + getHeight(); }

    public boolean contains(float px, float py) {
        return px >= getLeft() && px <= getRight() && py >= getTop() && py <= getBottom();
    }
}