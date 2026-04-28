package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1543Gj {
    public static byte[] A09;
    public static String[] A0A = {"EsB1Svc2O0r", "neXgiGAVZF2hPSW", "e5UrGC6TzR", "xWVfqfZ1XD25z1nFBwMIBfHnywy3RQhb", "m9mgew9TdIxun9z0pjAF4NJPGlbJBstI", "nE", "RVA0jPrNpk", "4CgUEtTVWe3Kq65nNHH5xBV3YKPxdnIZ"};
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final String A07;
    public final List<byte[]> A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1543Gj A00(C4J c4j) throws C11942i {
        try {
            c4j.A0g(21);
            int iA0I = c4j.A0I() & 3;
            int iA0I2 = c4j.A0I();
            int i7 = 0;
            int iA09 = c4j.A09();
            for (int i9 = 0; i9 < iA0I2; i9++) {
                c4j.A0g(1);
                int iA0M = c4j.A0M();
                for (int i10 = 0; i10 < iA0M; i10++) {
                    int iA0M2 = c4j.A0M();
                    i7 += iA0M2 + 4;
                    c4j.A0g(iA0M2);
                }
            }
            c4j.A0f(iA09);
            byte[] bArr = new byte[i7];
            int i11 = 0;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            float f5 = 1.0f;
            String strA03 = null;
            for (int i17 = 0; i17 < iA0I2; i17++) {
                int iA0I3 = c4j.A0I() & 63;
                int iA0M3 = c4j.A0M();
                for (int i18 = 0; i18 < iA0M3; i18++) {
                    int iA0M4 = c4j.A0M();
                    System.arraycopy(AbstractC1550Gq.A03, 0, bArr, i11, AbstractC1550Gq.A03.length);
                    int length = i11 + AbstractC1550Gq.A03.length;
                    System.arraycopy(c4j.A0l(), c4j.A09(), bArr, length, iA0M4);
                    if (iA0I3 == 33 && i18 == 0) {
                        C1547Gn c1547GnA05 = AbstractC1550Gq.A05(bArr, length, length + iA0M4);
                        i12 = c1547GnA05.A0A;
                        i13 = c1547GnA05.A08;
                        i14 = c1547GnA05.A02;
                        i15 = c1547GnA05.A01;
                        i16 = c1547GnA05.A03;
                        f5 = c1547GnA05.A00;
                        strA03 = C3U.A03(c1547GnA05.A07, c1547GnA05.A0B, c1547GnA05.A06, c1547GnA05.A05, c1547GnA05.A0C, c1547GnA05.A04);
                    }
                    i11 = length + iA0M4;
                    c4j.A0g(iA0M4);
                }
            }
            return new C1543Gj(i7 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iA0I + 1, i12, i13, f5, strA03, i14, i15, i16);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw C11942i.A01(A01(0, 25, 126), e2);
        }
    }

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i7, i7 + i9);
        int i11 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0A[5].length() == 29) {
                throw new RuntimeException();
            }
            A0A[5] = "YyBlh7kREcvGfk8zeLahZrRMr2fR36";
            if (i11 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 68);
            i11++;
        }
    }

    public static void A02() {
        A09 = new byte[]{ByteCompanionObject.MAX_VALUE, 72, 72, 85, 72, 26, 74, 91, 72, 73, 83, 84, 93, 26, 114, ByteCompanionObject.MAX_VALUE, 108, 121, 26, 89, 85, 84, 92, 83, 93};
    }

    static {
        A02();
    }

    public C1543Gj(List<byte[]> initializationData, int i7, int i9, int i10, float f5, String str, int i11, int i12, int i13) {
        this.A08 = initializationData;
        this.A05 = i7;
        this.A06 = i9;
        this.A04 = i10;
        this.A00 = f5;
        this.A07 = str;
        this.A02 = i11;
        this.A01 = i12;
        this.A03 = i13;
    }
}
