package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class HP implements InterfaceC1945Wc {
    public final /* synthetic */ C12514n A00;

    public HP(C12514n c12514n) {
        this.A00 = c12514n;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1945Wc
    public final void ACp() {
        this.A00.A0M.ACy(this.A00.A0C);
        this.A00.A0M.ACZ();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1945Wc
    public final void AEn(float f5) {
        int i7;
        float totalForce = (this.A00.A0C - f5) + (this.A00.A0a ? 0 : this.A00.A0P.getDuration());
        if (this.A00.A0a) {
            i7 = this.A00.A0C;
        } else {
            i7 = this.A00.A0B;
        }
        float seenTime = i7;
        this.A00.A0M.AJs(totalForce / seenTime);
    }
}
