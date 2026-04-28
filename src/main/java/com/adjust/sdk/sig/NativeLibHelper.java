package com.adjust.sdk.sig;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
class NativeLibHelper implements a {
    static {
        try {
            System.loadLibrary("signer");
        } catch (UnsatisfiedLinkError e2) {
            Log.e("NativeLibHelper", "Signer Library could not be loaded: " + e2.getMessage());
        }
    }

    private native void nOnResume();

    private native byte[] nSign(Context context, Object obj, byte[] bArr, int i7);

    public final void a() {
        nOnResume();
    }

    public final byte[] a(Context context, Object obj, byte[] bArr, int i7) {
        return nSign(context, obj, bArr, i7);
    }
}
