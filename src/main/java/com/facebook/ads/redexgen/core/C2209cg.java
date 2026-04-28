package com.facebook.ads.redexgen.core;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2209cg {
    public final SparseArray<int[]> A00 = new SparseArray<>();

    public final void A00(int i7, int[] iArr) {
        this.A00.put(i7, iArr);
    }

    public final boolean A01(int i7) {
        return this.A00.indexOfKey(i7) >= 0;
    }

    public final int[] A02(int i7) {
        return this.A00.get(i7);
    }
}
