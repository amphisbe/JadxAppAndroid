package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6P extends C2408fw {
    public C6P(R0 r02) {
        super(r02);
    }

    @Override // com.facebook.ads.redexgen.core.C2408fw, com.facebook.ads.redexgen.core.InterfaceC1980Xn
    public final /* bridge */ /* synthetic */ void A3w(View view, int i7, RelativeLayout.LayoutParams layoutParams) {
        super.A3w(view, i7, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.C2408fw, com.facebook.ads.redexgen.core.InterfaceC1980Xn
    public final /* bridge */ /* synthetic */ void A3x(View view, RelativeLayout.LayoutParams layoutParams) {
        super.A3x(view, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.C2408fw, com.facebook.ads.redexgen.core.InterfaceC1980Xn
    public final void A4b(String str) {
        super.A4b(str);
        if (this.A00.get() == null) {
            return;
        }
        String strA03 = EnumC2271dh.A08.A03();
        String rewardedVideoError = EnumC2271dh.A09.A03();
        if (str.equals(strA03)) {
            this.A00.get().finish(11);
        } else if (str.equals(rewardedVideoError)) {
            this.A00.get().finish(12);
        }
    }

    @Override // com.facebook.ads.redexgen.core.C2408fw, com.facebook.ads.redexgen.core.InterfaceC1980Xn
    public final /* bridge */ /* synthetic */ void A4c(String str, C1870Td c1870Td) {
        super.A4c(str, c1870Td);
    }

    @Override // com.facebook.ads.redexgen.core.C2408fw, com.facebook.ads.redexgen.core.InterfaceC1980Xn
    public final /* bridge */ /* synthetic */ void AAf(String str, N9 n92) {
        super.AAf(str, n92);
    }

    @Override // com.facebook.ads.redexgen.core.C2408fw, com.facebook.ads.redexgen.core.InterfaceC1980Xn
    public final /* bridge */ /* synthetic */ void ACf(int i7) {
        super.ACf(i7);
    }
}
