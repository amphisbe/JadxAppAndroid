package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2672kU implements InterfaceC1607Iw {
    public long A00 = -1;
    public long A01 = -1;
    public C1540Gg A02;
    public C1541Gh A03;

    public C2672kU(C1541Gh c1541Gh, C1540Gg c1540Gg) {
        this.A03 = c1541Gh;
        this.A02 = c1540Gg;
    }

    public final void A00(long j) {
        this.A00 = j;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1607Iw
    public final InterfaceC1556Gw A5R() {
        C3M.A08(this.A00 != -1);
        return new C2712lK(this.A03, this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1607Iw
    public final long AGd(InterfaceC2715lN interfaceC2715lN) {
        if (this.A01 < 0) {
            return -1L;
        }
        long result = -(this.A01 + 2);
        this.A01 = -1L;
        return result;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1607Iw
    public final void AJR(long j) {
        long[] jArr = this.A02.A01;
        this.A01 = jArr[AbstractC12384a.A0L(jArr, j, true, true)];
    }
}
