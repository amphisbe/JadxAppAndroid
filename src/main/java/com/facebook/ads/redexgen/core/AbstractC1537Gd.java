package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1537Gd {
    public static String[] A00 = {"o6dy0jxWVFoVpdfIHLQ5kJFOMlq1Sn1Q", "79oj", "9g10QGOLUMPWkkbPiEKlPZ6GdmncXBXa", "6fmIgIVXmOYY3cUB7ZYAXnWSgE20TitB", "v6a7Yb3DANDL70kkwlzLnkI1heNzynkm", "eDdjZQkAYxVEYJ3d9Q78IvgSo191T7ve", "sHmXnPOOobIrXpWrquJBTDw1maWJKk3u", "k0vF7vRBeJQaOBXZ"};

    public static int A00(C4J c4j, int i7) {
        switch (i7) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i7 - 2);
            case 6:
                return c4j.A0I() + 1;
            case 7:
                int iA0M = c4j.A0M();
                String[] strArr = A00;
                if (strArr[6].charAt(23) != strArr[4].charAt(23)) {
                    throw new RuntimeException();
                }
                A00[7] = "hcXiJWofr5Txci555yuma5X";
                return iA0M + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i7 - 8);
            default:
                return -1;
        }
    }

    public static long A01(InterfaceC2715lN interfaceC2715lN, C1541Gh c1541Gh) throws IOException {
        interfaceC2715lN.AI1();
        boolean z3 = true;
        interfaceC2715lN.A3z(1);
        byte[] bArr = new byte[1];
        interfaceC2715lN.AG9(bArr, 0, 1);
        if ((bArr[0] & 1) != 1) {
            z3 = false;
        }
        interfaceC2715lN.A3z(2);
        int i7 = z3 ? 7 : 6;
        C4J c4j = new C4J(i7);
        c4j.A0e(GZ.A00(interfaceC2715lN, c4j.A0l(), 0, i7));
        interfaceC2715lN.AI1();
        C1536Gc c1536Gc = new C1536Gc();
        boolean isBlockSizeVariable = A08(c4j, c1541Gh, z3, c1536Gc);
        if (isBlockSizeVariable) {
            return c1536Gc.A00;
        }
        throw C11942i.A01(null, null);
    }

    public static boolean A02(int i7, C1541Gh c1541Gh) {
        if (i7 == 0) {
            return true;
        }
        int i9 = c1541Gh.A01;
        if (A00[7].length() == 8) {
            throw new RuntimeException();
        }
        A00[0] = "dnyA5Em4Vekc9hKZNMMqKWCBR5ivXppC";
        return i7 == i9;
    }

    public static boolean A03(int i7, C1541Gh c1541Gh) {
        if (i7 <= 7) {
            return i7 == c1541Gh.A02 - 1;
        }
        if (A00[3].charAt(10) != 'Y') {
            throw new RuntimeException();
        }
        A00[3] = "e0AkGTV6jhYRPjlSs9AVJSXBXenCNngQ";
        return i7 <= 10 && c1541Gh.A02 == 2;
    }

    public static boolean A04(C4J c4j, int i7) {
        int iA0I = c4j.A0I();
        int crc = c4j.A09();
        return iA0I == AbstractC12384a.A0J(c4j.A0l(), i7, crc + (-1), 0);
    }

    public static boolean A05(C4J c4j, C1541Gh c1541Gh, int i7) {
        int iA00 = A00(c4j, i7);
        if (iA00 != -1) {
            int blockSizeSamples = c1541Gh.A03;
            if (iA00 <= blockSizeSamples) {
                return true;
            }
        }
        return false;
    }

    public static boolean A06(C4J c4j, C1541Gh c1541Gh, int i7) {
        int sampleRate = c1541Gh.A07;
        if (i7 == 0) {
            return true;
        }
        if (i7 <= 11) {
            return i7 == c1541Gh.A08;
        }
        if (i7 == 12) {
            return c4j.A0I() * 1000 == sampleRate;
        }
        if (i7 > 14) {
            return false;
        }
        int expectedSampleRate = c4j.A0M();
        if (i7 == 14) {
            expectedSampleRate *= 10;
        }
        return expectedSampleRate == sampleRate;
    }

    public static boolean A07(C4J c4j, C1541Gh c1541Gh, int i7, C1536Gc c1536Gc) {
        int iA09 = c4j.A09();
        long jA0Q = c4j.A0Q();
        long frameHeaderBytes = jA0Q >>> 16;
        if (frameHeaderBytes != i7) {
            return false;
        }
        int blockSizeKey = (int) ((jA0Q >> 8) & 15);
        long frameHeaderBytes2 = jA0Q >> 1;
        int frameStartPosition = (int) (frameHeaderBytes2 & 7);
        return A03((int) ((jA0Q >> 4) & 15), c1541Gh) && A02(frameStartPosition, c1541Gh) && !(((jA0Q & 1) > 1L ? 1 : ((jA0Q & 1) == 1L ? 0 : -1)) == 0) && A08(c4j, c1541Gh, (((jA0Q >>> 16) & 1) > 1L ? 1 : (((jA0Q >>> 16) & 1) == 1L ? 0 : -1)) == 0, c1536Gc) && A05(c4j, c1541Gh, (int) ((jA0Q >> 12) & 15)) && A06(c4j, c1541Gh, blockSizeKey) && A04(c4j, iA09);
    }

    public static boolean A08(C4J c4j, C1541Gh c1541Gh, boolean z3, C1536Gc c1536Gc) {
        long utf8Value;
        try {
            long jA0S = c4j.A0S();
            if (z3) {
                utf8Value = jA0S;
            } else {
                long utf8Value2 = c1541Gh.A03;
                utf8Value = utf8Value2 * jA0S;
            }
            c1536Gc.A00 = utf8Value;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean A09(InterfaceC2715lN interfaceC2715lN, C1541Gh c1541Gh, int i7, C1536Gc c1536Gc) throws IOException {
        long jA8a = interfaceC2715lN.A8a();
        byte[] bArr = new byte[2];
        interfaceC2715lN.AG9(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i7) {
            interfaceC2715lN.AI1();
            interfaceC2715lN.A3z((int) (jA8a - interfaceC2715lN.A8f()));
            return false;
        }
        C4J c4j = new C4J(16);
        System.arraycopy(bArr, 0, c4j.A0l(), 0, 2);
        byte[] frameStartBytes = c4j.A0l();
        c4j.A0e(GZ.A00(interfaceC2715lN, frameStartBytes, 2, 14));
        interfaceC2715lN.AI1();
        interfaceC2715lN.A3z((int) (jA8a - interfaceC2715lN.A8f()));
        return A07(c4j, c1541Gh, i7, c1536Gc);
    }
}
