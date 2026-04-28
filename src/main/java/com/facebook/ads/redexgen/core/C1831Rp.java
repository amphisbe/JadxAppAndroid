package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1831Rp {
    public final long A00;
    public final EnumC1830Ro A01;
    public final String A02;
    public final boolean A03;

    public C1831Rp(String str, boolean z3, EnumC1830Ro enumC1830Ro) {
        this(str, z3, enumC1830Ro, System.currentTimeMillis());
    }

    public C1831Rp(String str, boolean z3, EnumC1830Ro enumC1830Ro, long j) {
        this.A02 = str;
        this.A03 = z3;
        this.A01 = enumC1830Ro;
        this.A00 = j;
    }

    public static C1831Rp A00() {
        return new C1831Rp("", true, EnumC1830Ro.A05, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC1830Ro A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
