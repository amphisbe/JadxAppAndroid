package com.applovin.impl;

import com.applovin.impl.r5;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class w5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WeakReference f16231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f16232h;

    public w5(g4 g4Var, Object obj, String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
        this.f16231g = new WeakReference(g4Var);
        this.f16232h = obj;
    }

    public static void a(long j, g4 g4Var, Object obj, String str, com.applovin.impl.sdk.k kVar) {
        if (j <= 0) {
            return;
        }
        kVar.q0().a(new w5(g4Var, obj, str, kVar), r5.b.TIMEOUT, j);
    }

    @Override // java.lang.Runnable
    public void run() {
        g4 g4Var = (g4) this.f16231g.get();
        if (g4Var == null || g4Var.c()) {
            return;
        }
        this.f16225a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f16225a.O().d(this.f16226b, "Attempting to timeout pending task " + g4Var.b() + " with " + this.f16232h);
        }
        g4Var.a(this.f16232h);
    }
}
