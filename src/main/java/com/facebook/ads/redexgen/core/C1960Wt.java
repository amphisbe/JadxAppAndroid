package com.facebook.ads.redexgen.core;

import android.content.Context;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1960Wt implements SS {
    public static C1960Wt A07;
    public static byte[] A08;
    public LL A00;
    public SJ A01;
    public SR A02;
    public InterfaceC1848Sh A03;
    public TP A04;
    public InterfaceC1896Ue A05;
    public InterfaceC1419Bn A06;

    static {
        A07();
    }

    public static String A06(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A08 = new byte[]{15, 13, 13, 18, 13, 17, 14, 58, 13, 31, 45, 45, 35, 41, 40, -38, 30, 27, 46, 27, -38, 35, 40, 35, 46, 35, 27, 38, 35, 52, 31, 30, 28, 15, 26, 25, 28, 30, -3, 15, 29, 29, 19, 25, 24, -18, 11, 30, 11, -13, 24, 19, 30, 19, 11, 22, 19, 36, 15, 14};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0C(C2223cu c2223cu) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(c2223cu);
        this.A06 = A05(c2223cu, this.A03, A03(c2223cu));
        A09(c2223cu, A00(c2223cu, this.A06));
        A0A(c2223cu, this.A06);
        A0B(c2223cu, this.A06);
        if (this.A06 != null) {
            this.A06.A6V();
        }
    }

    public static InterfaceC1825Rj A00(C2223cu c2223cu, InterfaceC1419Bn interfaceC1419Bn) {
        if (!U7.A1m(c2223cu) || interfaceC1419Bn == null) {
            return null;
        }
        return AbstractC1826Rk.A00().A00(interfaceC1419Bn);
    }

    public static InterfaceC1848Sh A01(C2223cu c2223cu) {
        return AbstractC1849Si.A00().A00(c2223cu, new YJ());
    }

    public static synchronized C1960Wt A02() {
        if (A07 == null) {
            A07 = new C1960Wt();
        }
        return A07;
    }

    public static InterfaceC2328ed A03(C2223cu c2223cu) {
        if (!U7.A1i(c2223cu)) {
            return null;
        }
        return C2346ev.A01(c2223cu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.SS
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final synchronized InterfaceC1419Bn A97() {
        return this.A06;
    }

    public static InterfaceC1419Bn A05(C2223cu c2223cu, InterfaceC1848Sh interfaceC1848Sh, InterfaceC2328ed interfaceC2328ed) {
        if (!U7.A2e(c2223cu) || interfaceC2328ed == null || ProcessUtils.isRemoteRenderingProcess()) {
            return null;
        }
        return AbstractC2368fI.A00().A00(c2223cu, interfaceC1848Sh, interfaceC2328ed, VZ.A04(c2223cu), new X8(new VR(c2223cu, A06(0, 0, 9), null, V6.A08, 0, new VB(), X7.A01(U7.A0N(c2223cu)), null, null, new C2481hB()), c2223cu), C2366fG.A00().A00());
    }

    public static void A08() {
        VF.A05(A06(32, 28, 52), A06(8, 24, 68), A06(0, 8, 99));
    }

    public static void A09(C2223cu c2223cu, InterfaceC1825Rj interfaceC1825Rj) {
        if (!U7.A1m(c2223cu) || interfaceC1825Rj == null) {
            return;
        }
        AbstractC1823Rh.A00().A00(interfaceC1825Rj, c2223cu);
    }

    public static void A0A(C2223cu c2223cu, InterfaceC1419Bn interfaceC1419Bn) {
        if (!U7.A0m(c2223cu) || interfaceC1419Bn == null) {
            return;
        }
        new S4(c2223cu, interfaceC1419Bn, new S5(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(C2223cu c2223cu, InterfaceC1419Bn interfaceC1419Bn) {
        if (interfaceC1419Bn == null) {
            return;
        }
        UB.A00(c2223cu, interfaceC1419Bn);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final US A6f(C2223cu c2223cu) {
        return VG.A01(c2223cu);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized SR A6w(SQ sq) {
        if (this.A02 == null) {
            this.A02 = new XI(this);
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized SJ A78() {
        if (this.A01 == null) {
            this.A01 = new C2272di();
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized InterfaceC1848Sh A7d(SQ sq) {
        if (this.A03 == null) {
            this.A03 = A01(sq.A02());
        }
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized InterfaceC1861Su A7f(SQ sq) {
        return new C2022Zd(sq);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized ST A7p(final SQ sq) {
        return new YI(sq) { // from class: com.facebook.ads.redexgen.X.6K
            @Override // com.facebook.ads.redexgen.core.ST
            public final boolean A9e() {
                return CM.A09();
            }

            @Override // com.facebook.ads.redexgen.core.ST
            public final void ABq() {
                TK.A06(RB.A09(super.A00));
            }

            @Override // com.facebook.ads.redexgen.core.ST
            public final void ACE() {
                TK.A07(RB.A09(super.A00));
            }

            @Override // com.facebook.ads.redexgen.core.ST
            public final void ACe(C2223cu c2223cu) {
                AbstractC1725Nl.A01(c2223cu);
            }
        };
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized LL A84(SQ sq) {
        if (!U7.A13(sq)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = LM.A00().A00(new YH(sq));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized SV A8q(SQ sq) {
        return new XN(sq);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final C2223cu A8r(Context context) {
        C2223cu sdkContext = SP.A00();
        if (sdkContext == null) {
            C2223cu sdkContext2 = new C2223cu(context, this);
            SP.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized InterfaceC1896Ue A8s(C2223cu c2223cu) {
        if (this.A05 == null) {
            this.A05 = new VO(c2223cu);
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized TP A8y() {
        if (this.A04 == null) {
            this.A04 = new TP();
            A08();
        }
        return this.A04;
    }
}
