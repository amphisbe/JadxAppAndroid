package com.bytedance.bdtracker;

import com.bytedance.bdtracker.b;

/* JADX INFO: loaded from: classes.dex */
public class o0 implements b.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Throwable f17841a;

    public o0(n0 n0Var, Throwable th) {
        this.f17841a = th;
    }

    @Override // com.bytedance.bdtracker.b.d
    public void a(d dVar) {
        if (dVar.getInitConfig() == null || !dVar.getInitConfig().isMonitorEnabled()) {
            return;
        }
        l2.b(dVar.getMonitor(), this.f17841a);
    }
}
