package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class bzE {
    public static volatile boolean ZAy = false;
    private static volatile HandlerThread qQ;
    public static long ys;
    public static AtomicBoolean ed = new AtomicBoolean(false);
    public static long JXf = 0;
    private static volatile int HFI = 0;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static float f18505pc = 1.0f;
    private static volatile Handler CjQ = null;

    static {
        HandlerThread handlerThread = new HandlerThread("csj_init_handle", 10) { // from class: com.bytedance.sdk.openadsdk.core.bzE.1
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
        qQ = handlerThread;
        handlerThread.start();
        com.bytedance.sdk.component.utils.CjQ.ZAy(qQ);
        ys = System.currentTimeMillis();
    }

    public static void CjQ() {
        ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.bzE.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.bzE.4.1
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            return N.e("init");
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.JXf("InitHelper", th.getMessage());
                }
            }
        });
    }

    public static void HFI() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - JXf <= 10000) {
            return;
        }
        JXf = jElapsedRealtime;
        com.bytedance.sdk.openadsdk.utils.Dvk.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("onSharedPreferenceChanged") { // from class: com.bytedance.sdk.openadsdk.core.bzE.2
            @Override // java.lang.Runnable
            public void run() {
                String strJXf = com.bytedance.sdk.openadsdk.core.settings.TH.JXf(uLe.ZAy());
                if (TextUtils.equals(strJXf, com.bytedance.sdk.openadsdk.core.settings.TH.f18589pc)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.settings.TH.JA().ZAy(6, true);
                com.bytedance.sdk.openadsdk.core.settings.TH.f18589pc = strJXf;
            }
        });
    }

    public static Handler JXf() {
        return new Handler(Looper.getMainLooper());
    }

    public static void ZAy(long j) {
        ys = j;
    }

    public static Handler ed() {
        if (qQ == null || !qQ.isAlive()) {
            synchronized (bzE.class) {
                try {
                    if (qQ == null || !qQ.isAlive()) {
                        qQ = com.bytedance.sdk.component.utils.CjQ.ZAy("csj_init_handle", -1);
                        CjQ = new Handler(qQ.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (CjQ == null) {
            synchronized (bzE.class) {
                try {
                    if (CjQ == null) {
                        CjQ = new Handler(qQ.getLooper());
                    }
                } finally {
                }
            }
        }
        return CjQ;
    }

    public static int pc() {
        return HFI;
    }

    public static void qQ() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - JXf <= 10000) {
            return;
        }
        synchronized (bzE.class) {
            try {
                if (jElapsedRealtime - JXf <= 10000) {
                    return;
                }
                JXf = jElapsedRealtime;
                com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.bzE.3
                    @Override // java.lang.Runnable
                    public void run() {
                        String strJXf = com.bytedance.sdk.openadsdk.core.settings.TH.JXf(uLe.ZAy());
                        if (TextUtils.equals(strJXf, com.bytedance.sdk.openadsdk.core.settings.TH.f18589pc)) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.settings.TH.JA().ZAy(6, true);
                        com.bytedance.sdk.openadsdk.core.settings.TH.f18589pc = strJXf;
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean ys() {
        return pc() == 1;
    }

    public static long ZAy() {
        return ys;
    }

    public static void ZAy(int i7) {
        HFI = i7;
    }

    public static void ZAy(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i7);
                if ("mediation".equals(jSONObject.optString("name", ""))) {
                    JEb.ed().ed(jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.VALUE, ""));
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("InitHelper", th.getMessage());
        }
    }
}
