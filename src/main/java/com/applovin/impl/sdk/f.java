package com.applovin.impl.sdk;

import B.RunnableC0324a;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.g3;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.t6;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class f implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t6 f15629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f15630b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f15631c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f15633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WeakReference f15634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f15635g;

    public interface a {
        void onAdRefresh();
    }

    public f(k kVar, a aVar) {
        this.f15634f = new WeakReference(aVar);
        this.f15633e = kVar;
    }

    private void e() {
        if (((Boolean) this.f15633e.a(g3.a7)).booleanValue()) {
            k();
        }
    }

    private void f() {
        if (((Boolean) this.f15633e.a(g3.a7)).booleanValue()) {
            synchronized (this.f15630b) {
                try {
                    if (this.f15632d) {
                        this.f15633e.O();
                        if (o.a()) {
                            this.f15633e.O().a("AdRefreshManager", "Fullscreen ad dismissed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                        }
                    } else if (this.f15633e.m0().isApplicationPaused()) {
                        this.f15633e.O();
                        if (o.a()) {
                            this.f15633e.O().a("AdRefreshManager", "Waiting for the application to enter foreground to resume the timer.");
                        }
                    } else {
                        t6 t6Var = this.f15629a;
                        if (t6Var != null) {
                            t6Var.e();
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        l();
        a aVar = (a) this.f15634f.get();
        if (aVar != null) {
            aVar.onAdRefresh();
        }
    }

    private void k() {
        synchronized (this.f15630b) {
            try {
                t6 t6Var = this.f15629a;
                if (t6Var != null) {
                    t6Var.d();
                } else {
                    this.f15633e.O();
                    if (o.a()) {
                        this.f15633e.O().a("AdRefreshManager", "An ad load is in progress. Will pause refresh once the ad finishes loading.");
                    }
                    this.f15631c.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        synchronized (this.f15630b) {
            try {
                this.f15629a = null;
                if (!((Boolean) this.f15633e.a(g3.f13978b7)).booleanValue()) {
                    AppLovinBroadcastManager.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n() {
        synchronized (this.f15630b) {
            try {
                t6 t6Var = this.f15629a;
                if (t6Var != null) {
                    t6Var.e();
                } else {
                    this.f15631c.set(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long b() {
        long jC;
        synchronized (this.f15630b) {
            try {
                t6 t6Var = this.f15629a;
                jC = t6Var != null ? t6Var.c() : -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jC;
    }

    public void c() {
        if (((Boolean) this.f15633e.a(g3.f13977Z6)).booleanValue()) {
            k();
        }
    }

    public void d() {
        boolean z3;
        a aVar;
        if (((Boolean) this.f15633e.a(g3.f13977Z6)).booleanValue()) {
            synchronized (this.f15630b) {
                try {
                    if (this.f15632d) {
                        this.f15633e.O();
                        if (o.a()) {
                            this.f15633e.O().a("AdRefreshManager", "Application resumed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                        }
                        return;
                    }
                    if (this.f15633e.I().c()) {
                        this.f15633e.O();
                        if (o.a()) {
                            this.f15633e.O().a("AdRefreshManager", "Waiting for the full screen ad to be dismissed to resume the timer.");
                        }
                        return;
                    }
                    if (this.f15629a != null) {
                        long jB = this.f15635g - b();
                        long jLongValue = ((Long) this.f15633e.a(g3.f13976Y6)).longValue();
                        if (jLongValue < 0 || jB <= jLongValue) {
                            this.f15629a.e();
                            z3 = false;
                        } else {
                            a();
                            z3 = true;
                        }
                    } else {
                        z3 = false;
                    }
                    if (!z3 || (aVar = (a) this.f15634f.get()) == null) {
                        return;
                    }
                    aVar.onAdRefresh();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean g() {
        return this.f15632d;
    }

    public boolean h() {
        boolean z3;
        synchronized (this.f15630b) {
            z3 = this.f15629a != null;
        }
        return z3;
    }

    public void j() {
        synchronized (this.f15630b) {
            k();
            this.f15632d = true;
        }
    }

    public void m() {
        synchronized (this.f15630b) {
            n();
            this.f15632d = false;
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            c();
            return;
        }
        if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            d();
        } else if ("com.applovin.fullscreen_ad_displayed".equals(action)) {
            e();
        } else if ("com.applovin.fullscreen_ad_hidden".equals(action)) {
            f();
        }
    }

    public void a(long j) {
        synchronized (this.f15630b) {
            try {
                a();
                this.f15635g = j;
                this.f15629a = t6.a(j, this.f15633e, new RunnableC0324a(this, 18));
                if (!((Boolean) this.f15633e.a(g3.f13978b7)).booleanValue()) {
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_displayed"));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_hidden"));
                }
                if (((Boolean) this.f15633e.a(g3.a7)).booleanValue() && (this.f15633e.I().c() || this.f15633e.m0().isApplicationPaused())) {
                    this.f15629a.d();
                }
                if (this.f15631c.compareAndSet(true, false) && ((Boolean) this.f15633e.a(g3.f13979c7)).booleanValue()) {
                    this.f15633e.O();
                    if (o.a()) {
                        this.f15633e.O().a("AdRefreshManager", "Pausing refresh for a previous request.");
                    }
                    this.f15629a.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        synchronized (this.f15630b) {
            try {
                t6 t6Var = this.f15629a;
                if (t6Var != null) {
                    t6Var.a();
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
