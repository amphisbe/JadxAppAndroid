package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class G6 implements InterfaceC1945Wc {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractRunnableC1936Vt A01;
    public final /* synthetic */ G2 A02;
    public final /* synthetic */ C1452Cw A03;

    public G6(G2 g22, int i7, C1452Cw c1452Cw, AbstractRunnableC1936Vt abstractRunnableC1936Vt) {
        this.A02 = g22;
        this.A00 = i7;
        this.A03 = c1452Cw;
        this.A01 = abstractRunnableC1936Vt;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1945Wc
    public final void ACp() throws Throwable {
        this.A01.run();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1945Wc
    public final void AEn(float f5) {
        this.A02.A08.setProgress(100.0f * (1.0f - (f5 / this.A00)));
        if (this.A03 != null) {
            C1452Cw c1452Cw = this.A03;
            float percentage = this.A00;
            c1452Cw.A07((int) ((percentage - f5) * 1000.0f));
        }
    }
}
