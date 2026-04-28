package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class NR {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 115);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{11, 77, 81, 72, 73};
    }

    public static void A02(C2249dL c2249dL, AbstractC2524hy abstractC2524hy, boolean z3, NP np) {
        if (!U7.A27(c2249dL)) {
            SF sf = new SF(c2249dL);
            NB nbA07 = abstractC2524hy.A20().A0H().A07();
            sf.A0e(new C1892Ua(abstractC2524hy.A25(), c2249dL.A0A()));
            if (nbA07 == null) {
                np.AEZ(AdError.CACHE_ERROR);
                return;
            }
            if (nbA07.A0O()) {
                np.AEa();
                return;
            }
            SB sb2 = new SB(nbA07.A0F(), abstractC2524hy.A17(), abstractC2524hy.A0v());
            sb2.A04 = true;
            sb2.A03 = A00(0, 5, 86);
            switch (NO.A00[nbA07.A0A().ordinal()]) {
                case 1:
                case 2:
                    sf.A0Y(sb2);
                    break;
            }
            sf.A0c(new SD(abstractC2524hy.A23().A01(), -1, -1, abstractC2524hy.A17(), abstractC2524hy.A0v()));
            sf.A0c(new SD(nbA07.A0E(), -1, -1, abstractC2524hy.A17(), abstractC2524hy.A0v()));
            sf.A0X(new C2504hZ(c2249dL, np, sf, nbA07, z3), new S8(abstractC2524hy.A17(), abstractC2524hy.A0v()));
            return;
        }
        np.AEa();
    }
}
