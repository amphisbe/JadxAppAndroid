package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2399fn extends AbstractRunnableC1936Vt {
    public final /* synthetic */ C2398fm A00;
    public final /* synthetic */ C5G A01;

    public C2399fn(C2398fm c2398fm, C5G c5g) {
        this.A00 = c2398fm;
        this.A01 = c5g;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC1936Vt
    public final void A07() {
        this.A01.setAdViewabilityChecker(this.A00.A02.A1B());
        this.A00.A02.A1f(true, true);
    }
}
