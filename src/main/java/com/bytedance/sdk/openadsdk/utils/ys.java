package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ys {
    private static boolean JXf;
    private static WeakReference<com.bytedance.sdk.openadsdk.core.model.hjQ> ZAy;
    private static long ed;

    public static boolean JXf() {
        WeakReference<com.bytedance.sdk.openadsdk.core.model.hjQ> weakReference = ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        JXf = true;
        return true;
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.model.HFI hfiVR = hjq.VR();
        if (hfiVR == null || TextUtils.isEmpty(hfiVR.ZAy())) {
            return;
        }
        ZAy = new WeakReference<>(hjq);
    }

    private static void ed(final long j) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq;
        WeakReference<com.bytedance.sdk.openadsdk.core.model.hjQ> weakReference = ZAy;
        if (weakReference == null || j <= 0 || (hjq = weakReference.get()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, hjq.pc(), "store_duration", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.utils.ys.1
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
        ZAy = null;
        JXf = false;
    }

    public static void ZAy(long j) {
        ed(j);
    }

    public static void ZAy() {
        if (ZAy == null || JXf) {
            return;
        }
        if (ed > 0) {
            ed(SystemClock.elapsedRealtime() - ed);
        }
        ZAy = null;
        ed = 0L;
    }

    public static void ed() {
        if (ZAy == null || JXf) {
            return;
        }
        ed = SystemClock.elapsedRealtime();
    }
}
