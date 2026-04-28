package com.bytedance.sdk.component.ed.ZAy.ed;

/* JADX INFO: loaded from: classes.dex */
final class HFI {
    static ys ZAy;
    static long ed;

    private HFI() {
    }

    public static ys ZAy() {
        synchronized (HFI.class) {
            ys ysVar = ZAy;
            if (ysVar == null) {
                return new ys();
            }
            ZAy = ysVar.HFI;
            ysVar.HFI = null;
            ed -= 8192;
            return ysVar;
        }
    }

    public static void ZAy(ys ysVar) {
        if (ysVar.HFI == null && ysVar.qQ == null) {
            if (ysVar.f18243pc) {
                return;
            }
            synchronized (HFI.class) {
                try {
                    long j = ed;
                    if (j + 8192 > 65536) {
                        return;
                    }
                    ed = j + 8192;
                    ysVar.HFI = ZAy;
                    ysVar.JXf = 0;
                    ysVar.ed = 0;
                    ZAy = ysVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
