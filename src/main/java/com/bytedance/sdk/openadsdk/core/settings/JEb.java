package com.bytedance.sdk.openadsdk.core.settings;

import android.util.Log;
import com.bytedance.sdk.component.utils.VN;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class JEb {
    private static final AtomicInteger ZAy = new AtomicInteger(1);

    public static boolean ZAy() {
        return ZAy.get() == 1;
    }

    public static void ZAy(int i7) {
        boolean z3 = true;
        if (i7 == 1 || i7 == 2) {
            try {
                AtomicInteger atomicInteger = ZAy;
                if (atomicInteger.get() != i7) {
                    try {
                        atomicInteger.set(i7);
                    } catch (Throwable th) {
                        th = th;
                        VN.JXf("SdkSwitch", th.getMessage());
                    }
                } else {
                    z3 = false;
                }
            } catch (Throwable th2) {
                th = th2;
                z3 = false;
            }
            if (z3) {
                Log.e("SdkSwitch", "switch status changed: " + ZAy());
                if (ZAy()) {
                    com.bytedance.sdk.openadsdk.pc.ZAy.pc.ed();
                } else {
                    com.bytedance.sdk.openadsdk.pc.ZAy.pc.JXf();
                }
            }
        }
    }
}
