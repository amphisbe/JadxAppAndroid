package com.bytedance.sdk.component.CjQ.JXf;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class pc implements ThreadFactory {
    public static volatile boolean JXf;
    protected final ThreadGroup ZAy;
    protected final String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final AtomicInteger f18114pc = new AtomicInteger(1);

    public pc(String str) {
        this.ZAy = new ThreadGroup("pag_g_".concat(String.valueOf(str)));
        this.ed = ZAy(str);
    }

    public Thread ZAy(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (JXf) {
            return null;
        }
        Thread threadZAy = ZAy(this.ZAy, runnable, this.ed + "_" + this.f18114pc.getAndIncrement());
        if (threadZAy.isDaemon()) {
            threadZAy.setDaemon(false);
        }
        return threadZAy;
    }

    public static String ZAy(String str) {
        return "pag_".concat(String.valueOf(str));
    }
}
