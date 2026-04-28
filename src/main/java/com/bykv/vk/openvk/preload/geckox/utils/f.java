package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class f implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile f f17109a;

    public static f a() {
        if (f17109a == null) {
            synchronized (f.class) {
                try {
                    if (f17109a == null) {
                        f17109a = new f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17109a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bykv.vk.openvk.preload.geckox.b.t().execute(runnable);
    }
}
