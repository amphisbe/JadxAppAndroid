package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2418g7 implements QI {
    public final /* synthetic */ C12966g A00;

    public C2418g7(C12966g c12966g) {
        this.A00 = c12966g;
    }

    @Override // com.facebook.ads.redexgen.core.QI
    public final void ACK(AbstractC1796Qg abstractC1796Qg) {
        abstractC1796Qg.A0d(true);
        if (abstractC1796Qg.A06 != null && abstractC1796Qg.A07 == null) {
            abstractC1796Qg.A06 = null;
        }
        abstractC1796Qg.A07 = null;
        if (!abstractC1796Qg.A0G() && !this.A00.A1x(abstractC1796Qg.A0H) && abstractC1796Qg.A0i()) {
            this.A00.removeDetachedView(abstractC1796Qg.A0H, false);
        }
    }
}
