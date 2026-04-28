package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0K, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0K extends C11430h {
    public C12825s A00;
    public List<C2216cn> A01;

    public C0K(C2249dL c2249dL) {
        super(c2249dL);
        this.A00 = new C12825s(this, 1, null, null, null);
    }

    public final void A20(C2322eX c2322eX) {
        if (this.A00 != null) {
            this.A00.A0c(c2322eX);
        }
    }

    public C12825s getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0d(this.A01);
    }
}
