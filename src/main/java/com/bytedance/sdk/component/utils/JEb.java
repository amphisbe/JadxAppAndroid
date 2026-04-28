package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class JEb {
    private static volatile Handler ZAy;

    public static Handler ZAy() {
        return com.bytedance.sdk.component.CjQ.ZAy.ZAy.ZAy().ed();
    }

    public static Handler ed() {
        if (ZAy == null) {
            synchronized (JEb.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }
}
