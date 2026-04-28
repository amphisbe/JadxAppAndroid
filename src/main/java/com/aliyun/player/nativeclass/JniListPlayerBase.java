package com.aliyun.player.nativeclass;

import android.content.Context;
import com.aliyun.utils.f;

/* JADX INFO: loaded from: classes.dex */
public class JniListPlayerBase {
    private long mNativeContext = 0;

    static {
        f.f();
    }

    public JniListPlayerBase(Context context, long j, long j9) {
        if (f.b()) {
            nConstruct(j, j9);
        }
    }

    public static void loadClass() {
    }

    public int GetMultiBitratesMode() {
        if (f.b()) {
            return nGetMultiBiratesMode();
        }
        return 0;
    }

    public void SetMultiBitratesMode(int i7) {
        if (f.b()) {
            nSetMultiBitratesMode(i7);
        }
    }

    public void clear() {
        if (f.b()) {
            nClear();
        }
    }

    public void enablePreloadStrategy(int i7, boolean z3) {
        if (f.b()) {
            nEnablePreloadStrategy(i7, z3);
        }
    }

    public String getCurrentUid() {
        return !f.b() ? "" : nGetCurrentUid();
    }

    public int getMaxPreloadMemorySizeMB() {
        if (f.b()) {
            return nGetMaxPreloadMemorySizeMB();
        }
        return 0;
    }

    public long getNativeListContext() {
        return this.mNativeContext;
    }

    public native void nClear();

    public native void nConstruct(long j, long j9);

    public native void nEnablePreloadStrategy(int i7, boolean z3);

    public native String nGetCurrentUid();

    public native int nGetMaxPreloadMemorySizeMB();

    public native int nGetMultiBiratesMode();

    public native void nRelease();

    public native void nRemoveSource(String str);

    public native void nSetMaxPreloadMemorySizeMB(int i7);

    public native void nSetMultiBitratesMode(int i7);

    public native void nSetPreloadCount(int i7);

    public native void nSetPreloadCount(int i7, int i9);

    public native void nSetPreloadScene(int i7);

    public native void nSetPreloadStrategyParam(int i7, String str);

    public native void nStop();

    public native void nUpdatePreloadConfig(Object obj);

    public native void nUpdatePreloadConfig(String str, Object obj);

    public void release() {
        if (f.b()) {
            nRelease();
        }
    }

    public void removeSource(String str) {
        if (f.b()) {
            nRemoveSource(str);
        }
    }

    public void setMaxPreloadMemorySizeMB(int i7) {
        if (f.b()) {
            nSetMaxPreloadMemorySizeMB(i7);
        }
    }

    public void setNativeListContext(long j) {
        this.mNativeContext = j;
    }

    public void setPreloadCount(int i7) {
        if (f.b()) {
            nSetPreloadCount(i7);
        }
    }

    public void setPreloadScene(int i7) {
        if (f.b()) {
            nSetPreloadScene(i7);
        }
    }

    public void setPreloadStrategyParam(int i7, String str) {
        if (f.b()) {
            nSetPreloadStrategyParam(i7, str);
        }
    }

    public void stop() {
        if (f.b()) {
            nStop();
        }
    }

    public void updatePreloadConfig(PreloadConfig preloadConfig) {
        if (f.b()) {
            nUpdatePreloadConfig(preloadConfig);
        }
    }

    public void setPreloadCount(int i7, int i9) {
        if (f.b()) {
            nSetPreloadCount(i7, i9);
        }
    }

    public void updatePreloadConfig(String str, PreloadConfig preloadConfig) {
        if (f.b()) {
            nUpdatePreloadConfig(str, preloadConfig);
        }
    }
}
