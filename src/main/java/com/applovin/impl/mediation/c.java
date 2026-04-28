package com.applovin.impl.mediation;

import com.applovin.impl.C1088c0;
import com.applovin.impl.N;
import com.applovin.impl.t2;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f14866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f14867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C1088c0 f14868d;

    public interface a {
        void b(t2 t2Var);
    }

    public c(com.applovin.impl.sdk.k kVar, a aVar) {
        this.f14865a = kVar;
        this.f14866b = kVar.O();
        this.f14867c = aVar;
    }

    public void a(t2 t2Var, long j) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f14866b.a("AdHiddenCallbackTimeoutManager", N.k(j, "Scheduling in ", "ms..."));
        }
        this.f14868d = C1088c0.a(j, this.f14865a, new r(3, this, t2Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f14866b.a("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.f14867c.b(t2Var);
    }

    public void a() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f14866b.a("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        C1088c0 c1088c0 = this.f14868d;
        if (c1088c0 != null) {
            c1088c0.a();
            this.f14868d = null;
        }
    }
}
