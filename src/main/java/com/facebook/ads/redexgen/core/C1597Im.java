package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1597Im {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final C2926or A07;
    public final long[] A08;
    public final long[] A09;
    public final C1598In[] A0A;

    public C1597Im(int i7, int i9, long j, long j9, long j10, C2926or c2926or, int i10, C1598In[] c1598InArr, int i11, long[] jArr, long[] jArr2) {
        this.A00 = i7;
        this.A03 = i9;
        this.A06 = j;
        this.A05 = j9;
        this.A04 = j10;
        this.A07 = c2926or;
        this.A02 = i10;
        this.A0A = c1598InArr;
        this.A01 = i11;
        this.A08 = jArr;
        this.A09 = jArr2;
    }

    public final C1598In A00(int i7) {
        if (this.A0A == null) {
            return null;
        }
        return this.A0A[i7];
    }
}
