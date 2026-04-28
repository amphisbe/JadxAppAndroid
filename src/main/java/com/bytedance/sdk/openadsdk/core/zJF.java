package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class zJF {
    private static final AtomicInteger JXf;
    private static final AtomicInteger ZAy;
    private static final AtomicInteger ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final AtomicInteger f18613pc;

    static {
        AtomicInteger atomicInteger = new AtomicInteger();
        ZAy = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger();
        ed = atomicInteger2;
        AtomicInteger atomicInteger3 = new AtomicInteger();
        JXf = atomicInteger3;
        AtomicInteger atomicInteger4 = new AtomicInteger();
        f18613pc = atomicInteger4;
        atomicInteger.addAndGet(com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "encrypt_success_count", 0));
        atomicInteger2.addAndGet(com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "encrypt_fail_count", 0));
        atomicInteger3.addAndGet(com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "decrypt_success_count", 0));
        atomicInteger4.addAndGet(com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    public static void ZAy() {
        try {
            long jZAy = com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "upload_time_key", 0L);
            if (jZAy <= 0 || System.currentTimeMillis() - jZAy < SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                if (jZAy <= 0 || jZAy > System.currentTimeMillis()) {
                    com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
            ed();
            synchronized (zJF.class) {
                ZAy.set(0);
                ed.set(0);
                JXf.set(0);
                f18613pc.set(0);
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file");
                com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable unused) {
        }
    }

    private static void ed() {
        final int i7 = ZAy.get();
        final int i9 = ed.get();
        final int i10 = JXf.get();
        final int i11 = f18613pc.get();
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("crypt_v4_statistics", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.core.zJF.1
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("encrypt_success_count", i7);
                    jSONObject.put("encrypt_fail_count", i9);
                    jSONObject.put("decrypt_success_count", i10);
                    jSONObject.put("decrypt_fail_count", i11);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("crypt_v4_statistics").ed(jSONObject.toString());
            }
        });
    }

    public static synchronized void ed(boolean z3) {
        if (z3) {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(ZAy.incrementAndGet()));
        } else {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(ed.incrementAndGet()));
        }
    }

    public static void ZAy(final int i7, final PangleEncryptConstant.CryptDataScene cryptDataScene, final int i9) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("crypt_v4_fail", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.core.zJF.2
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crypt", i7);
                    jSONObject.put("scene", cryptDataScene.value());
                    jSONObject.put("reason", i9);
                    if (i9 == 6) {
                        jSONObject.put("model", Build.MODEL);
                        jSONObject.put("vendor", Build.MANUFACTURER);
                    }
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("crypt_v4_fail").ed(jSONObject.toString());
            }
        });
    }

    public static synchronized void ZAy(boolean z3) {
        if (z3) {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(JXf.incrementAndGet()));
        } else {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(JXf.incrementAndGet()));
        }
    }

    public static void ZAy(JSONObject jSONObject) {
        ed(jSONObject != null && jSONObject.optInt("cypher") == 4);
    }
}
