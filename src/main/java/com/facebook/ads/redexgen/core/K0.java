package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class K0 implements InterfaceC2033Zo {
    public final WeakReference<C12715h> A00;

    public K0(C12715h c12715h) {
        this.A00 = new WeakReference<>(c12715h);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2033Zo
    public final void ADT(C2032Zn c2032Zn) {
        C12715h c12715h = this.A00.get();
        if (c12715h != null) {
            c12715h.A04 = c2032Zn.A00() != null;
            c12715h.A02();
        }
    }
}
