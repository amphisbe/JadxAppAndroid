package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1599Io {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public IP A06;
    public C1598In A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public long[] A0E = new long[0];
    public int[] A0C = new int[0];
    public int[] A0B = new int[0];
    public long[] A0D = new long[0];
    public boolean[] A0G = new boolean[0];
    public boolean[] A0F = new boolean[0];
    public final C4J A0H = new C4J();

    public final long A00(int i7) {
        return this.A0D[i7];
    }

    public final void A01() {
        this.A01 = 0;
        this.A05 = 0L;
        this.A09 = false;
        this.A08 = false;
        this.A0A = false;
        this.A07 = null;
    }

    public final void A02(int i7) {
        this.A0H.A0d(i7);
        this.A08 = true;
        this.A0A = true;
    }

    public final void A03(int i7, int i9) {
        this.A01 = i7;
        this.A00 = i9;
        if (this.A0C.length < i7) {
            this.A0E = new long[i7];
            this.A0C = new int[i7];
        }
        if (this.A0B.length < i9) {
            int i10 = (i9 * 125) / 100;
            this.A0B = new int[i10];
            this.A0D = new long[i10];
            this.A0G = new boolean[i10];
            this.A0F = new boolean[i10];
        }
    }

    public final void A04(C4J c4j) {
        c4j.A0k(this.A0H.A0l(), 0, this.A0H.A0A());
        this.A0H.A0f(0);
        this.A0A = false;
    }

    public final void A05(InterfaceC2715lN interfaceC2715lN) throws IOException {
        interfaceC2715lN.readFully(this.A0H.A0l(), 0, this.A0H.A0A());
        this.A0H.A0f(0);
        this.A0A = false;
    }

    public final boolean A06(int i7) {
        return this.A08 && this.A0F[i7];
    }
}
