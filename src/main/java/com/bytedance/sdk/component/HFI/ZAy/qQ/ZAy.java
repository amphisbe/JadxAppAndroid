package com.bytedance.sdk.component.HFI.ZAy.qQ;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.HFI.ZAy.ys;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static int JXf = 3000;
    private static volatile HandlerThread ZAy;
    private static volatile Handler ed;

    static {
        JXf();
    }

    private static void JXf() {
        HandlerThread handlerThreadZAy;
        ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ != null && (handlerThreadZAy = ysVarNJ.ZAy("csj_ad_log", 10)) != null) {
            ZAy = handlerThreadZAy;
            return;
        }
        HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
        ZAy = handlerThread;
        handlerThread.start();
    }

    public static Handler ZAy() {
        if (ZAy == null || !ZAy.isAlive()) {
            synchronized (ZAy.class) {
                try {
                    if (ZAy == null || !ZAy.isAlive()) {
                        JXf();
                        ed = new Handler(ZAy.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (ed == null) {
            synchronized (ZAy.class) {
                try {
                    if (ed == null) {
                        ed = new Handler(ZAy.getLooper());
                    }
                } finally {
                }
            }
        }
        return ed;
    }

    public static int ed() {
        if (JXf <= 0) {
            JXf = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        }
        return JXf;
    }
}
