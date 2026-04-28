package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2509hg implements S7 {
    public final /* synthetic */ AbstractC2524hy A00;
    public final /* synthetic */ NG A01;
    public final /* synthetic */ NH A02;
    public final /* synthetic */ C2249dL A03;
    public final /* synthetic */ boolean A04;

    public C2509hg(NH nh, C2249dL c2249dL, boolean z3, AbstractC2524hy abstractC2524hy, NG ng) {
        this.A02 = nh;
        this.A03 = c2249dL;
        this.A04 = z3;
        this.A00 = abstractC2524hy;
        this.A01 = ng;
    }

    private void A00(boolean z3) {
        if (z3) {
            if (U7.A1l(this.A03) && this.A04) {
                this.A02.A02.add(AbstractC2161bu.A01(this.A03, this.A00, 1, new C2510hh(this)));
                return;
            } else {
                this.A01.ACG();
                return;
            }
        }
        this.A01.ACF(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.core.S7
    public final void ACh() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.core.S7
    public final void ACq() {
        A00(true);
    }
}
