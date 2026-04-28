package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class LQ implements ZZ {
    public final /* synthetic */ ZO A00;

    public LQ(ZO zo) {
        this.A00 = zo;
    }

    @Override // com.facebook.ads.redexgen.core.ZZ
    public final void ACa(boolean z3) {
        this.A00.A0D(z3);
        if (!this.A00.A0C || this.A00.A00 == null) {
            return;
        }
        this.A00.A00.setEnabled(z3);
        this.A00.A00.setAlpha(z3 ? 1.0f : 0.3f);
    }

    @Override // com.facebook.ads.redexgen.core.ZZ
    public final void ADJ(boolean z3) {
        this.A00.A0D(z3);
        if (!this.A00.A0C || this.A00.A02 == null) {
            return;
        }
        this.A00.A02.setEnabled(z3);
        this.A00.A02.setAlpha(z3 ? 1.0f : 0.3f);
    }
}
