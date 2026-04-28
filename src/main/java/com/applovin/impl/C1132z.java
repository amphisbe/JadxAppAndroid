package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1132z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f16393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f16394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f16395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f16396g;

    public C1132z(String str, int i7) {
        this.f16394e = str;
        this.f16395f = i7;
        String[] strArrSplit = str.split(",");
        boolean z3 = strArrSplit.length == 3 || strArrSplit.length == 4;
        this.f16396g = z3;
        if (z3) {
            this.f16390a = a(strArrSplit[0]);
            this.f16391b = a(strArrSplit[1]);
            this.f16392c = a(strArrSplit[2]);
            this.f16393d = strArrSplit.length == 4 ? a(strArrSplit[3]) : "";
            return;
        }
        this.f16390a = "";
        this.f16391b = "";
        this.f16392c = "";
        this.f16393d = "";
    }

    public boolean a(Object obj) {
        return obj instanceof C1132z;
    }

    public String b() {
        return this.f16390a;
    }

    public String c() {
        return this.f16391b;
    }

    public String d() {
        return this.f16394e;
    }

    public String e() {
        return this.f16392c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1132z)) {
            return false;
        }
        C1132z c1132z = (C1132z) obj;
        if (!c1132z.a(this)) {
            return false;
        }
        String strB = b();
        String strB2 = c1132z.b();
        if (strB != null ? !strB.equals(strB2) : strB2 != null) {
            return false;
        }
        String strC = c();
        String strC2 = c1132z.c();
        if (strC != null ? !strC.equals(strC2) : strC2 != null) {
            return false;
        }
        String strE = e();
        String strE2 = c1132z.e();
        if (strE != null ? !strE.equals(strE2) : strE2 != null) {
            return false;
        }
        String strA = a();
        String strA2 = c1132z.a();
        return strA != null ? strA.equals(strA2) : strA2 == null;
    }

    public int f() {
        return this.f16395f;
    }

    public boolean g() {
        return this.f16390a.equals("applovin.com");
    }

    public boolean h() {
        return this.f16396g;
    }

    public int hashCode() {
        String strB = b();
        int iHashCode = strB == null ? 43 : strB.hashCode();
        String strC = c();
        int iHashCode2 = ((iHashCode + 59) * 59) + (strC == null ? 43 : strC.hashCode());
        String strE = e();
        int iHashCode3 = (iHashCode2 * 59) + (strE == null ? 43 : strE.hashCode());
        String strA = a();
        return (iHashCode3 * 59) + (strA != null ? strA.hashCode() : 43);
    }

    public String toString() {
        return "AppAdsTxtEntry(domainName=" + b() + ", publisherId=" + c() + ", relationship=" + e() + ", certificateAuthorityId=" + a() + ", rawValue=" + d() + ", rowNumber=" + f() + ", valid=" + h() + ")";
    }

    public String a() {
        return this.f16393d;
    }

    private String a(String str) {
        return str.replace((char) 173, ' ').trim();
    }

    public C1132z(String str) {
        this(str, -1);
    }
}
