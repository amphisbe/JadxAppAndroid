package com.kwai.network.a;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class ef implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cf<PointF, PointF> f22017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ve f22018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22019d;

    public ef(String str, cf<PointF, PointF> cfVar, ve veVar, boolean z3) {
        this.f22016a = str;
        this.f22017b = cfVar;
        this.f22018c = veVar;
        this.f22019d = z3;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new dd(pcVar, vfVar, this);
    }

    public cf<PointF, PointF> b() {
        return this.f22017b;
    }

    public ve c() {
        return this.f22018c;
    }

    public String a() {
        return this.f22016a;
    }
}
