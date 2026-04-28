package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EV implements InterfaceC2347ew {
    public final /* synthetic */ C2246dI A00;

    public EV(C2246dI c2246dI) {
        this.A00 = c2246dI;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2347ew
    public final void AGQ() {
        if (this.A00.A02 != null) {
            this.A00.A02.A4b(this.A00.A03.A8w());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2347ew
    public final void AGS(C2349ey c2349ey) {
        if (this.A00.A02 == null) {
            return;
        }
        if (c2349ey != null && c2349ey.A00()) {
            this.A00.A02.A4b(this.A00.A03.A8x());
        } else {
            this.A00.A02.A4b(this.A00.A03.A8w());
        }
    }
}
