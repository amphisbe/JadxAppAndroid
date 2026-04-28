package com.bytedance.vcloud.vctrace;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class VCTrace {
    private static final String TAG = "VCTraceManager";
    public static final int VCKeyAppTraceHostUpdate = 10001;
    public static final int VCKeyConfigAppSessionID = 10003;
    public static final int VCKeyConfigDeviceID = 10004;
    public static final int VCKeyConfigSetCacheDir = 10002;
    private boolean mLoaded = false;

    private native void _setIOManager(long j, long j9);

    private native void _setStringValue(int i7, String str);

    public void create(Context context, boolean z3) {
        if (isLoadLibrarySucceed() || !z3) {
            return;
        }
        JNILoader.loadLibrary(context);
        if (JNILoader.isLibraryLoaded) {
            this.mLoaded = true;
        } else {
            Log.i(TAG, "load library fail.");
        }
    }

    public boolean isLoadLibrarySucceed() {
        return this.mLoaded;
    }

    public void setIOManager(long j, long j9) {
        _setIOManager(j, j9);
    }

    public void setStringValue(int i7, String str) {
        if (this.mLoaded) {
            try {
                _setStringValue(i7, str);
            } catch (Throwable th) {
                Log.e(TAG, th.toString());
            }
        }
    }
}
