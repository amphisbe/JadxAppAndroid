package com.bytedance.sdk.openadsdk.core;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static volatile JXf ZAy;

    private JXf() {
    }

    public static JXf ZAy() {
        if (ZAy == null) {
            synchronized (JXf.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new JXf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public String ed(String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("ttopenadsdk", str, str2);
    }

    public int ed(String str, int i7) {
        return com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("ttopenadsdk", str, i7);
    }

    public Long ed(String str, long j) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("ttopenadsdk", str, j));
    }

    public void ZAy(String str, String str2) {
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("ttopenadsdk", str, str2);
    }

    public void ZAy(String str, int i7) {
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("ttopenadsdk", str, Integer.valueOf(i7));
    }

    public void ZAy(String str, long j) {
        com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("ttopenadsdk", str, Long.valueOf(j));
    }
}
