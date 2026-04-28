package com.google.gson.internal.bind;

import g7.C3519c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import m.AbstractC3879d;

/* JADX INFO: renamed from: com.google.gson.internal.bind.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3039h extends C3519c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C3038g f20589r = new C3038g();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.gson.x f20590s = new com.google.gson.x("closed");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f20591o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f20592p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.gson.s f20593q;

    public C3039h() {
        super(f20589r);
        this.f20591o = new ArrayList();
        this.f20593q = com.google.gson.u.f20689a;
    }

    @Override // g7.C3519c
    public final void G(double d9) {
        if (this.f32381h == 1 || (!Double.isNaN(d9) && !Double.isInfinite(d9))) {
            X(new com.google.gson.x(Double.valueOf(d9)));
        } else {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d9);
        }
    }

    @Override // g7.C3519c
    public final void I(long j) {
        X(new com.google.gson.x(Long.valueOf(j)));
    }

    @Override // g7.C3519c
    public final void K(Boolean bool) {
        if (bool == null) {
            X(com.google.gson.u.f20689a);
        } else {
            X(new com.google.gson.x(bool));
        }
    }

    @Override // g7.C3519c
    public final void P(Number number) {
        if (number == null) {
            X(com.google.gson.u.f20689a);
            return;
        }
        if (this.f32381h != 1) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        X(new com.google.gson.x(number));
    }

    @Override // g7.C3519c
    public final void Q(String str) {
        if (str == null) {
            X(com.google.gson.u.f20689a);
        } else {
            X(new com.google.gson.x(str));
        }
    }

    @Override // g7.C3519c
    public final void R(boolean z3) {
        X(new com.google.gson.x(Boolean.valueOf(z3)));
    }

    public final com.google.gson.s W() {
        return (com.google.gson.s) AbstractC3879d.j(1, this.f20591o);
    }

    public final void X(com.google.gson.s sVar) {
        if (this.f20592p != null) {
            if (!(sVar instanceof com.google.gson.u) || this.k) {
                com.google.gson.v vVar = (com.google.gson.v) W();
                String str = this.f20592p;
                vVar.getClass();
                vVar.f20690a.put(str, sVar);
            }
            this.f20592p = null;
            return;
        }
        if (this.f20591o.isEmpty()) {
            this.f20593q = sVar;
            return;
        }
        com.google.gson.s sVarW = W();
        if (!(sVarW instanceof com.google.gson.r)) {
            throw new IllegalStateException();
        }
        ((com.google.gson.r) sVarW).f20688a.add(sVar);
    }

    @Override // g7.C3519c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.f20591o;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(f20590s);
    }

    @Override // g7.C3519c, java.io.Flushable
    public final void flush() {
    }

    @Override // g7.C3519c
    public final void h() {
        com.google.gson.r rVar = new com.google.gson.r();
        X(rVar);
        this.f20591o.add(rVar);
    }

    @Override // g7.C3519c
    public final void k() {
        com.google.gson.v vVar = new com.google.gson.v();
        X(vVar);
        this.f20591o.add(vVar);
    }

    @Override // g7.C3519c
    public final void m() {
        ArrayList arrayList = this.f20591o;
        if (arrayList.isEmpty() || this.f20592p != null) {
            throw new IllegalStateException();
        }
        if (!(W() instanceof com.google.gson.r)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // g7.C3519c
    public final void n() {
        ArrayList arrayList = this.f20591o;
        if (arrayList.isEmpty() || this.f20592p != null) {
            throw new IllegalStateException();
        }
        if (!(W() instanceof com.google.gson.v)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // g7.C3519c
    public final void o(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f20591o.isEmpty() || this.f20592p != null) {
            throw new IllegalStateException("Did not expect a name");
        }
        if (!(W() instanceof com.google.gson.v)) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f20592p = str;
    }

    @Override // g7.C3519c
    public final C3519c q() {
        X(com.google.gson.u.f20689a);
        return this;
    }
}
