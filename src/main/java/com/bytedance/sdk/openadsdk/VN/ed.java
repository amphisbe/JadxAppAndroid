package com.bytedance.sdk.openadsdk.VN;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private CjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18337pc;
    private ZAy ys;
    private ScheduledExecutorService ZAy = null;
    private long JXf = 0;

    public interface ZAy {
    }

    public ed(CjQ cjQ, int i7) {
        this.ed = cjQ;
        this.f18337pc = i7;
    }

    public void ZAy(long j) {
        this.JXf = j;
    }

    public boolean ed() {
        ScheduledExecutorService scheduledExecutorService = this.ZAy;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void ZAy(int i7) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.ZAy = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.ed.1
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                long unused = ed.this.JXf;
                if (System.currentTimeMillis() - ed.this.JXf > ed.this.f18337pc) {
                    ed.this.ZAy.shutdown();
                    if (ed.this.ed != null) {
                        ed.this.ed.ed(0, "Automatic detection of stuck");
                    }
                    if (ed.this.ys != null) {
                        ZAy unused2 = ed.this.ys;
                    }
                }
            }
        }, 0L, i7, TimeUnit.MILLISECONDS);
    }

    public void ZAy() {
        ScheduledExecutorService scheduledExecutorService = this.ZAy;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}
