package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.k7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2649k7 implements J7 {
    public final long[] A00;
    public final C2877o2[] A01;

    public C2649k7(C2877o2[] c2877o2Arr, long[] jArr) {
        this.A01 = c2877o2Arr;
        this.A00 = jArr;
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final List<C2877o2> A7P(long j) {
        int iA0L = AbstractC12384a.A0L(this.A00, j, true, false);
        if (iA0L == -1 || this.A01[iA0L] == C2877o2.A0J) {
            return Collections.emptyList();
        }
        return Collections.singletonList(this.A01[iA0L]);
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final long A7v(int i7) {
        boolean z3 = true;
        C3M.A07(i7 >= 0);
        if (i7 >= this.A00.length) {
            z3 = false;
        }
        C3M.A07(z3);
        return this.A00[i7];
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final int A7w() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.core.J7
    public final int A8S(long j) {
        int iA0K = AbstractC12384a.A0K(this.A00, j, false, false);
        int index = this.A00.length;
        if (iA0K < index) {
            return iA0K;
        }
        return -1;
    }
}
