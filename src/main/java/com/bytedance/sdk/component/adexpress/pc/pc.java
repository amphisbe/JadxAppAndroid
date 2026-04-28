package com.bytedance.sdk.component.adexpress.pc;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public static void ZAy(com.bytedance.sdk.component.CjQ.CjQ cjQ, int i7) {
        if (cjQ == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
        ExecutorService executorServiceBzE = JXf != null ? JXf.bzE() : null;
        if (executorServiceBzE == null) {
            com.bytedance.sdk.component.CjQ.HFI.ZAy(cjQ, i7);
        } else {
            cjQ.setPriority(i7);
            executorServiceBzE.execute(cjQ);
        }
    }

    public static void ed(com.bytedance.sdk.component.CjQ.CjQ cjQ, int i7) {
        if (cjQ == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
        ExecutorService executorServiceTH = JXf != null ? JXf.TH() : null;
        if (executorServiceTH == null) {
            com.bytedance.sdk.component.CjQ.HFI.ZAy(cjQ);
        } else {
            cjQ.setPriority(i7);
            executorServiceTH.execute(cjQ);
        }
    }

    public static ScheduledFuture ZAy(Runnable runnable, long j, TimeUnit timeUnit) {
        return com.bytedance.sdk.component.CjQ.HFI.HFI().schedule(runnable, j, timeUnit);
    }
}
