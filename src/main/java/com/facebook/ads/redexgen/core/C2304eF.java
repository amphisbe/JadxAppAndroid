package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.view.Surface;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2304eF {
    public static byte[] A02;
    public final C9V A00;
    public final C2732lf A01 = new C2732lf();

    static {
        A02();
    }

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-64, -54, -66, -64, 1, -1, 19, 17, 3, -64, -66, -40, -66, -64, -74, -64, -76, -74, 6, -7, 2, -8, -7, 6, -7, 6, -35, 2, -8, -7, 12, -74, -76, -50, -76, -74, -54, 37, -9, -6, 9, 16, -73, 2, -6, 8, 8, -10, -4, -6, -73, -75, -49, -75, -73, -75, 92, -82, -77, -86, -97, 92, 90, 116, 90, 92};
    }

    public C2304eF(C2249dL c2249dL) {
        EA trackSelectionFactory = new C2758m5(this.A01);
        AnonymousClass92 anonymousClass92 = new AnonymousClass92(trackSelectionFactory);
        C6S loadControl = new C2845nV();
        this.A00 = AbstractC12895z.A00(new C2842nS(c2249dL), anonymousClass92, loadControl, this.A01);
    }

    public static String A01(C2912od c2912od) {
        boolean z3 = c2912od instanceof C9Y;
        String strA00 = A00(36, 2, 118);
        String strA002 = A00(0, 14, 108);
        if (z3) {
            C9Y c9y = (C9Y) c2912od;
            return A00(55, 11, 8) + c9y.A03 + A00(14, 22, 98) + c9y.A02 + strA002 + c9y.getCause() + strA00;
        }
        return A00(41, 14, 99) + c2912od.getMessage() + strA002 + c2912od.getCause() + strA00;
    }

    public static boolean A03() {
        return true;
    }

    public final int A04() {
        return this.A00.A0I();
    }

    public final int A05() {
        return this.A00.A00();
    }

    public final long A06() {
        return this.A00.A7W();
    }

    public final long A07() {
        return this.A00.A7k();
    }

    public final C2302eD A08() {
        C2926or vf = this.A00.A0K();
        if (vf == null) {
            return null;
        }
        return new C2302eD(vf.A0L, vf.A0A);
    }

    public final void A09() {
        this.A00.A0L();
    }

    public final void A0A() {
        this.A00.A02();
    }

    public final void A0B() {
        this.A00.A01();
    }

    public final void A0C(float f5) {
        this.A00.A0M(f5);
    }

    public final void A0D(long j) {
        this.A00.A04(j);
    }

    public final void A0E(Surface surface) {
        this.A00.A0N(surface);
    }

    public final void A0F(C2223cu c2223cu, Uri uri) {
        if (U7.A2r(c2223cu, A03())) {
            C2308eJ cacheManager = C2308eJ.A06(c2223cu);
            InterfaceC12604w cachedDataSourceFactory = cacheManager.A0H(c2223cu);
            this.A00.A0Q(new AnonymousClass99(cachedDataSourceFactory).A04(uri));
            return;
        }
        CL mediaSource = new AnonymousClass99(new C2860nk(c2223cu, AbstractC12384a.A0j(c2223cu, A00(38, 3, 100)), this.A01)).A04(uri);
        this.A00.A0Q(mediaSource);
    }

    public final void A0G(InterfaceC2301eC interfaceC2301eC) {
        this.A00.A0O(new CR(this, interfaceC2301eC));
    }

    public final void A0H(final InterfaceC2303eE interfaceC2303eE) {
        this.A00.A0P(new InterfaceC2831nH() { // from class: com.facebook.ads.redexgen.X.27
            @Override // com.facebook.ads.redexgen.core.InterfaceC12474j
            public final void AFq(int i7, int i9, int i10, float f5) {
                interfaceC2303eE.AFq(i7, i9, i10, f5);
            }
        });
    }

    public final void A0I(boolean z3) {
        this.A00.A0S(z3);
    }

    public final boolean A0J() {
        return this.A00.A0T();
    }

    public final boolean A0K() {
        return this.A00.A0J() != null;
    }
}
