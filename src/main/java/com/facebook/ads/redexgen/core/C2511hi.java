package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2511hi implements InterfaceC1820Re {
    public final /* synthetic */ AbstractC2524hy A00;
    public final /* synthetic */ NG A01;
    public final /* synthetic */ NH A02;
    public final /* synthetic */ C2249dL A03;
    public final /* synthetic */ boolean A04;

    public C2511hi(NH nh, C2249dL c2249dL, boolean z3, AbstractC2524hy abstractC2524hy, NG ng) {
        this.A02 = nh;
        this.A03 = c2249dL;
        this.A04 = z3;
        this.A00 = abstractC2524hy;
        this.A01 = ng;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1820Re
    public final void ACM() {
        if (U7.A1l(this.A03) && this.A04) {
            this.A02.A02.add(AbstractC2161bu.A01(this.A03, this.A00, 1, new C2512hj(this)));
        } else {
            this.A01.ACG();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1820Re
    public final void ACN() {
        this.A01.ACF(AdError.CACHE_ERROR);
    }
}
