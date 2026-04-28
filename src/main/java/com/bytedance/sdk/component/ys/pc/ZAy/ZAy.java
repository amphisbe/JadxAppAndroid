package com.bytedance.sdk.component.ys.pc.ZAy;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements ThreadFactory {
    private final ThreadGroup ZAy;
    private final AtomicInteger ed = new AtomicInteger(1);

    public ZAy(String str) {
        this.ZAy = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.ZAy, runnable, "tt_img_" + this.ed.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }
}
