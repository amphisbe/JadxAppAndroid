package com.kwai.network.a;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class ye implements cf<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final re f23806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final re f23807b;

    public ye(re reVar, re reVar2) {
        this.f23806a = reVar;
        this.f23807b = reVar2;
    }

    @Override // com.kwai.network.a.cf
    public qd<PointF, PointF> a() {
        return new ce(this.f23806a.a(), this.f23807b.a());
    }
}
