package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class M3 {
    public final long A00;
    public final long A01;

    public M3(long j, long j9) {
        this.A01 = j;
        this.A00 = j9;
    }

    public final boolean A00(long j, long j9) {
        return this.A00 == -1 ? j >= this.A01 : j9 != -1 && this.A01 <= j && j + j9 <= this.A01 + this.A00;
    }

    public final boolean A01(long j, long j9) {
        return this.A01 <= j ? this.A00 == -1 || this.A01 + this.A00 > j : j9 == -1 || j + j9 > this.A01;
    }
}
