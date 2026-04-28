package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1887Tv implements InterfaceC2033Zo {
    public final /* synthetic */ TD A00;

    public C1887Tv(TD td) {
        this.A00 = td;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2033Zo
    public final void ADT(C2032Zn c2032Zn) {
        this.A00.A0D.set(c2032Zn.A00() != null);
        if (this.A00.A0E.get() && this.A00.A02 != null) {
            this.A00.A02.AEW(c2032Zn.A00() != null);
        }
    }
}
