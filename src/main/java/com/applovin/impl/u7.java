package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class u7 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f16080f = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f16082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f16083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f16084d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Timer f16085e;

    public class a extends TimerTask {

        /* JADX INFO: renamed from: com.applovin.impl.u7$a$a, reason: collision with other inner class name */
        public class C0035a implements AppLovinBroadcastManager.Receiver {
            public C0035a() {
            }

            @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
            public void onReceive(Intent intent, Map map) {
                AppLovinBroadcastManager.unregisterReceiver(this);
                u7.this.c();
            }
        }

        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!u7.this.f16082b.m0().isApplicationPaused() || u7.this.f16081a) {
                u7.this.c();
            } else {
                AppLovinBroadcastManager.registerReceiver(new C0035a(), new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
        }
    }

    private u7(long j, boolean z3, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        Timer timer = new Timer();
        this.f16085e = timer;
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "Cannot create wall clock timer. Invalid timer length: "));
        }
        if (kVar == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Sdk is null");
        }
        if (runnable == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Runnable is null.");
        }
        this.f16081a = z3;
        this.f16082b = kVar;
        this.f16083c = runnable;
        f16080f.add(this);
        timer.schedule(b(), j);
    }

    public static u7 a(long j, boolean z3, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return new u7(j, z3, kVar, runnable);
    }

    private TimerTask b() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Runnable runnable = this.f16083c;
        if (runnable != null) {
            runnable.run();
            a();
        }
    }

    public void a() {
        synchronized (this.f16084d) {
            this.f16085e.cancel();
            this.f16083c = null;
            f16080f.remove(this);
        }
    }
}
