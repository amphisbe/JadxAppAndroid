package com.facebook.ads.redexgen.core;

import android.text.Layout;
import java.util.Comparator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JC {
    public static final Comparator<JC> A02 = new Comparator() { // from class: com.facebook.ads.redexgen.X.JB
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Integer.compare(((JC) obj2).A00, ((JC) obj).A00);
        }
    };
    public final int A00;
    public final C2877o2 A01;

    public JC(CharSequence charSequence, Layout.Alignment alignment, float f5, int i7, int i9, float f10, int i10, float f11, boolean z3, int i11, int i12) {
        C3C cueBuilder = new C3C().A0G(charSequence).A0F(alignment).A07(f5, i7).A09(i9).A04(f10).A0A(i10).A06(f11);
        if (z3) {
            cueBuilder.A0C(i11);
        }
        this.A01 = cueBuilder.A0H();
        this.A00 = i12;
    }
}
