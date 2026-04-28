package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FL extends FrameLayout implements InterfaceC1981Xo {
    public static byte[] A0B;
    public static final RelativeLayout.LayoutParams A0C;
    public R0 A00;
    public Intent A01;
    public Bundle A02;
    public InterfaceC1981Xo A03;
    public final AbstractC2524hy A04;
    public final AbstractC2524hy A05;
    public final R0 A06;
    public final C2249dL A07;
    public final US A08;
    public final XC A09;
    public final InterfaceC1980Xn A0A;

    public static String A08(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0B = new byte[]{117, 105, 100, 102, 96, 104, 96, 107, 113};
    }

    static {
        A0A();
        A0C = new RelativeLayout.LayoutParams(-1, -1);
    }

    public FL(C2249dL c2249dL, US us, AbstractC2524hy abstractC2524hy, AbstractC2524hy abstractC2524hy2, InterfaceC1980Xn interfaceC1980Xn, R0 r02) {
        super(c2249dL);
        this.A07 = c2249dL;
        this.A08 = us;
        this.A05 = abstractC2524hy;
        this.A04 = abstractC2524hy2;
        this.A0A = interfaceC1980Xn;
        this.A06 = r02;
        this.A09 = new XC(this);
        this.A09.A05(XB.A02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1665Lc A05(C2228cz c2228cz, YY yy) {
        return new C1665Lc(this.A07, this.A08, this.A0A, this.A04, this.A04.A1A(), yy, true, c2228cz);
    }

    private C12293r A06() {
        if (this.A04.A20().A0H().A07() != null) {
            this.A05.A1M(this.A04.A20().A0H().A07().A0N());
            this.A05.A1N(this.A04.A20().A0H().A07().A0P());
        }
        LX lx = new LX();
        C2228cz c2228czA07 = A07(lx, this.A04);
        C12293r c12293r = new C12293r(this.A07, lx, this.A08, this.A05, new SF(this.A07), this.A0A);
        c12293r.setVideoLeadingPlayableAdListener(new FM(this, c2228czA07, lx));
        return c12293r;
    }

    private C2228cz A07(YY yy, AbstractC2524hy abstractC2524hy) {
        NB nbA07 = abstractC2524hy.A20().A0H().A07();
        if (nbA07 == null || !nbA07.A0M()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(A08(0, 9, 37), yy.A8d());
        return new C2228cz(this.A07, abstractC2524hy, nbA07, this.A08, null, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        if (this.A03 != null) {
            this.A03.onDestroy();
            if (this.A03 instanceof View) {
                ((View) this.A03).setVisibility(8);
                removeView((View) this.A03);
            }
        }
    }

    private final void A0B(Intent intent, Bundle bundle, R0 r02) {
        this.A03 = A06();
        this.A03.AAl(intent, bundle, r02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1981Xo
    public final void AAl(Intent intent, Bundle bundle, R0 r02) {
        this.A01 = intent;
        this.A02 = bundle;
        this.A00 = r02;
        this.A0A.A3x(this, A0C);
        A0B(intent, bundle, r02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1981Xo
    public final void AEV(boolean z3) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1981Xo
    public final void AF0(boolean z3) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1981Xo
    public final void AIB(Bundle bundle) {
    }

    public InterfaceC1981Xo getContentView() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1981Xo
    public String getCurrentClientToken() {
        return this.A05.A25();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1981Xo
    public final boolean onActivityResult(int i7, int i9, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1981Xo
    public final void onDestroy() {
    }

    public void setListener(InterfaceC1980Xn interfaceC1980Xn) {
    }
}
