package com.mbridge.msdk.foundation.same.report.crashreport;

import android.annotation.TargetApi;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class c extends Thread {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile c f25685e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f25686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile b f25687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.report.crashreport.a f25688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25689d;

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f25690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f25691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f25692c;

        private b() {
            this.f25690a = SystemClock.uptimeMillis();
        }

        public void b() {
            this.f25691b = false;
            this.f25692c = SystemClock.uptimeMillis();
            c.this.f25686a.postAtFrontOfQueue(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.this) {
                this.f25691b = true;
                this.f25690a = SystemClock.uptimeMillis();
            }
        }

        public boolean a() {
            return !this.f25691b || this.f25690a - this.f25692c >= ((long) c.this.f25689d);
        }
    }

    private c() {
        super("AnrMonitor-Thread");
        this.f25686a = new Handler(Looper.getMainLooper());
        this.f25689d = 5000;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    @TargetApi(16)
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            if (isInterrupted() || !(this.f25687b == null || this.f25687b.f25691b)) {
                try {
                    Thread.sleep(this.f25689d);
                } catch (Exception unused) {
                }
            } else {
                synchronized (this) {
                    try {
                        if (this.f25687b == null) {
                            this.f25687b = new b();
                        }
                        this.f25687b.b();
                        long jUptimeMillis = this.f25689d;
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        while (jUptimeMillis > 0) {
                            try {
                                wait(jUptimeMillis);
                            } catch (InterruptedException e2) {
                                Log.w("AnrMonitor", e2.toString());
                            }
                            jUptimeMillis = ((long) this.f25689d) - (SystemClock.uptimeMillis() - jUptimeMillis2);
                        }
                        if (!this.f25687b.a()) {
                            com.mbridge.msdk.foundation.same.report.crashreport.a aVar = this.f25688c;
                            if (aVar != null) {
                                aVar.a();
                            }
                        } else if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.f25688c != null) {
                            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                            this.f25688c.a(d.b(stackTrace), stackTrace);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public static c a() {
        if (f25685e == null) {
            synchronized (c.class) {
                try {
                    if (f25685e == null) {
                        f25685e = new c();
                    }
                } finally {
                }
            }
        }
        return f25685e;
    }

    public c a(int i7, com.mbridge.msdk.foundation.same.report.crashreport.a aVar) {
        this.f25689d = i7;
        this.f25688c = aVar;
        return this;
    }
}
