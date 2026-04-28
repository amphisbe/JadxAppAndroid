package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GJ {
    public static byte[] A06;
    public static String[] A07 = {"f", "7N0kip4m3flPJ4wRylUb66l3ycty4bLO", "ZrqOCWQk631j6sxAoqisBRdwge9gr5QF", "2DRaKiCosA9Zs551XHqRbpaUmywwD6L7", "dzNr4lbarI8PqRX9M2ICRMrM1SnLdD", "nBYqh81NM1tC", "zWHuac", "46iX5XNzwkY5yhjGLtKEm3XHMbBVctSm"};
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final String A04;
    public final List<byte[]> A05;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static GJ A00(C4J c4j) throws C11942i {
        try {
            c4j.A0g(4);
            int iA0I = (c4j.A0I() & 3) + 1;
            if (iA0I == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iA0I2 = c4j.A0I() & 31;
            for (int i7 = 0; i7 < iA0I2; i7++) {
                arrayList.add(A03(c4j));
            }
            int iA0I3 = c4j.A0I();
            String[] strArr = A07;
            if (strArr[4].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A07[1] = "rQ6g8gs4UtzNEdd6WIb5nHQ3c92ce055";
            for (int i9 = 0; i9 < iA0I3; i9++) {
                arrayList.add(A03(c4j));
            }
            int i10 = -1;
            int i11 = -1;
            float f5 = 1.0f;
            String strA01 = null;
            if (iA0I2 > 0) {
                C1549Gp c1549GpA09 = AbstractC1550Gq.A09((byte[]) arrayList.get(0), iA0I, ((byte[]) arrayList.get(0)).length);
                i10 = c1549GpA09.A0A;
                i11 = c1549GpA09.A03;
                f5 = c1549GpA09.A00;
                strA01 = C3U.A01(c1549GpA09.A08, c1549GpA09.A01, c1549GpA09.A04);
            }
            return new GJ(arrayList, iA0I, i10, i11, f5, strA01);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw C11942i.A01(A01(0, 24, 51), e2);
        }
    }

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 30);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A06 = new byte[]{-106, -61, -61, -64, -61, 113, -63, -78, -61, -60, -70, -65, -72, 113, -110, -89, -108, 113, -76, -64, -65, -73, -70, -72};
    }

    static {
        A02();
    }

    public GJ(List<byte[]> initializationData, int i7, int i9, int i10, float f5, String str) {
        this.A05 = initializationData;
        this.A02 = i7;
        this.A03 = i9;
        this.A01 = i10;
        this.A00 = f5;
        this.A04 = str;
    }

    public static byte[] A03(C4J c4j) {
        int iA0M = c4j.A0M();
        int offset = c4j.A09();
        c4j.A0g(iA0M);
        return C3U.A07(c4j.A0l(), offset, iA0M);
    }
}
