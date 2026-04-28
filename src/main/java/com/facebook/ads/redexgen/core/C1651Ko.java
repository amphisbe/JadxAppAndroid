package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1651Ko extends AbstractRunnableC1936Vt {
    public final WeakReference<C2322eX> A00;

    public C1651Ko(C2322eX c2322eX) {
        this.A00 = new WeakReference<>(c2322eX);
    }

    public C1651Ko(WeakReference<C2322eX> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC1936Vt
    public final void A07() {
        C2322eX viewabilityChecker = this.A00.get();
        if (viewabilityChecker != null) {
            viewabilityChecker.A0U();
        }
    }
}
