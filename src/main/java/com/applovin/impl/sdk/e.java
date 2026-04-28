package com.applovin.impl.sdk;

import com.applovin.impl.C1120t;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f15625b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f15627d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f15628e = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f15626c = new Object();

    public e(k kVar) {
        this.f15624a = kVar;
        this.f15625b = kVar.O();
        for (C1120t c1120t : C1120t.a()) {
            this.f15627d.put(c1120t, new q());
            this.f15628e.put(c1120t, new q());
        }
    }

    private q c(C1120t c1120t) {
        synchronized (this.f15626c) {
            try {
                q qVarB = b(c1120t);
                if (qVarB.b() > 0) {
                    return qVarB;
                }
                return d(c1120t);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private q d(C1120t c1120t) {
        q qVar;
        synchronized (this.f15626c) {
            try {
                qVar = (q) this.f15627d.get(c1120t);
                if (qVar == null) {
                    qVar = new q();
                    this.f15627d.put(c1120t, qVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public void a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f15626c) {
            try {
                d(appLovinAdImpl.getAdZone()).a(appLovinAdImpl);
                if (o.a()) {
                    this.f15625b.a("AdPreloadManager", "Ad enqueued: " + appLovinAdImpl);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f15626c) {
            c(appLovinAdImpl.getAdZone()).b(appLovinAdImpl);
        }
    }

    public AppLovinAdImpl e(C1120t c1120t) {
        com.applovin.impl.sdk.ad.c cVar;
        synchronized (this.f15626c) {
            try {
                q qVarD = d(c1120t);
                if (qVarD.b() > 0) {
                    b(c1120t).a(qVarD.a());
                    cVar = new com.applovin.impl.sdk.ad.c(c1120t, this.f15624a);
                } else {
                    cVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cVar != null) {
            if (o.a()) {
                this.f15625b.a("AdPreloadManager", "Retrieved ad of zone " + c1120t + "...");
            }
        } else if (o.a()) {
            this.f15625b.a("AdPreloadManager", "Unable to retrieve ad of zone " + c1120t + "...");
        }
        return cVar;
    }

    public AppLovinAdBase f(C1120t c1120t) {
        AppLovinAdImpl appLovinAdImplD;
        synchronized (this.f15626c) {
            appLovinAdImplD = c(c1120t).d();
        }
        return appLovinAdImplD;
    }

    private q b(C1120t c1120t) {
        q qVar;
        synchronized (this.f15626c) {
            try {
                qVar = (q) this.f15628e.get(c1120t);
                if (qVar == null) {
                    qVar = new q();
                    this.f15628e.put(c1120t, qVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public AppLovinAdImpl a(C1120t c1120t) {
        AppLovinAdImpl appLovinAdImplA;
        synchronized (this.f15626c) {
            appLovinAdImplA = c(c1120t).a();
        }
        return appLovinAdImplA;
    }
}
