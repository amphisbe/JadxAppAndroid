package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2123bI extends AbstractRunnableC1936Vt {
    public final /* synthetic */ C2223cu A00;

    public C2123bI(C2223cu c2223cu) {
        this.A00 = c2223cu;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC1936Vt
    public final void A07() {
        for (C1857Sq c1857Sq : C1856Sp.A02()) {
            C1856Sp.A0A(this.A00, c1857Sq.A02(), c1857Sq.A00(), c1857Sq.A01(), false);
        }
        C1856Sp.A02().clear();
    }
}
