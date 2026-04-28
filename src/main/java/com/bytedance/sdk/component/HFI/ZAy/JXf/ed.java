package com.bytedance.sdk.component.HFI.ZAy.JXf;

import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.HFI.ZAy.ys;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static void ZAy(AtomicLong atomicLong, int i7) {
        ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ == null || !ysVarNJ.qQ() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i7);
    }
}
