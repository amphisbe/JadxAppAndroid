package com.ss.texturerender;

import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class AdaptiveGradingWrapper {
    private static final int HEIGHT_DEFAULT = 720;
    private static final String LOG_TAG = "AdaptiveGradingWrapper";
    private static final int MAX_RETRY_COUNT = 3;
    private static final String VIDEO_ADAPTIVE_GRADING_CLASS_NAME = "com.bytedance.bmf_mods.AdaptiveGrading";
    private static final int WIDTH_DEFAULT = 1440;
    private float[] mBrightnessThreshold;
    private String mCacheFile;
    private float[] mContrastThreshold;
    private int mMaxHeight;
    private int mMaxWidth;
    private float[] mSaturationThreshold;
    private int mTexType;
    private Object mAdaptiveGradingObject = null;
    private Method mInitMethod = null;
    private Method mProcessMethod = null;
    private Method mProcessOesMethod = null;
    private Method mFreeMethod = null;
    private int mMaxInitRetryCount = 0;

    public AdaptiveGradingWrapper(int i7) {
        this.mTexType = i7;
        TextureRenderLog.i(i7, LOG_TAG, "new AdaptiveGradingWrapper");
    }

    private void _initObjAndMethod() {
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, VIDEO_ADAPTIVE_GRADING_CLASS_NAME);
            if (clzUsingPluginLoader != null) {
                Class cls = Integer.TYPE;
                this.mInitMethod = clzUsingPluginLoader.getDeclaredMethod("Init", cls, cls, String.class, float[].class, float[].class, float[].class);
                Class cls2 = Float.TYPE;
                Class cls3 = Boolean.TYPE;
                this.mProcessMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessTexture", cls, cls, cls, cls2, cls2, cls2, cls2, cls2, cls2, cls3);
                this.mProcessOesMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessOesTexture", cls, cls, cls, float[].class, cls2, cls2, cls2, cls2, cls2, cls2, cls3);
                this.mFreeMethod = clzUsingPluginLoader.getDeclaredMethod("Free", null);
                this.mAdaptiveGradingObject = clzUsingPluginLoader.newInstance();
            }
        } catch (Exception e2) {
            TextureRenderLog.e(this.mTexType, LOG_TAG, "VideoOCLSR get fail:" + e2.toString());
            this.mAdaptiveGradingObject = null;
            this.mInitMethod = null;
            this.mFreeMethod = null;
            this.mProcessMethod = null;
        }
    }

    private Object _invokeMethod(Method method, Object obj, Object... objArr) {
        if (method == null || obj == null) {
            return null;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (Exception e2) {
            TextureRenderLog.e(this.mTexType, LOG_TAG, e2.toString());
            return null;
        }
    }

    public void free() {
        _invokeMethod(this.mFreeMethod, this.mAdaptiveGradingObject, new Object[0]);
        this.mAdaptiveGradingObject = null;
        this.mInitMethod = null;
        this.mFreeMethod = null;
        this.mProcessMethod = null;
    }

    public boolean init(int i7, int i9, @NonNull String str, float[] fArr, float[] fArr2, float[] fArr3) {
        if (this.mAdaptiveGradingObject == null || this.mInitMethod == null) {
            _initObjAndMethod();
        }
        if (i7 <= 0) {
            i7 = WIDTH_DEFAULT;
        }
        this.mMaxWidth = i7;
        if (i9 <= 0) {
            i9 = 720;
        }
        this.mMaxHeight = i9;
        this.mCacheFile = str;
        this.mBrightnessThreshold = fArr;
        this.mContrastThreshold = fArr2;
        this.mSaturationThreshold = fArr3;
        Object obj_invokeMethod = _invokeMethod(this.mInitMethod, this.mAdaptiveGradingObject, Integer.valueOf(i7), Integer.valueOf(this.mMaxHeight), str, fArr, fArr2, fArr3);
        if (obj_invokeMethod != null && (obj_invokeMethod instanceof Integer) && ((Integer) obj_invokeMethod).intValue() >= 0) {
            return true;
        }
        TextureRenderLog.i(this.mTexType, "AdaptiveGrading", "AdaptiveGrading init error:" + obj_invokeMethod);
        free();
        return false;
    }

    public int process(int i7, int i9, int i10, float f5, float f10, float f11, float f12, float f13, float f14, boolean z3) {
        Object obj = this.mAdaptiveGradingObject;
        if (obj == null || this.mInitMethod == null) {
            TextureRenderLog.i(this.mTexType, "AdaptiveGrading", "AdaptiveGrading mInitMethod null");
            return i7;
        }
        if (i7 < 0 || i9 <= 0 || i10 <= 0) {
            TextureRenderLog.i(this.mTexType, "AdaptiveGrading", "AdaptiveGrading width height = 0");
            return i7;
        }
        Object obj_invokeMethod = _invokeMethod(this.mProcessMethod, obj, Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), Float.valueOf(f5), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Boolean.valueOf(z3));
        if (obj_invokeMethod != null && (obj_invokeMethod instanceof Integer)) {
            Integer num = (Integer) obj_invokeMethod;
            if (num.intValue() >= 0) {
                return num.intValue();
            }
        }
        return i7;
    }

    public int processOES(int i7, int i9, int i10, float[] fArr, float f5, float f10, float f11, float f12, float f13, float f14, boolean z3) {
        Object obj = this.mAdaptiveGradingObject;
        if (obj == null || this.mInitMethod == null) {
            TextureRenderLog.i(this.mTexType, "AdaptiveGrading", "AdaptiveGrading oes mInitMethod null");
            return i7;
        }
        if (i7 < 0 || i9 <= 0 || i10 <= 0) {
            TextureRenderLog.i(this.mTexType, "AdaptiveGrading", "AdaptiveGrading oes width height = 0");
            return i7;
        }
        Object obj_invokeMethod = _invokeMethod(this.mProcessOesMethod, obj, Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), fArr, Float.valueOf(f5), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Boolean.valueOf(z3));
        if (obj_invokeMethod != null && (obj_invokeMethod instanceof Integer)) {
            Integer num = (Integer) obj_invokeMethod;
            if (num.intValue() >= 0) {
                return num.intValue();
            }
        }
        return i7;
    }
}
