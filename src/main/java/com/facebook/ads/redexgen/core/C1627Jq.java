package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1627Jq implements InterfaceC1945Wc {
    public final /* synthetic */ C12675d A00;

    public C1627Jq(C12675d c12675d) {
        this.A00 = c12675d;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1945Wc
    public final void ACp() {
        this.A00.A0B = false;
        if (this.A00.A06 != null) {
            this.A00.A06.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1945Wc
    public final void AEn(float f5) {
        if (this.A00.A06 != null) {
            this.A00.A06.setProgressImmediate(100.0f * (1.0f - (f5 / this.A00.getAdInfo().A0K().A00())));
        }
    }
}
