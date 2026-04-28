package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2608jS implements InterfaceC1556Gw {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C1648Kl A04;

    public C2608jS(C1648Kl c1648Kl, int i7, long j, long j9) {
        this.A04 = c1648Kl;
        this.A00 = i7;
        this.A03 = j;
        this.A01 = (j9 - j) / ((long) c1648Kl.A02);
        this.A02 = A00(this.A01);
    }

    private long A00(long j) {
        return AbstractC12384a.A0U(j * ((long) this.A00), 1000000L, this.A04.A04);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final long A7l() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final C1555Gv A8t(long j) {
        long jA0T = AbstractC12384a.A0T((((long) this.A04.A04) * j) / (((long) this.A00) * 1000000), 0L, this.A01 - 1);
        long j9 = this.A03 + (((long) this.A04.A02) * jA0T);
        long jA00 = A00(jA0T);
        C1557Gx c1557Gx = new C1557Gx(jA00, j9);
        if (jA00 >= j || jA0T == this.A01 - 1) {
            return new C1555Gv(c1557Gx);
        }
        long j10 = 1 + jA0T;
        return new C1555Gv(c1557Gx, new C1557Gx(A00(j10), this.A03 + (((long) this.A04.A02) * j10)));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final boolean AAa() {
        return true;
    }
}
