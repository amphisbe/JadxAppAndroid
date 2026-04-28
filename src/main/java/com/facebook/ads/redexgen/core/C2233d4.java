package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2233d4 {
    public KE A00;
    public final C1700Ml A01;
    public final C1710Mw A02;
    public final N0 A03;
    public final N9 A04;
    public final C2249dL A05;
    public final C1892Ua A06;
    public static final int A09 = (int) (AbstractC1952Wl.A02 * 4.0f);
    public static final int A07 = (int) (AbstractC1952Wl.A02 * 72.0f);
    public static final int A08 = (int) (AbstractC1952Wl.A02 * 8.0f);

    public C2233d4(C2249dL c2249dL, US us, AbstractC2524hy abstractC2524hy) {
        this.A05 = c2249dL;
        this.A06 = new C1892Ua(abstractC2524hy.A25(), us);
        this.A01 = abstractC2524hy.A1z();
        this.A02 = abstractC2524hy.A20().A0I();
        this.A04 = abstractC2524hy.A23();
        this.A03 = abstractC2524hy.A20().A0K();
    }

    private View A00(KE ke) {
        C2069aQ c2069aQ = new C2069aQ(this.A05, this.A01.A01(), true, false, false);
        c2069aQ.A04(this.A02.A0F(), this.A02.A04(), null, false, true);
        c2069aQ.setAlignment(17);
        C2063aK c2063aK = new C2063aK(this.A05);
        XP.A0K(c2063aK, 0);
        c2063aK.setRadius(50);
        new KZ(c2063aK, this.A05).A04().A07(this.A04.A01());
        LinearLayout linearLayout = new LinearLayout(this.A05);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(c2063aK, new LinearLayout.LayoutParams(A07, A07));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A08, 0, A08);
        linearLayout.addView(c2069aQ, layoutParams);
        if (ke != null) {
            XP.A0H(ke);
            linearLayout.addView(ke, layoutParams);
            if (TextUtils.isEmpty(ke.getText())) {
                XP.A0F(ke);
            }
        }
        return linearLayout;
    }

    private C12966g A01() {
        C12966g c12966g = new C12966g(this.A05);
        c12966g.setLayoutManager(new C2429gI(this.A05, 0, false));
        c12966g.setAdapter(new C1483Eb(this.A05, this.A03.A02(), A09, this.A00));
        return c12966g;
    }

    private final EnumC2232d3 A02() {
        if (!this.A03.A02().isEmpty()) {
            return EnumC2232d3.A03;
        }
        return EnumC2232d3.A02;
    }

    public final Pair<EnumC2232d3, View> A03(KE ke) {
        View viewA01;
        this.A00 = ke;
        EnumC2232d3 enumC2232d3A02 = A02();
        switch (C2231d2.A00[enumC2232d3A02.ordinal()]) {
            case 1:
                viewA01 = A01();
                break;
            default:
                viewA01 = A00(this.A00);
                break;
        }
        AbstractC1894Uc.A04(viewA01, this.A06, UZ.A0S);
        return new Pair<>(enumC2232d3A02, viewA01);
    }
}
