package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.De, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1460De extends AbstractC1738Nz {
    public final /* synthetic */ C1458Dc A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1460De(C1458Dc c1458Dc, double d9, double d10, double d11, boolean z3) {
        super(d9, d10, d11, z3);
        this.A00 = c1458Dc;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1738Nz
    public final void A00(boolean z3, boolean z7, O1 o12) {
        if ((!U7.A0z(this.A00.A0D) || !this.A00.A09) && z7) {
            this.A00.A09 = true;
            this.A00.A0R(this.A00.A0J, this.A00.A0J(EnumC2256dS.A03));
        }
    }
}
