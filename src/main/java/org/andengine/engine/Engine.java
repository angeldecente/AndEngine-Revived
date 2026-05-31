package org.andengine.engine;

import android.view.Choreographer;
import android.opengl.GLES30;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * AndEngine Moderno - Motor principal con Choreographer para VSYNC.
 * Escrito desde cero para SDK 34. Sin FloatMath, sin BuildConfig, sin Apache HTTP.
 */
public class Engine implements Choreographer.FrameCallback {
    private final Choreographer mChoreographer;
    private final CopyOnWriteArrayList<IUpdateHandler> mUpdateHandlers = new CopyOnWriteArrayList<>();
    private boolean mRunning = false;
    private long mLastFrameTimeNanos = 0;
    private float mDeltaSeconds = 0;
    private float mFps = 0;
    private int mFrameCount = 0;
    private float mFpsAccumulator = 0;
    private IEngineCallback mCallback;

    public interface IEngineCallback {
        void onUpdate(float deltaSeconds);
        void onDrawFrame();
    }

    public Engine() {
        mChoreographer = Choreographer.getInstance();
    }

    public void setCallback(IEngineCallback callback) {
        mCallback = callback;
    }

    public void start() {
        if (mRunning) return;
        mRunning = true;
        mLastFrameTimeNanos = System.nanoTime();
        mChoreographer.postFrameCallback(this);
    }

    public void stop() {
        mRunning = false;
        mChoreographer.removeFrameCallback(this);
    }

    @Override
    public void doFrame(long frameTimeNanos) {
        if (!mRunning) return;

        // Calcular delta en segundos (limitado a 50ms para evitar pausas)
        mDeltaSeconds = Math.min((frameTimeNanos - mLastFrameTimeNanos) / 1_000_000_000.0f, 0.05f);
        mLastFrameTimeNanos = frameTimeNanos;

        // Calcular FPS
        mFrameCount++;
        mFpsAccumulator += mDeltaSeconds;
        if (mFpsAccumulator >= 1.0f) {
            mFps = mFrameCount / mFpsAccumulator;
            mFrameCount = 0;
            mFpsAccumulator = 0;
        }

        // Update handlers
        for (IUpdateHandler handler : mUpdateHandlers) {
            handler.onUpdate(mDeltaSeconds);
        }

        // Callback del motor
        if (mCallback != null) {
            mCallback.onUpdate(mDeltaSeconds);
            GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT | GLES30.GL_DEPTH_BUFFER_BIT);
            mCallback.onDrawFrame();
        }

        // Próximo frame
        mChoreographer.postFrameCallback(this);
    }

    public void registerUpdateHandler(IUpdateHandler handler) {
        mUpdateHandlers.add(handler);
    }

    public void unregisterUpdateHandler(IUpdateHandler handler) {
        mUpdateHandlers.remove(handler);
    }

    public float getFps() { return mFps; }
    public float getDeltaSeconds() { return mDeltaSeconds; }
    public boolean isRunning() { return mRunning; }

    public interface IUpdateHandler {
        void onUpdate(float deltaSeconds);
    }
}