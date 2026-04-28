package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2722lV implements InterfaceC1556Gw {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final GL A06;

    public C2722lV(GL gl, long j, long j9, long j10, long j11, long j12, long j13) {
        this.A06 = gl;
        this.A03 = j;
        this.A05 = j9;
        this.A02 = j10;
        this.A04 = j11;
        this.A01 = j12;
        this.A00 = j13;
    }

    public final long A05(long j) {
        return this.A06.AJf(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final long A7l() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final C1555Gv A8t(long j) {
        return new C1555Gv(new C1557Gx(j, GK.A05(this.A06.AJf(j), this.A05, this.A02, this.A04, this.A01, this.A00)));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final boolean AAa() {
        return true;
    }
}
