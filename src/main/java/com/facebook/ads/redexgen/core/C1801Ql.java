package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1801Ql {
    public C1798Qi A00 = new C1798Qi();
    public final InterfaceC1799Qj A01;

    public C1801Ql(InterfaceC1799Qj interfaceC1799Qj) {
        this.A01 = interfaceC1799Qj;
    }

    public final View A00(int i7, int i9, int i10, int i11) {
        int iA8Z = this.A01.A8Z();
        int next = this.A01.A8Y();
        int childEnd = i9 > i7 ? 1 : -1;
        View view = null;
        while (i7 != i9) {
            View viewA79 = this.A01.A79(i7);
            int iA7C = this.A01.A7C(viewA79);
            int i12 = this.A01.A7B(viewA79);
            this.A00.A03(iA8Z, next, iA7C, i12);
            if (i10 != 0) {
                this.A00.A01();
                this.A00.A02(i10);
                if (this.A00.A04()) {
                    return viewA79;
                }
            }
            if (i11 != 0) {
                this.A00.A01();
                this.A00.A02(i11);
                if (this.A00.A04()) {
                    view = viewA79;
                }
            }
            i7 += childEnd;
        }
        return view;
    }
}
