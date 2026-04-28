package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.50, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass50 extends AbstractC1576Hr {
    public static String[] A09 = {"48gXxVXafINQx", "X9eHMFtmNxkudREV2ga0mL63IUwpVFyn", "fDHVKSg", "BJ3S", "6p1nQLD", "GwvdfXoW7Tkcgx6xI32", "XjSW5yJHqMwpzXQP1hTrWYHuzeodWOV3", "mLwcnNPCnn6Mi"};
    public static final RelativeLayout.LayoutParams A0A = new RelativeLayout.LayoutParams(-1, -1);
    public C1946Wd A00;
    public AbstractC2083ae A01;
    public C1452Cw A02;
    public final int A03;
    public final ImageView A04;
    public final C1892Ua A05;
    public final AbstractC1979Xm A06;
    public final InterfaceC2196cT A07;
    public final AtomicBoolean A08;

    public AnonymousClass50(C2249dL c2249dL, YY yy, int i7, US us, AbstractC2524hy abstractC2524hy, InterfaceC1980Xn interfaceC1980Xn, AbstractC1979Xm abstractC1979Xm, C1892Ua c1892Ua, boolean z3, boolean z7, InterfaceC2196cT interfaceC2196cT, int i9, int i10) {
        super(c2249dL, yy, us, abstractC2524hy, i7, z3, z7, interfaceC1980Xn, i10);
        this.A08 = new AtomicBoolean(false);
        this.A03 = i9;
        this.A07 = interfaceC2196cT;
        this.A04 = new ImageView(getContext());
        this.A06 = abstractC1979Xm;
        this.A05 = c1892Ua;
        if (abstractC2524hy.A1U()) {
            this.A02 = new C1452Cw(c2249dL, this.A03);
        }
        this.A04.setScaleType(ImageView.ScaleType.CENTER);
        this.A04.setAdjustViewBounds(true);
        new KZ(this.A04, c2249dL).A05(abstractC2524hy.A20().A0H().A00(), abstractC2524hy.A20().A0H().A01()).A06(new C1569Hj(this)).A07(abstractC2524hy.A20().A0H().A08());
        A08(c2249dL.getResources().getConfiguration().orientation);
    }

    private AbstractC2083ae A02(int i7) {
        if (this.A04.getParent() != null) {
            XP.A0H(this.A04);
        }
        boolean z3 = i7 != 2;
        C2086ah c2086ah = new C2086ah(super.A07, super.A08, this.A0B, super.A06, this.A04, this.A0D, this.A0A);
        C2086ah interstitialLayoutParamsBuilder = c2086ah.A0K(this.A06.getToolbarHeight());
        interstitialLayoutParamsBuilder.A0R(this.A06).A0J(i7).A0V(z3).A0U(super.A00).A0N(this.A05);
        if (this.A02 != null) {
            c2086ah.A0T(this.A02);
        }
        c2086ah.A0M(MI.A00(super.A07, super.A08, "", WQ.A00(super.A06.A20().A0J().A05()), new HashMap(), super.A06.A21()));
        c2086ah.A0S(this.A07);
        return AbstractC2084af.A00(c2086ah.A0W(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A08.get()) {
            A1C();
        }
    }

    private void A08(int i7) {
        XP.A0H(this.A01);
        this.A01 = A02(i7);
        if (this.A01 instanceof JU) {
            ((JU) this.A01).setChildChainedAd(true);
        } else if (this.A01 instanceof C1603Is) {
            AbstractC2083ae abstractC2083ae = this.A01;
            String[] strArr = A09;
            if (strArr[1].charAt(0) != strArr[6].charAt(0)) {
                throw new RuntimeException();
            }
            A09[5] = "Sp2NSSouatJBlog5Q54";
            ((C1603Is) abstractC2083ae).setChildChainedAd(true);
        }
        addView(this.A01, 0, A0A);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final ME A1A(String str) {
        return this.A01.A1A(str);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final void A1B() {
        if (U7.A1u(super.A07)) {
            super.A07.A0B().AJj(this.A04);
        }
        if (this.A01 != null) {
            this.A01.A1B();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final void A1D() {
        if (this.A01 instanceof C1634Jx) {
            AbstractC2083ae abstractC2083ae = this.A01;
            String[] strArr = A09;
            if (strArr[7].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            A09[3] = "fHRV";
            ((C1634Jx) abstractC2083ae).A1O();
            return;
        }
        if (this.A01 instanceof C1603Is) {
            ((C1603Is) this.A01).A1R(false);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final void A1E() {
        int iA02 = super.A06.A20().A0H().A02();
        int secondsForNextCta = this.A03;
        if (secondsForNextCta > 0) {
            this.A00 = new C1946Wd(this.A03, 100.0f, 100L, new Handler(Looper.getMainLooper()), new HV(this));
            this.A00.A07();
            if (iA02 >= 0) {
                this.A06.setProgressSpinnerInvisible(true);
            }
            if (iA02 != 0) {
                int secondsForNextCta2 = this.A03;
                if (iA02 < secondsForNextCta2) {
                    if (iA02 <= 0) {
                        return;
                    }
                    new C1946Wd(iA02, new HS(this)).A07();
                    return;
                }
            }
            this.A06.setToolbarActionMode(8);
            return;
        }
        this.A07.AFE(false);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final void A1F(boolean z3) {
        this.A01.setChainedWatchAndBrowseSkippableStatus(z3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final void A1G(boolean z3) {
        if (this.A00 != null && this.A00.A05()) {
            this.A00.A06();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final void A1H(boolean z3) {
        if (this.A00 != null && !this.A00.A04()) {
            this.A00.A07();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final boolean A1I() {
        if (this.A01.A1K()) {
            if (!(this.A01 instanceof C1634Jx) || ((C1634Jx) this.A01).A1P()) {
                return (this.A01 instanceof C1603Is) && !((C1603Is) this.A01).A1T();
            }
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final boolean A1J() {
        if (this.A01 instanceof C1634Jx) {
            return ((C1634Jx) this.A01).A1P();
        }
        boolean z3 = this.A01 instanceof C1603Is;
        String[] strArr = A09;
        if (strArr[1].charAt(0) != strArr[6].charAt(0)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A09;
        strArr2[2] = "VUX6Wbk";
        strArr2[4] = "Kq1l7t9";
        if (z3) {
            return ((C1603Is) this.A01).A1T();
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public final boolean A1K() {
        if (this.A01 instanceof C1634Jx) {
            return ((C1634Jx) this.A01).A1Q();
        }
        if (this.A01 instanceof C1603Is) {
            return ((C1603Is) this.A01).A1U();
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr
    public C2194cR getFullScreenAdStyle() {
        C1712My colors = this.A01.getColors();
        return new C2194cR(this.A01.A1M(), C2194cR.A07, colors, KE.A05(super.A06), colors.A08(this.A01.A1M() || (this.A01 instanceof AbstractC1633Jw)), null);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1576Hr, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A01 instanceof C1634Jx) {
            this.A01.onConfigurationChanged(configuration);
        } else if (!super.A06.A20().A0T()) {
            A08(configuration.orientation);
        }
    }
}
