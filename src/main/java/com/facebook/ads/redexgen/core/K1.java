package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class K1 extends AbstractRunnableC1936Vt {
    public final /* synthetic */ AbstractC2054aB A00;

    public K1(AbstractC2054aB abstractC2054aB) {
        this.A00 = abstractC2054aB;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC1936Vt
    public final void A07() {
        this.A00.setPressed(false);
        this.A00.postOnAnimationDelayed(this.A00.A09, this.A00.A08);
    }
}
