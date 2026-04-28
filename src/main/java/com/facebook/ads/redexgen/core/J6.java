package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class J6 extends AbstractRunnableC1936Vt {
    public final /* synthetic */ C1603Is A00;
    public final /* synthetic */ boolean A01;

    public J6(C1603Is c1603Is, boolean z3) {
        this.A00 = c1603Is;
        this.A01 = z3;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC1936Vt
    public final void A07() {
        AbstractC1979Xm abstractC1979XmA0C = this.A00.A0c.A0C();
        if (abstractC1979XmA0C == null) {
            return;
        }
        abstractC1979XmA0C.setPageDetailsVisible((this.A01 || abstractC1979XmA0C.A0B()) ? false : true);
        abstractC1979XmA0C.setToolbarActionMode(this.A00.getCloseButtonStyle());
    }
}
