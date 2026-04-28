package com.facebook.ads.redexgen.core;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.el, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2336el {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC2326eb A03;
    public Map<String, String> A04;
    public final int A05;
    public final int A06;

    public C2336el(int i7, int i9, int i10, int i11, int i12, Map<String, String> requestHeaders, InterfaceC2326eb interfaceC2326eb) {
        this.A06 = i7;
        this.A00 = i9;
        this.A02 = i10;
        this.A05 = i11;
        this.A01 = i12;
        this.A04 = requestHeaders;
        this.A03 = interfaceC2326eb;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final int A02() {
        return this.A02;
    }

    public final int A03() {
        return this.A05;
    }

    public final int A04() {
        return this.A06;
    }

    public final InterfaceC2326eb A05() {
        return this.A03;
    }

    public final Map<String, String> A06() {
        return this.A04;
    }
}
