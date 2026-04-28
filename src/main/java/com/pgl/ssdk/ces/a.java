package com.pgl.ssdk.ces;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static native Object meta(int i7, Context context, Object obj);

    public static Object njss(int i7, Object obj) {
        try {
            b bVarH = b.h();
            if (bVarH != null) {
                return bVarH.a(i7, obj);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
