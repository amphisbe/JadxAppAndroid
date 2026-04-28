package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.k6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2648k6 implements J7 {
    public final C1621Jk A00;
    public final Map<String, C1628Jr> A01;
    public final Map<String, String> A02;
    public final Map<String, C1622Jl> A03;
    public final long[] A04;

    public C2648k6(C1621Jk c1621Jk, Map<String, C1628Jr> map, Map<String, C1622Jl> map2, Map<String, String> imageMap) {
        this.A00 = c1621Jk;
        this.A03 = map2;
        this.A02 = imageMap;
        this.A01 = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.A04 = c1621Jk.A0G();
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final List<C2877o2> A7P(long j) {
        return this.A00.A0E(j, this.A01, this.A03, this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final long A7v(int i7) {
        return this.A04[i7];
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final int A7w() {
        return this.A04.length;
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final int A8S(long j) {
        int iA0K = AbstractC12384a.A0K(this.A04, j, false, false);
        int index = this.A04.length;
        if (iA0K < index) {
            return iA0K;
        }
        return -1;
    }
}
