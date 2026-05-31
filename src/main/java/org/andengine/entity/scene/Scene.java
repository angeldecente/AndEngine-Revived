package org.andengine.entity.scene;

import org.andengine.camera.Camera;
import org.andengine.entity.Entity;
import org.andengine.engine.Engine;
import java.util.ArrayList;
import java.util.List;

/**
 * Escena 2D moderna. Contenedor de entidades con background color.
 */
public class Scene {
    private final List<Entity> mChildren = new ArrayList<>();
    private float mBgRed = 0.0f, mBgGreen = 0.0f, mBgBlue = 0.0f;
    private Camera mCamera;
    private OnSceneTouchListener mTouchListener;

    public interface OnSceneTouchListener {
        boolean onSceneTouchEvent(float x, float y, int action);
    }

    public Scene() {}
    public Scene(Camera camera) { this.mCamera = camera; }

    public void setCamera(Camera camera) { this.mCamera = camera; }
    public Camera getCamera() { return mCamera; }

    public void setBackgroundColor(float r, float g, float b) {
        mBgRed = r; mBgGreen = g; mBgBlue = b;
    }
    public float getBgRed() { return mBgRed; }
    public float getBgGreen() { return mBgGreen; }
    public float getBgBlue() { return mBgBlue; }

    public void attachChild(Entity entity) {
        mChildren.add(entity);
    }

    public void detachChild(Entity entity) {
        mChildren.remove(entity);
    }

    public void clear() {
        mChildren.clear();
    }

    public List<Entity> getChildren() { return mChildren; }

    public void onUpdate(float deltaSeconds) {
        for (Entity child : mChildren) {
            child.onUpdate(deltaSeconds);
        }
    }

    public void onDraw(float[] mvpMatrix) {
        for (Entity child : mChildren) {
            child.onDraw(mvpMatrix);
        }
    }

    public void setOnSceneTouchListener(OnSceneTouchListener listener) {
        mTouchListener = listener;
    }

    public boolean onTouchEvent(float x, float y, int action) {
        return mTouchListener != null && mTouchListener.onSceneTouchEvent(x, y, action);
    }
}