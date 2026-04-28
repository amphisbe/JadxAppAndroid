package com.bytedance.sdk.openadsdk.ycf.ZAy;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.CjQ;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy {
    private static Handler ZAy;
    private static HandlerThread ed;

    public static Handler ZAy() {
        try {
            HandlerThread handlerThread = ed;
            if (handlerThread == null || !handlerThread.isAlive()) {
                synchronized (ZAy.class) {
                    try {
                        HandlerThread handlerThread2 = ed;
                        if (handlerThread2 == null || !handlerThread2.isAlive()) {
                            ed = CjQ.ZAy("csj_ev");
                            ZAy = new Handler(ed.getLooper());
                        }
                    } finally {
                    }
                }
            } else if (ZAy == null) {
                synchronized (ZAy.class) {
                    try {
                        if (ZAy == null) {
                            ZAy = new Handler(ed.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return ZAy;
    }
}
