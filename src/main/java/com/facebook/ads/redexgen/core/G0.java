package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class G0 implements InterfaceC2196cT {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1532Fy A01;

    public G0(C1532Fy c1532Fy, int i7) {
        this.A01 = c1532Fy;
        this.A00 = i7;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2196cT
    public final void ABr() {
        this.A01.A0E();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2196cT
    public final void ACZ() {
        this.A01.A0V(false, this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2196cT
    public final void ACy(int i7) {
        C1532Fy.A02(this.A01, i7);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2196cT
    public final void ADI(float f5) {
        if (!this.A01.A08) {
            this.A01.A0J(f5);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2196cT
    public final void AFE(boolean z3) {
        this.A01.A0U(z3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2196cT
    public final void AFg(String str) {
        this.A01.A0D.A0F().A3S(str);
        this.A01.A0I.A4b(this.A01.A0J.A7t());
        this.A01.A0K(3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2196cT
    public final void AJr() {
        this.A01.setUnskippableSecondsComplete(false);
        this.A01.A0H.setProgressImmediate(0.0f);
        this.A01.A0H.setToolbarActionMode(2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2196cT
    public final void AJs(float f5) {
        this.A01.A0H.setProgress(100.0f * f5);
    }
}
