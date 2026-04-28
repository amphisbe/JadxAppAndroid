package com.facebook.ads.redexgen.core;

import android.util.SparseArray;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JN {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final SparseArray<JO> A09;
    public final boolean A0A;

    public JN(int i7, boolean z3, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, SparseArray<JO> sparseArray) {
        this.A03 = i7;
        this.A0A = z3;
        this.A08 = i9;
        this.A02 = i10;
        this.A04 = i11;
        this.A01 = i12;
        this.A00 = i13;
        this.A07 = i14;
        this.A06 = i15;
        this.A05 = i16;
        this.A09 = sparseArray;
    }

    public final void A00(JN jn) {
        SparseArray<JO> sparseArray = jn.A09;
        for (int i7 = 0; i7 < sparseArray.size(); i7++) {
            SparseArray<JO> sparseArray2 = this.A09;
            int i9 = sparseArray.keyAt(i7);
            sparseArray2.put(i9, sparseArray.valueAt(i7));
        }
    }
}
