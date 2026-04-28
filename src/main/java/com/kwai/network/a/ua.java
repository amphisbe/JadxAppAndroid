package com.kwai.network.a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class ua implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f23377e = new AtomicInteger(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23381d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f23379b = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadGroup f23378a = Thread.currentThread().getThreadGroup();

    public ua(int i7, String str) {
        this.f23381d = i7;
        StringBuilder sbB = AbstractC4428f.b(str);
        sbB.append(f23377e.getAndIncrement());
        sbB.append("-thread-");
        this.f23380c = sbB.toString();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f23378a, runnable, this.f23380c + this.f23379b.getAndIncrement(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        thread.setPriority(this.f23381d);
        return thread;
    }
}
