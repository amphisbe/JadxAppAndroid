package com.bytedance.bdtracker;

import android.util.Log;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;

/* JADX INFO: loaded from: classes.dex */
public class h5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f17601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17603c = Log.getStackTraceString(new RuntimeException("origin stacktrace"));

    public h5(Runnable runnable, String str) {
        this.f17601a = runnable;
        this.f17602b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f17601a.run();
        } catch (Throwable th) {
            IAppLogLogger iAppLogLoggerGlobal = LoggerImpl.global();
            StringBuilder sbA = a.a("Thread:");
            sbA.append(this.f17602b);
            sbA.append(" exception\n");
            sbA.append(this.f17603c);
            iAppLogLoggerGlobal.error(1, sbA.toString(), th, new Object[0]);
        }
    }
}
