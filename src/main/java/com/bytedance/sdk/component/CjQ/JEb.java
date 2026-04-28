package com.bytedance.sdk.component.CjQ;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class JEb implements ThreadFactory {
    public static final String THREAD_GROUP_NAME_PRE = "csj_g_";
    public static final String THREAD_NAME_PRE = "csj_";
    public static volatile boolean sCrashHappened;
    protected int JXf;
    protected final ThreadGroup ZAy;
    protected final String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final AtomicInteger f18110pc;

    public JEb(String str) {
        this(5, str);
    }

    public Thread ZAy(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (sCrashHappened) {
            return null;
        }
        Thread threadZAy = ZAy(this.ZAy, runnable, this.ed + this.f18110pc.getAndIncrement());
        if (threadZAy.isDaemon()) {
            threadZAy.setDaemon(false);
        }
        int i7 = this.JXf;
        if (i7 > 10 || i7 <= 0) {
            this.JXf = 5;
        }
        threadZAy.setPriority(this.JXf);
        return threadZAy;
    }

    public JEb(int i7, String str) {
        this.f18110pc = new AtomicInteger(1);
        this.JXf = i7;
        this.ZAy = new ThreadGroup(THREAD_GROUP_NAME_PRE.concat(String.valueOf(str)));
        this.ed = THREAD_NAME_PRE.concat(String.valueOf(str));
    }
}
