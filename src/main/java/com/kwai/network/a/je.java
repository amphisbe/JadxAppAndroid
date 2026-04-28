package com.kwai.network.a;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class je {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f22432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f22435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f22436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22438i;
    public final double j;
    public final boolean k;

    public je(String str, String str2, double d9, int i7, int i9, double d10, double d11, int i10, int i11, double d12, boolean z3) {
        this.f22430a = str;
        this.f22431b = str2;
        this.f22432c = d9;
        this.f22433d = i7;
        this.f22434e = i9;
        this.f22435f = d10;
        this.f22436g = d11;
        this.f22437h = i10;
        this.f22438i = i11;
        this.j = d12;
        this.k = z3;
    }

    public int hashCode() {
        int iF = (((((int) (((double) AbstractC3879d.f(this.f22430a.hashCode() * 31, 31, this.f22431b)) + this.f22432c)) * 31) + this.f22433d) * 31) + this.f22434e;
        long jDoubleToLongBits = Double.doubleToLongBits(this.f22435f);
        return (((iF * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.f22437h;
    }
}
