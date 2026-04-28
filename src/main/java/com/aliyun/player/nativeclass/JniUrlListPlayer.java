package com.aliyun.player.nativeclass;

import android.content.Context;
import com.aliyun.utils.f;

/* JADX INFO: loaded from: classes.dex */
public class JniUrlListPlayer extends JniListPlayerBase {
    private static final String TAG = "JniUrlListPlayer";

    static {
        f.f();
    }

    public JniUrlListPlayer(Context context, long j, long j9) {
        super(context, j, j9);
    }

    public static void loadClass() {
    }

    public void addUrl(String str, String str2) {
        if (f.b()) {
            nAddUrl(str, str2);
        }
    }

    public long getCurrentPlayerIndex() {
        if (f.b()) {
            return nGetCurrentPlayerIndex();
        }
        return 0L;
    }

    public long getPreRenderPlayerIndex() {
        if (f.b()) {
            return nGetPreRenderPlayerIndex();
        }
        return 0L;
    }

    public boolean moveTo(String str) {
        if (f.b()) {
            return nMoveTo(str);
        }
        return false;
    }

    public boolean moveToNext(boolean z3) {
        if (f.b()) {
            return nMoveToNext(z3);
        }
        return false;
    }

    public boolean moveToPrev() {
        if (f.b()) {
            return nMoveToPrev();
        }
        return false;
    }

    public native void nAddUrl(String str, String str2);

    public native void nAddUrl(String str, String str2, Object obj);

    public native long nGetCurrentPlayerIndex();

    public native long nGetPreRenderPlayerIndex();

    public native boolean nMoveTo(String str);

    public native boolean nMoveToNext(boolean z3);

    public native boolean nMoveToPrev();

    public void addUrl(String str, String str2, PreloadConfig preloadConfig) {
        if (f.b()) {
            nAddUrl(str, str2, preloadConfig);
        }
    }
}
