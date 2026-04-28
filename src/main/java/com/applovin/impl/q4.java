package com.applovin.impl;

import com.applovin.mediation.MaxError;

/* JADX INFO: loaded from: classes.dex */
public class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r4 f15320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f15323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MaxError f15324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f15325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f15326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f15327h;

    public interface a {
        void a(q4 q4Var);
    }

    private q4(r4 r4Var, com.applovin.impl.mediation.h hVar, String str, MaxError maxError, long j, long j9) {
        this(r4Var, str, maxError, j, j9, hVar != null ? hVar.i() : null, hVar != null ? hVar.b() : null, false);
    }

    public static q4 a(r4 r4Var, com.applovin.impl.mediation.h hVar, String str, long j, long j9) {
        if (r4Var == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (hVar != null) {
            return new q4(r4Var, hVar, str, null, j, j9);
        }
        throw new IllegalArgumentException("No adapterWrapper specified");
    }

    public long b() {
        return this.f15326g;
    }

    public MaxError c() {
        return this.f15324e;
    }

    public String d() {
        return this.f15321b;
    }

    public String e() {
        return this.f15323d;
    }

    public r4 f() {
        return this.f15320a;
    }

    public boolean g() {
        return this.f15327h;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SignalCollectionResult{mSignalProviderSpec=");
        sb2.append(this.f15320a);
        sb2.append(", mSdkVersion='");
        sb2.append(this.f15321b);
        sb2.append("', mAdapterVersion='");
        sb2.append(this.f15322c);
        sb2.append("', mSignalDataLength='");
        String str = this.f15323d;
        sb2.append(str != null ? str.length() : 0);
        sb2.append("', mErrorMessage=");
        MaxError maxError = this.f15324e;
        return N.n(sb2, maxError != null ? maxError.getMessage() : "", '}');
    }

    private q4(r4 r4Var, String str, MaxError maxError, long j, long j9, String str2, String str3, boolean z3) {
        this.f15320a = r4Var;
        this.f15323d = str;
        this.f15324e = maxError;
        this.f15325f = j;
        this.f15326g = j9;
        this.f15321b = str2;
        this.f15322c = str3;
        this.f15327h = z3;
    }

    public static q4 a(r4 r4Var, MaxError maxError) {
        return a(r4Var, (com.applovin.impl.mediation.h) null, maxError, -1L, -1L);
    }

    public static q4 a(r4 r4Var, com.applovin.impl.mediation.h hVar, MaxError maxError, long j, long j9) {
        if (r4Var != null) {
            return new q4(r4Var, hVar, null, maxError, j, j9);
        }
        throw new IllegalArgumentException("No spec specified");
    }

    public static q4 a(q4 q4Var) {
        return new q4(q4Var.f(), q4Var.e(), q4Var.c(), q4Var.f15325f, q4Var.f15326g, q4Var.d(), q4Var.a(), true);
    }

    public String a() {
        return this.f15322c;
    }
}
