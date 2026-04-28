package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile p f13312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Handler f13313b;

    public static p a() {
        if (f13312a == null) {
            b();
        }
        return f13312a;
    }

    private static HandlerThread b() {
        if (f13312a == null) {
            synchronized (m.class) {
                try {
                    if (f13312a == null) {
                        p pVar = new p("default_npth_thread");
                        f13312a = pVar;
                        pVar.b();
                    }
                } finally {
                }
            }
        }
        return f13312a.c();
    }
}
