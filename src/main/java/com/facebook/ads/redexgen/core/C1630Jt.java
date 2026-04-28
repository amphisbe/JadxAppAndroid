package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1630Jt implements InterfaceC1945Wc {
    public final /* synthetic */ C12695f A00;

    public C1630Jt(C12695f c12695f) {
        this.A00 = c12695f;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1945Wc
    public final void ACp() {
        this.A00.A02 = false;
        if (this.A00.A07 != null) {
            this.A00.A07.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1945Wc
    public final void AEn(float f5) {
        if (this.A00.A07 != null) {
            this.A00.A07.setProgressImmediate(100.0f * (1.0f - (f5 / this.A00.getAdInfo().A0K().A00())));
        }
    }
}
