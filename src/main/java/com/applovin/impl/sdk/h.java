package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.applovin.impl.a7;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.y1;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class h implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f15660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f15661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f15662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicLong f15663e = new AtomicLong(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f15664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f15665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f15666h;

    public enum b {
        INELIGIBLE,
        IDLE,
        MONITORING
    }

    public class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (h.this.f15660b.get() != b.MONITORING) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - h.this.f15663e.get();
            if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= h.this.f15664f) {
                h.this.f15662d.postDelayed(this, h.this.f15666h);
                return;
            }
            h.this.f15660b.set(b.INELIGIBLE);
            AppLovinBroadcastManager.unregisterReceiver(h.this);
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            if (stackTrace.length > 0) {
                StackTraceElement stackTraceElement = stackTrace[0];
                str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            } else {
                str = "None";
            }
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - k.n());
            HashMap map = new HashMap(3);
            map.put("top_main_method", str);
            map.put("source", h.this.f15659a.z0() ? "non_first_session" : "first_session");
            map.put("details", "seconds_since_app_launch=" + seconds);
            h.this.f15659a.E().d(y1.f16337m0, map);
        }
    }

    public class d implements Runnable {
        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.f15660b.get() != b.MONITORING) {
                return;
            }
            h.this.f15663e.set(System.currentTimeMillis());
            h.this.f15661c.postDelayed(this, h.this.f15665g);
        }
    }

    public h(k kVar) {
        this.f15659a = kVar;
        this.f15660b = new AtomicReference(!a7.c(kVar) ? b.IDLE : b.INELIGIBLE);
        this.f15661c = new Handler(k.o().getMainLooper());
        HandlerThread handlerThread = new HandlerThread("AppLovinSdk:anr_detector");
        handlerThread.start();
        this.f15662d = new Handler(handlerThread.getLooper());
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            b();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            c();
        }
    }

    private void b() {
        AtomicReference atomicReference = this.f15660b;
        b bVar = b.MONITORING;
        b bVar2 = b.IDLE;
        while (!atomicReference.compareAndSet(bVar, bVar2)) {
            if (atomicReference.get() != bVar) {
                return;
            }
        }
        this.f15661c.removeCallbacksAndMessages(null);
        this.f15662d.removeCallbacksAndMessages(null);
    }

    private void c() {
        if (((Boolean) this.f15659a.a(l4.f14290D5)).booleanValue() && this.f15659a.m0().getCurrentApplicationState() == SessionTracker.e.PAUSED) {
            return;
        }
        AtomicReference atomicReference = this.f15660b;
        b bVar = b.IDLE;
        b bVar2 = b.MONITORING;
        while (!atomicReference.compareAndSet(bVar, bVar2)) {
            if (atomicReference.get() != bVar) {
                return;
            }
        }
        this.f15661c.post(new d());
        this.f15662d.postDelayed(new c(), this.f15666h / 2);
    }

    private void d() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f15664f = ((Long) this.f15659a.a(l4.f14266A5)).longValue();
        this.f15665g = ((Long) this.f15659a.a(l4.f14274B5)).longValue();
        this.f15666h = ((Long) this.f15659a.a(l4.f14282C5)).longValue();
        if (((Boolean) this.f15659a.a(l4.f14290D5)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
        }
    }

    public void a() {
        if (this.f15660b.get() == b.INELIGIBLE) {
            return;
        }
        if (!((Boolean) this.f15659a.a(l4.f14632z5)).booleanValue()) {
            b();
        } else {
            d();
            c();
        }
    }
}
