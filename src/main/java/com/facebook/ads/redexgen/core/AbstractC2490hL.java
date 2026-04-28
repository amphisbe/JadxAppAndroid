package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2490hL implements InterfaceC1693Me {
    public C1792Qc A00;

    public final void A00(C1792Qc c1792Qc) {
        this.A00 = c1792Qc;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1693Me
    public final void AEG(C2545iN c2545iN) {
        if (this.A00 != null && this.A00.A16() != null) {
            this.A00.A16().ACD();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1693Me
    public final void AEI(C2545iN c2545iN) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1693Me
    public final void AEK(C2545iN c2545iN, V1 v12) {
    }
}
