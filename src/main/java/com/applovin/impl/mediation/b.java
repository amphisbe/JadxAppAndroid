package com.applovin.impl.mediation;

import com.applovin.impl.l2;
import com.applovin.impl.mediation.a;
import com.applovin.impl.mediation.c;
import com.applovin.impl.t2;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class b implements a.InterfaceC0024a, c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f14863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f14864c;

    public b(com.applovin.impl.sdk.k kVar) {
        this.f14862a = kVar;
        this.f14863b = new a(kVar);
        this.f14864c = new c(kVar, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void c(t2 t2Var) {
        h hVarA;
        if (t2Var == null || (hVarA = t2Var.A()) == null || !t2Var.w().compareAndSet(false, true)) {
            return;
        }
        l2.e(hVarA.c(), t2Var);
    }

    @Override // com.applovin.impl.mediation.c.a
    public void b(t2 t2Var) {
        c(t2Var);
    }

    public void e(t2 t2Var) {
        long jG0 = t2Var.g0();
        if (jG0 >= 0) {
            this.f14864c.a(t2Var, jG0);
        }
        if (t2Var.o0() || t2Var.p0()) {
            this.f14863b.a(t2Var, this);
        }
    }

    public void a() {
        this.f14864c.a();
        this.f14863b.a();
    }

    @Override // com.applovin.impl.mediation.a.InterfaceC0024a
    public void a(t2 t2Var) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new r(2, this, t2Var), t2Var.f0());
    }
}
