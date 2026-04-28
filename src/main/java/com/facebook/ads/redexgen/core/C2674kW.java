package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2674kW implements InterfaceC1556Gw {
    public final /* synthetic */ C2673kV A00;

    public C2674kW(C2673kV c2673kV) {
        this.A00 = c2673kV;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final long A7l() {
        return this.A00.A0B.A05(this.A00.A07);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final C1555Gv A8t(long j) {
        long jA06 = this.A00.A0B.A06(j);
        long j9 = this.A00.A09;
        long j10 = this.A00.A08;
        long targetGranule = this.A00.A09;
        long j11 = (j10 - targetGranule) * jA06;
        long targetGranule2 = this.A00.A07;
        long estimatedPosition = AbstractC12384a.A0T((j9 + (j11 / targetGranule2)) - 30000, this.A00.A09, this.A00.A08 - 1);
        return new C1555Gv(new C1557Gx(j, estimatedPosition));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final boolean AAa() {
        return true;
    }
}
