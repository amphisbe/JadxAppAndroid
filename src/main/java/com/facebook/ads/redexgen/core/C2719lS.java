package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2719lS implements InterfaceC1556Gw {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final boolean A06;

    public C2719lS(long j, long j9, int i7, int i9, boolean z3) {
        this.A05 = j;
        this.A04 = j9;
        this.A01 = i9 == -1 ? 1 : i9;
        this.A00 = i7;
        this.A06 = z3;
        if (j == -1) {
            this.A02 = -1L;
            this.A03 = -9223372036854775807L;
        } else {
            this.A02 = j - j9;
            this.A03 = A01(j, j9, i7);
        }
    }

    private long A00(long j) {
        long j9 = (((long) this.A00) * j) / 8000000;
        long positionOffset = this.A01;
        long j10 = j9 / positionOffset;
        long positionOffset2 = this.A01;
        long positionOffset3 = j10 * positionOffset2;
        if (this.A02 != -1) {
            positionOffset3 = Math.min(positionOffset3, this.A02 - ((long) this.A01));
        }
        long positionOffset4 = Math.max(positionOffset3, 0L);
        long positionOffset5 = this.A04;
        return positionOffset5 + positionOffset4;
    }

    public static long A01(long j, long j9, int i7) {
        return ((Math.max(0L, j - j9) * 8) * 1000000) / ((long) i7);
    }

    public final long A02(long j) {
        return A01(j, this.A04, this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final long A7l() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final C1555Gv A8t(long j) {
        if (this.A02 == -1 && !this.A06) {
            return new C1555Gv(new C1557Gx(0L, this.A04));
        }
        long jA00 = A00(j);
        long jA02 = A02(jA00);
        C1557Gx seekPoint = new C1557Gx(jA02, jA00);
        if (this.A02 == -1 || jA02 >= j || ((long) this.A01) + jA00 >= this.A05) {
            return new C1555Gv(seekPoint);
        }
        long seekTimeUs = ((long) this.A01) + jA00;
        long secondSeekPosition = A02(seekTimeUs);
        return new C1555Gv(seekPoint, new C1557Gx(secondSeekPosition, seekTimeUs));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final boolean AAa() {
        return this.A02 != -1 || this.A06;
    }
}
