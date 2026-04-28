package com.facebook.ads.redexgen.core;

import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1705Mr implements Serializable {
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public NB A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public final C1705Mr A0D(int i7) {
        this.A02 = i7;
        return this;
    }

    public final C1705Mr A0E(int i7) {
        this.A03 = i7;
        return this;
    }

    public final C1705Mr A0F(int i7) {
        this.A04 = i7;
        return this;
    }

    public final C1705Mr A0G(int i7) {
        this.A05 = i7;
        return this;
    }

    public final C1705Mr A0H(int i7) {
        this.A00 = i7;
        return this;
    }

    public final C1705Mr A0I(int i7) {
        this.A01 = i7;
        return this;
    }

    public final C1705Mr A0J(long j) {
        this.A06 = j;
        return this;
    }

    public final C1705Mr A0K(NB nb2) {
        this.A07 = nb2;
        return this;
    }

    public final C1705Mr A0L(String str) {
        this.A09 = str;
        return this;
    }

    public final C1705Mr A0M(String str) {
        this.A08 = str;
        return this;
    }

    public final C1705Mr A0N(boolean z3) {
        this.A0A = z3;
        return this;
    }

    public final C1705Mr A0O(boolean z3) {
        this.A0B = z3;
        return this;
    }

    public final C1705Mr A0P(boolean z3) {
        this.A0C = z3;
        return this;
    }

    public final C1706Ms A0Q() {
        return new C1706Ms(this);
    }
}
