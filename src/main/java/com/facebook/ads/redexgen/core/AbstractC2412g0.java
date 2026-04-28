package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2412g0 extends QK {
    public static String[] A01 = {"ofgeN", "GcYePxlnDkyLzFZQt8gXTfFAd", "bIohWxIGlUqKJ41hMBKnFxYrg", "ROugplE3NXuve66PKoPS6E1ZAyp", "eD20R2wAf", "s8oLKbIochRuLWrY7HR296xJjla", "faP6eJ6K6STeOEuOEXCJ6OuUaXzDbpLW", "oXM2gF3tn"};
    public boolean A00 = true;

    public abstract boolean A0X(AbstractC1796Qg abstractC1796Qg);

    public abstract boolean A0Y(AbstractC1796Qg abstractC1796Qg);

    public abstract boolean A0Z(AbstractC1796Qg abstractC1796Qg, int i7, int i9, int i10, int i11);

    public abstract boolean A0a(AbstractC1796Qg abstractC1796Qg, AbstractC1796Qg abstractC1796Qg2, int i7, int i9, int i10, int i11);

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0N(AbstractC1796Qg abstractC1796Qg) {
        return !this.A00 || abstractC1796Qg.A0f();
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0O(AbstractC1796Qg abstractC1796Qg, QJ qj, QJ qj2) {
        if (qj != null && (qj.A01 != qj2.A01 || qj.A03 != qj2.A03)) {
            return A0Z(abstractC1796Qg, qj.A01, qj.A03, qj2.A01, qj2.A03);
        }
        return A0X(abstractC1796Qg);
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0P(AbstractC1796Qg abstractC1796Qg, QJ qj, QJ qj2) {
        int i7 = qj.A01;
        int oldLeft = qj.A03;
        View view = abstractC1796Qg.A0H;
        int oldTop = qj2 == null ? view.getLeft() : qj2.A01;
        String[] strArr = A01;
        if (strArr[7].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[7] = "jyZdeafgD";
        strArr2[4] = "NUmje91r8";
        int top = qj2 == null ? view.getTop() : qj2.A03;
        if (!abstractC1796Qg.A0g() && (i7 != oldTop || oldLeft != top)) {
            view.layout(oldTop, top, view.getWidth() + oldTop, view.getHeight() + top);
            return A0Z(abstractC1796Qg, i7, oldLeft, oldTop, top);
        }
        return A0Y(abstractC1796Qg);
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0Q(AbstractC1796Qg abstractC1796Qg, QJ qj, QJ qj2) {
        if (qj.A01 != qj2.A01 || qj.A03 != qj2.A03) {
            return A0Z(abstractC1796Qg, qj.A01, qj.A03, qj2.A01, qj2.A03);
        }
        A0U(abstractC1796Qg);
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0R(AbstractC1796Qg abstractC1796Qg, AbstractC1796Qg abstractC1796Qg2, QJ qj, QJ qj2) {
        int i7;
        int i9;
        int i10 = qj.A01;
        int i11 = qj.A03;
        if (abstractC1796Qg2.A0l()) {
            i7 = qj.A01;
            i9 = qj.A03;
        } else {
            i7 = qj2.A01;
            i9 = qj2.A03;
        }
        return A0a(abstractC1796Qg, abstractC1796Qg2, i10, i11, i7, i9);
    }

    public final void A0T(AbstractC1796Qg abstractC1796Qg) {
        A0K(abstractC1796Qg);
    }

    public final void A0U(AbstractC1796Qg abstractC1796Qg) {
        A0K(abstractC1796Qg);
    }

    public final void A0V(AbstractC1796Qg abstractC1796Qg) {
        A0K(abstractC1796Qg);
    }

    public final void A0W(AbstractC1796Qg abstractC1796Qg, boolean z3) {
        A0K(abstractC1796Qg);
    }
}
