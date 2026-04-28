package com.bytedance.sdk.openadsdk.utils;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public class ed {
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.hjQ> ZAy;
    private static Boolean ed;

    public static boolean ZAy() {
        try {
            if (ed == null) {
                boolean z3 = true;
                if (com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("enable_get_ad_new", 0) != 1) {
                    z3 = false;
                }
                ed = Boolean.valueOf(z3);
            }
            return ed.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static com.bytedance.sdk.openadsdk.core.model.hjQ ed() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.hjQ> softReference = ZAy;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (hjq == null) {
            return;
        }
        ZAy = new SoftReference<>(hjq);
    }
}
