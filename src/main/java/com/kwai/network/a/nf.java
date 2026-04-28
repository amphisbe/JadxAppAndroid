package com.kwai.network.a;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class nf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cf<PointF, PointF> f22850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ve f22851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final re f22852d;

    public nf(String str, cf<PointF, PointF> cfVar, ve veVar, re reVar) {
        this.f22849a = str;
        this.f22850b = cfVar;
        this.f22851c = veVar;
        this.f22852d = reVar;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new ld(pcVar, vfVar, this);
    }

    public String b() {
        return this.f22849a;
    }

    public cf<PointF, PointF> c() {
        return this.f22850b;
    }

    public ve d() {
        return this.f22851c;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f22850b + ", size=" + this.f22851c + '}';
    }

    public re a() {
        return this.f22852d;
    }
}
