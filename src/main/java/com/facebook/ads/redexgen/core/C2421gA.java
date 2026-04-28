package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2421gA implements InterfaceC1803Qn {
    public final /* synthetic */ C12966g A00;

    public C2421gA(C12966g c12966g) {
        this.A00 = c12966g;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1803Qn
    public final void AGP(AbstractC1796Qg abstractC1796Qg, QJ qj, QJ qj2) {
        this.A00.A1l(abstractC1796Qg, qj, qj2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1803Qn
    public final void AGR(AbstractC1796Qg abstractC1796Qg, QJ qj, QJ qj2) {
        this.A00.A0r.A0Y(abstractC1796Qg);
        this.A00.A1m(abstractC1796Qg, qj, qj2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1803Qn
    public final void AGT(AbstractC1796Qg abstractC1796Qg, QJ qj, QJ qj2) {
        abstractC1796Qg.A0d(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0R(abstractC1796Qg, abstractC1796Qg, qj, qj2)) {
                this.A00.A1O();
            }
        } else {
            if (!this.A00.A05.A0Q(abstractC1796Qg, qj, qj2)) {
                return;
            }
            this.A00.A1O();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1803Qn
    public final void AJo(AbstractC1796Qg abstractC1796Qg) {
        this.A00.A06.A1F(abstractC1796Qg.A0H, this.A00.A0r);
    }
}
