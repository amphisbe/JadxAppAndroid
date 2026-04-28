package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2411fz extends QT {
    public boolean A00 = false;
    public final /* synthetic */ AbstractC2410fy A01;

    public C2411fz(AbstractC2410fy abstractC2410fy) {
        this.A01 = abstractC2410fy;
    }

    @Override // com.facebook.ads.redexgen.core.QT
    public final void A0L(C12966g c12966g, int i7) {
        super.A0L(c12966g, i7);
        if (i7 == 0 && this.A00) {
            this.A00 = false;
            this.A01.A0F();
        }
    }

    @Override // com.facebook.ads.redexgen.core.QT
    public final void A0M(C12966g c12966g, int i7, int i9) {
        if (i7 != 0 || i9 != 0) {
            this.A00 = true;
        }
    }
}
