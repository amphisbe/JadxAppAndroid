package com.bytedance.sdk.component.HFI.ZAy.HFI;

import com.bytedance.sdk.component.HFI.ZAy.CjQ;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static volatile ed ZAy;

    public static ed ZAy() {
        if (ZAy == null) {
            synchronized (ed.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new JXf(CjQ.qQ().HFI(), new HFI(CjQ.qQ().HFI()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }
}
