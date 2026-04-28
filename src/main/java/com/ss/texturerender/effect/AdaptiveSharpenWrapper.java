package com.ss.texturerender.effect;

import com.ss.texturerender.SharpenBaseWrapper;
import com.ss.texturerender.TextureRenderHelper;
import com.ss.texturerender.TextureRenderLog;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class AdaptiveSharpenWrapper extends SharpenBaseWrapper {
    private static final String LOG_TAG = "TR_AdaptiveSharpenWrapper";
    private static final String VIDEO_SHARPEN_CLASS_NAME = "com.ss.lens.algorithm.AdaptiveSharpen";
    private Method mGetOutputMethod;
    private Method mInitMethod;
    private Method mProcessMethod;
    private Method mProcessOESMethod;
    private Method mReleaseMethod;
    private Object mSharpenObject;
    private int mTexType;

    public AdaptiveSharpenWrapper(int i7) {
        this.mSharpenObject = null;
        this.mInitMethod = null;
        this.mProcessMethod = null;
        this.mProcessOESMethod = null;
        this.mGetOutputMethod = null;
        this.mReleaseMethod = null;
        this.mTexType = i7;
        TextureRenderLog.i(i7, LOG_TAG, "new AdaptiveSharpenWrapper");
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, VIDEO_SHARPEN_CLASS_NAME);
            if (clzUsingPluginLoader != null) {
                Class cls = Boolean.TYPE;
                Class cls2 = Integer.TYPE;
                this.mInitMethod = clzUsingPluginLoader.getDeclaredMethod("InitAdaptiveSharpen", cls, cls2, cls2, cls2);
                Class cls3 = Float.TYPE;
                this.mProcessMethod = clzUsingPluginLoader.getDeclaredMethod("AdaptiveSharpenProcess", cls2, cls2, cls2, cls, cls2, cls3, cls3, cls3, cls2);
                this.mProcessOESMethod = clzUsingPluginLoader.getDeclaredMethod("AdaptiveSharpenOesProcess", cls2, cls2, cls2, float[].class, cls, cls2, cls3, cls3, cls3, cls2);
                this.mGetOutputMethod = clzUsingPluginLoader.getDeclaredMethod("GetAdaptiveSharpenOutput", null);
                this.mReleaseMethod = clzUsingPluginLoader.getDeclaredMethod("ReleaseAdaptiveSharpen", null);
                this.mSharpenObject = clzUsingPluginLoader.newInstance();
            }
        } catch (Exception e2) {
            TextureRenderLog.i(this.mTexType, LOG_TAG, "AdaptiveSharpen get fail:" + e2.toString());
            this.mSharpenObject = null;
            this.mInitMethod = null;
            this.mProcessMethod = null;
            this.mGetOutputMethod = null;
            this.mReleaseMethod = null;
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

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenOesProcess(int i7, int i9, int i10, float[] fArr, boolean z3, int i11, float f5, float f10, float f11, int i12) {
        Method method;
        Object obj_invokeMethod;
        Object obj = this.mSharpenObject;
        if (obj == null || (method = this.mProcessOESMethod) == null || (obj_invokeMethod = _invokeMethod(method, obj, Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), fArr, Boolean.valueOf(z3), Integer.valueOf(i11), Float.valueOf(f5), Float.valueOf(f10), Float.valueOf(f11), Integer.valueOf(i12))) == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenProcess(int i7, int i9, int i10, boolean z3, int i11, float f5, float f10, float f11, int i12) {
        Method method;
        Object obj_invokeMethod;
        Object obj = this.mSharpenObject;
        if (obj == null || (method = this.mProcessMethod) == null || (obj_invokeMethod = _invokeMethod(method, obj, Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z3), Integer.valueOf(i11), Float.valueOf(f5), Float.valueOf(f10), Float.valueOf(f11), Integer.valueOf(i12))) == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int GetAdaptiveSharpenOutput() {
        Method method;
        Object obj_invokeMethod;
        Object obj = this.mSharpenObject;
        if (obj == null || (method = this.mGetOutputMethod) == null || (obj_invokeMethod = _invokeMethod(method, obj, new Object[0])) == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public boolean InitAdaptiveSharpen(boolean z3, int i7, int i9, int i10) {
        Method method;
        Object obj_invokeMethod;
        Object obj = this.mSharpenObject;
        if (obj == null || (method = this.mInitMethod) == null || (obj_invokeMethod = _invokeMethod(method, obj, Boolean.valueOf(z3), Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10))) == null) {
            return false;
        }
        return ((Boolean) obj_invokeMethod).booleanValue();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public void ReleaseAdaptiveSharpen() {
        Method method;
        Object obj = this.mSharpenObject;
        if (obj != null && (method = this.mReleaseMethod) != null) {
            _invokeMethod(method, obj, new Object[0]);
            TextureRenderLog.i(this.mTexType, LOG_TAG, "ReleaseAdaptiveSharpen");
        }
        this.mSharpenObject = null;
    }
}
