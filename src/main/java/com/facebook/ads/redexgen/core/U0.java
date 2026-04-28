package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class U0 {
    public final int A00;
    public final C1889Tx A01;

    public U0(int i7, C1889Tx c1889Tx) {
        this.A00 = i7;
        this.A01 = c1889Tx;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() throws IOException {
        return this.A01.A05();
    }

    public final C1880To A02(int i7, byte[] bArr, int i9, int[] iArr, int i10) throws IOException {
        return this.A01.A06(i7, bArr, i9, iArr, i10);
    }

    public final void A03() throws IOException {
        this.A01.A07();
    }

    public final void A04() throws IOException {
        this.A01.A08();
    }

    public final boolean A05(byte[] bArr) throws IOException {
        return this.A01.A09(bArr);
    }
}
