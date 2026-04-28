package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2198cV {
    public String A02;
    public String A03;
    public String A04;
    public final C1710Mw A06;
    public final N9 A07;
    public final C2249dL A08;
    public C1712My A01 = C1712My.A01(null);
    public int A00 = 1000;
    public boolean A05 = false;

    public C2198cV(C2249dL c2249dL, C1710Mw c1710Mw, N9 n92) {
        this.A08 = c2249dL;
        this.A06 = c1710Mw;
        this.A07 = n92;
    }

    public final C2198cV A09(int i7) {
        this.A00 = i7;
        return this;
    }

    public final C2198cV A0A(C1712My c1712My) {
        this.A01 = c1712My;
        return this;
    }

    public final C2198cV A0B(String str) {
        this.A04 = str;
        return this;
    }

    public final C2198cV A0C(String str) {
        this.A02 = str;
        return this;
    }

    public final C2198cV A0D(String str) {
        this.A03 = str;
        return this;
    }

    public final C2198cV A0E(boolean z3) {
        this.A05 = z3;
        return this;
    }

    public final C2200cX A0F() {
        return new C2200cX(this, null);
    }
}
