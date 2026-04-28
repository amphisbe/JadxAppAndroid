package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7I, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7I {
    public final long A00;
    public final long A01;
    public static final C7I A04 = new C7I(0, 0);
    public static final C7I A02 = new C7I(Long.MAX_VALUE, Long.MAX_VALUE);
    public static final C7I A06 = new C7I(Long.MAX_VALUE, 0);
    public static final C7I A05 = new C7I(0, Long.MAX_VALUE);
    public static final C7I A03 = A04;

    public C7I(long j, long j9) {
        C3M.A07(j >= 0);
        C3M.A07(j9 >= 0);
        this.A01 = j;
        this.A00 = j9;
    }

    public final long A00(long minPositionUs, long j, long j9) {
        if (this.A01 == 0 && this.A00 == 0) {
            return minPositionUs;
        }
        long jA0V = AbstractC12384a.A0V(minPositionUs, this.A01, Long.MIN_VALUE);
        long jA0S = AbstractC12384a.A0S(minPositionUs, this.A00, Long.MAX_VALUE);
        boolean z3 = true;
        boolean z7 = jA0V <= j && j <= jA0S;
        if (jA0V > j9 || j9 > jA0S) {
            z3 = false;
        }
        if (z7 && z3) {
            long jAbs = Math.abs(j - minPositionUs);
            long maxPositionUs = Math.abs(j9 - minPositionUs);
            if (jAbs <= maxPositionUs) {
                return j;
            }
            return j9;
        }
        if (z7) {
            return j;
        }
        if (z3) {
            return j9;
        }
        return jA0V;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7I c7i = (C7I) obj;
        return this.A01 == c7i.A01 && this.A00 == c7i.A00;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
