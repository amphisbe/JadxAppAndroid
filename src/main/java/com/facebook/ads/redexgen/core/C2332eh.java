package com.facebook.ads.redexgen.core;

import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2332eh {
    public C2336el A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C2332eh A00(C2336el c2336el) {
        this.A00 = c2336el;
        return this;
    }

    public final C2332eh A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C2332eh A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C2332eh A03(boolean z3) {
        this.A04 = z3;
        return this;
    }

    public final C2332eh A04(boolean z3) {
        this.A03 = z3;
        return this;
    }

    public final C2333ei A05() {
        return new C2333ei(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}
