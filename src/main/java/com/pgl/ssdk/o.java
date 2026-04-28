package com.pgl.ssdk;

/* JADX INFO: loaded from: classes3.dex */
public final class o<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f30696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f30697b;

    public o(A a3, B b8) {
        this.f30696a = a3;
        this.f30697b = b8;
    }

    public static <A, B> o<A, B> a(A a3, B b8) {
        return new o<>(a3, b8);
    }

    public B b() {
        return this.f30697b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        A a3 = this.f30696a;
        if (a3 == null) {
            if (oVar.f30696a != null) {
                return false;
            }
        } else if (!a3.equals(oVar.f30696a)) {
            return false;
        }
        B b8 = this.f30697b;
        if (b8 == null) {
            if (oVar.f30697b != null) {
                return false;
            }
        } else if (!b8.equals(oVar.f30697b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        A a3 = this.f30696a;
        int iHashCode = ((a3 == null ? 0 : a3.hashCode()) + 31) * 31;
        B b8 = this.f30697b;
        return iHashCode + (b8 != null ? b8.hashCode() : 0);
    }

    public A a() {
        return this.f30696a;
    }
}
