package com.applovin.impl.sdk;

import B.RunnableC0324a;
import com.applovin.impl.l4;
import com.applovin.impl.o1;
import com.applovin.impl.sdk.a;
import com.applovin.impl.t6;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f15611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f15612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t6 f15613d;

    private b(o1 o1Var, a.InterfaceC0029a interfaceC0029a, k kVar) {
        this.f15611b = new WeakReference(o1Var);
        this.f15612c = new WeakReference(interfaceC0029a);
        this.f15610a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.f15610a.f().a(this);
    }

    public o1 b() {
        return (o1) this.f15611b.get();
    }

    public void d() {
        a();
        o1 o1VarB = b();
        if (o1VarB == null) {
            return;
        }
        o1VarB.setExpired();
        a.InterfaceC0029a interfaceC0029a = (a.InterfaceC0029a) this.f15612c.get();
        if (interfaceC0029a == null) {
            return;
        }
        interfaceC0029a.onAdExpired(o1VarB);
    }

    public static b a(o1 o1Var, a.InterfaceC0029a interfaceC0029a, k kVar) {
        b bVar = new b(o1Var, interfaceC0029a, kVar);
        bVar.a(o1Var.getTimeToLiveMillis());
        return bVar;
    }

    public void a(long j) {
        a();
        if (((Boolean) this.f15610a.a(l4.f14421X0)).booleanValue() || !this.f15610a.m0().isApplicationPaused()) {
            this.f15613d = t6.a(j, this.f15610a, new RunnableC0324a(this, 17));
        }
    }

    public void a() {
        t6 t6Var = this.f15613d;
        if (t6Var != null) {
            t6Var.a();
            this.f15613d = null;
        }
    }
}
