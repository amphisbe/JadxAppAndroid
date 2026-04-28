package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2040Zv extends LinearLayout {
    public static byte[] A0A;
    public static final LinearLayout.LayoutParams A0B;
    public LinearLayout A00;
    public TextView A01;
    public String A02;
    public boolean A03;
    public final int A04;
    public final View.OnClickListener A05;
    public final RelativeLayout A06;
    public final C2249dL A07;
    public final KE A08;
    public final C2063aK A09;

    public static String A0d(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 11);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0e() {
        A0A = new byte[]{-96, -93, -93, -92, -77, -96, -88, -85, -78};
    }

    public abstract void A0h(int i7);

    static {
        A0e();
        A0B = new LinearLayout.LayoutParams(-2, -2);
    }

    public AbstractC2040Zv(C2249dL c2249dL, KE ke, int i7, C1712My c1712My, boolean z3, String str, US us, InterfaceC1980Xn interfaceC1980Xn, C2322eX c2322eX, XH xh, N3 n32, boolean z7, String str2) {
        super(c2249dL);
        this.A02 = A0d(0, 0, 37);
        XP.A0I(this);
        this.A07 = c2249dL;
        this.A04 = i7;
        this.A03 = z7;
        this.A02 = str2;
        this.A09 = new C2063aK(c2249dL);
        XP.A0K(this.A09, 0);
        XP.A0I(this.A09);
        if (z7) {
            this.A00 = new LinearLayout(c2249dL);
            this.A01 = new TextView(c2249dL);
            XP.A0I(this.A01);
        }
        if (ke == null) {
            this.A08 = new KE(c2249dL, str, c1712My, z3, us, interfaceC1980Xn, c2322eX, xh, n32);
        } else {
            this.A08 = ke;
        }
        XP.A0E(1001, this.A08);
        this.A05 = AbstractC2074aV.A03(this.A08, A0d(0, 9, 52));
        this.A06 = new RelativeLayout(c2249dL);
        this.A06.setLayoutParams(A0B);
        XP.A0I(this.A06);
    }

    public void A0f() {
    }

    public void A0g() {
        this.A09.setOnClickListener(this.A05);
    }

    public final KE getCTAButton() {
        return this.A08;
    }

    public View getExpandableLayout() {
        return null;
    }

    public final ImageView getIconView() {
        return this.A09;
    }

    public void setInfo(C1710Mw c1710Mw, C1713Mz c1713Mz, String str, String str2, InterfaceC1962Wv interfaceC1962Wv, InterfaceC2049a4 interfaceC2049a4) {
        this.A08.setCta(c1713Mz, str, new HashMap(), interfaceC1962Wv, interfaceC2049a4);
        new KZ(this.A09, this.A07).A05(this.A04, this.A04).A07(str2);
    }

    public void setTitleMaxLines(int i7) {
    }
}
