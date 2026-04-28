package com.kwai.network.a;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class mf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final re f22720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cf<PointF, PointF> f22721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final re f22722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final re f22723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final re f22724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final re f22725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final re f22726i;

    public enum a {
        Star(1),
        Polygon(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22730a;

        a(int i7) {
            this.f22730a = i7;
        }
    }

    public mf(String str, a aVar, re reVar, cf<PointF, PointF> cfVar, re reVar2, re reVar3, re reVar4, re reVar5, re reVar6) {
        this.f22718a = str;
        this.f22719b = aVar;
        this.f22720c = reVar;
        this.f22721d = cfVar;
        this.f22722e = reVar2;
        this.f22723f = reVar3;
        this.f22724g = reVar4;
        this.f22725h = reVar5;
        this.f22726i = reVar6;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new kd(pcVar, vfVar, this);
    }

    public re b() {
        return this.f22725h;
    }

    public String c() {
        return this.f22718a;
    }

    public re d() {
        return this.f22724g;
    }

    public re e() {
        return this.f22726i;
    }

    public re f() {
        return this.f22720c;
    }

    public cf<PointF, PointF> g() {
        return this.f22721d;
    }

    public re h() {
        return this.f22722e;
    }

    public a i() {
        return this.f22719b;
    }

    public re a() {
        return this.f22723f;
    }
}
