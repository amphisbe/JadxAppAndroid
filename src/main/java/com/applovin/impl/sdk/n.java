package com.applovin.impl.sdk;

import com.applovin.impl.l3;
import com.applovin.impl.l4;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class n {
    private static final a j = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15795a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15797c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f15800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f15801g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f15796b = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f15798d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f15799e = new AtomicBoolean();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f15802h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f15803i = new Object();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f15804a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15805b;

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public long b() {
            return this.f15804a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.a((Object) this) && b() == aVar.b() && a() == aVar.a();
        }

        public int hashCode() {
            long jB = b();
            return a() + ((((int) (jB ^ (jB >>> 32))) + 59) * 59);
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + b() + ", attemptCount=" + a() + ")";
        }

        public static /* synthetic */ int a(a aVar) {
            int i7 = aVar.f15805b;
            aVar.f15805b = i7 + 1;
            return i7;
        }

        public int a() {
            return this.f15805b;
        }
    }

    public n(k kVar) {
        this.f15795a = kVar;
    }

    public boolean c() {
        return this.f15796b.get();
    }

    public boolean d() {
        return this.f15799e.get();
    }

    public void a(boolean z3) {
        synchronized (this.f15798d) {
            try {
                this.f15799e.set(z3);
                if (z3) {
                    this.f15800f = System.currentTimeMillis();
                    this.f15795a.O();
                    if (o.a()) {
                        this.f15795a.O().a("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.f15800f);
                    }
                    Long l9 = (Long) this.f15795a.a(l4.f14316H1);
                    if (l9.longValue() >= 0) {
                        AppLovinSdkUtils.runOnUiThreadDelayed(new u(5, this, l9), l9.longValue());
                    }
                } else {
                    this.f15800f = 0L;
                    this.f15795a.O();
                    if (o.a()) {
                        this.f15795a.O().a("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long b() {
        return this.f15797c;
    }

    public void c(String str) {
        synchronized (this.f15803i) {
            try {
                a aVar = (a) this.f15802h.get(str);
                if (aVar == null) {
                    aVar = new a();
                    this.f15802h.put(str, aVar);
                }
                aVar.f15804a = System.currentTimeMillis();
                a.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(Object obj) {
        if (!l3.a(obj) && this.f15796b.compareAndSet(true, false)) {
            this.f15801g = null;
            this.f15795a.O();
            if (o.a()) {
                this.f15795a.O().a("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    public a b(String str) {
        a aVar;
        synchronized (this.f15803i) {
            aVar = (a) this.f15802h.get(str);
            if (aVar == null) {
                aVar = j;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l9) {
        if (d() && System.currentTimeMillis() - this.f15800f >= l9.longValue()) {
            this.f15795a.O();
            if (o.a()) {
                this.f15795a.O().a("FullScreenAdTracker", "Resetting \"pending display\" state...");
            }
            this.f15799e.set(false);
        }
    }

    public Object a() {
        return this.f15801g;
    }

    public void a(Object obj) {
        if (!l3.a(obj) && this.f15796b.compareAndSet(false, true)) {
            this.f15801g = obj;
            this.f15797c = System.currentTimeMillis();
            this.f15795a.O();
            if (o.a()) {
                this.f15795a.O().a("FullScreenAdTracker", "Setting fullscreen ad displayed: " + this.f15797c);
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_displayed", obj);
            Long l9 = (Long) this.f15795a.a(l4.f14323I1);
            if (l9.longValue() >= 0) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new s(3, this, l9, obj), l9.longValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l9, Object obj) {
        if (this.f15796b.get() && System.currentTimeMillis() - this.f15797c >= l9.longValue()) {
            this.f15795a.O();
            if (o.a()) {
                this.f15795a.O().a("FullScreenAdTracker", "Resetting \"display\" state...");
            }
            b(obj);
        }
    }

    public void a(String str) {
        synchronized (this.f15803i) {
            this.f15802h.remove(str);
        }
    }
}
