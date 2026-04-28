package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2710lI implements InterfaceC1556Gw {
    public final long A00;
    public final C1555Gv A01;

    public C2710lI(long j) {
        this(j, 0L);
    }

    public C2710lI(long j, long j9) {
        this.A00 = j;
        this.A01 = new C1555Gv(j9 == 0 ? C1557Gx.A04 : new C1557Gx(0L, j9));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final long A7l() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final C1555Gv A8t(long j) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final boolean AAa() {
        return false;
    }
}
