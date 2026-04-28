package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2403fr extends AbstractRunnableC1923Vg {
    public final /* synthetic */ C2402fq A00;

    public C2403fr(C2402fq c2402fq) {
        this.A00 = c2402fq;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC1923Vg
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onLoggingImpression(this.A00.A01.A07());
        }
    }
}
