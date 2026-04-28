package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2388fc extends AbstractRunnableC1923Vg {
    public final /* synthetic */ C2387fb A00;

    public C2388fc(C2387fb c2387fb) {
        this.A00 = c2387fb;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC1923Vg
    public final void A01() {
        if (this.A00.A01.A00.A00() != null) {
            this.A00.A01.A00.A00().onAdsLoaded();
        }
    }
}
