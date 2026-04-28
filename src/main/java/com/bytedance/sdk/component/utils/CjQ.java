package com.bytedance.sdk.component.utils;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private static HandlerThread ZAy;

    public static void ZAy(HandlerThread handlerThread) {
        ZAy = handlerThread;
    }

    public static HandlerThread ZAy(String str) {
        return ZAy(str, 0);
    }

    public static HandlerThread ZAy(String str, int i7) {
        if (com.bytedance.sdk.component.CjQ.JEb.sCrashHappened) {
            return ZAy;
        }
        try {
            HandlerThread handlerThread = new HandlerThread(str, i7) { // from class: com.bytedance.sdk.component.utils.CjQ.1
                boolean ZAy = false;

                @Override // java.lang.Thread
                public synchronized void start() {
                    if (this.ZAy) {
                        return;
                    }
                    this.ZAy = true;
                    super.start();
                }
            };
            handlerThread.start();
            return handlerThread;
        } catch (Throwable th) {
            VN.ZAy("HandlerThreadUtils", "new handlerThread error", th);
            return ZAy;
        }
    }
}
