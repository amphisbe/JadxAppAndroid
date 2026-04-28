package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1869Tc implements InterfaceC1902Uk {
    public WeakReference<C1792Qc> A00;

    public C1869Tc(C1792Qc c1792Qc) {
        this.A00 = new WeakReference<>(c1792Qc);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1902Uk
    public final void AEW(boolean z3) {
        if (this.A00.get() != null) {
            this.A00.get().A1f(z3, false);
        }
    }
}
