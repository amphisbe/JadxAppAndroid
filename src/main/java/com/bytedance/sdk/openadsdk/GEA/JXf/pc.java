package com.bytedance.sdk.openadsdk.GEA.JXf;

/* JADX INFO: loaded from: classes.dex */
class pc implements ed {
    private static volatile pc ZAy;

    private pc() {
    }

    @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ed
    public void ZAy(com.bytedance.sdk.openadsdk.GEA.ed edVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ed
    public void ZAy(com.bytedance.sdk.openadsdk.GEA.ed edVar, boolean z3) {
    }

    public static pc ZAy() {
        if (ZAy == null) {
            synchronized (pc.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new pc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }
}
