package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1994Yb {
    public int A00;
    public XX A01;
    public InterfaceC1998Yf A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public final C2249dL A0C;
    public boolean A0A = true;
    public boolean A0B = true;
    public boolean A09 = true;
    public boolean A07 = true;
    public boolean A08 = true;

    public C1994Yb(C2249dL c2249dL, InterfaceC1998Yf interfaceC1998Yf) {
        this.A0C = c2249dL;
        this.A02 = interfaceC1998Yf;
    }

    public final C1994Yb A0D(int i7) {
        this.A00 = i7;
        return this;
    }

    public final C1994Yb A0E(XX xx) {
        this.A01 = xx;
        return this;
    }

    public final C1994Yb A0F(String str) {
        this.A03 = str;
        return this;
    }

    public final C1994Yb A0G(String str) {
        this.A04 = str;
        return this;
    }

    public final C1994Yb A0H(String str) {
        this.A05 = str;
        return this;
    }

    public final C1994Yb A0I(String str) {
        this.A06 = str;
        return this;
    }

    public final C1994Yb A0J(boolean z3) {
        this.A09 = z3;
        return this;
    }

    public final C1994Yb A0K(boolean z3) {
        this.A0A = z3;
        return this;
    }

    public final C1994Yb A0L(boolean z3) {
        this.A0B = z3;
        return this;
    }

    public final C1995Yc A0M() {
        return new C1995Yc(this, null);
    }
}
