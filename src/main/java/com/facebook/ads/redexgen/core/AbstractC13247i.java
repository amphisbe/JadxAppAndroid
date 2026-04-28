package com.facebook.ads.redexgen.core;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC13247i extends AbstractC2847nX implements J7 {
    public long A00;
    public J7 A01;

    @Override // com.facebook.ads.redexgen.core.AbstractC2847nX
    public abstract void A0B();

    @Override // com.facebook.ads.redexgen.core.C5I
    public final void A0A() {
        super.A0A();
        this.A01 = null;
    }

    public final void A0C(long j, J7 j72, long j9) {
        super.A01 = j;
        this.A01 = j72;
        if (j9 == Long.MAX_VALUE) {
            j9 = super.A01;
        }
        this.A00 = j9;
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final List<C2877o2> A7P(long j) {
        return ((J7) C3M.A01(this.A01)).A7P(j - this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final long A7v(int i7) {
        return ((J7) C3M.A01(this.A01)).A7v(i7) + this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final int A7w() {
        return ((J7) C3M.A01(this.A01)).A7w();
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final int A8S(long j) {
        return ((J7) C3M.A01(this.A01)).A8S(j - this.A00);
    }
}
