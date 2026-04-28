package com.facebook.ads.redexgen.core;

import com.ss.texturerender.TextureRenderKeys;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class GZ {
    public static String[] A00 = {"", "JBqvX3ouZOOCqox6TCkHsUUnq79xKaTL", TextureRenderKeys.KEY_IS_X, "BIUpfUNI3eVa3mY8ect95XlwPu2Ofuw", "eTPSYv4hujFcnfJKGeeHsnhQxUvQ5rkD", "uOymuGwhHDkcqDuJ17", "MFseKYUy643KM5DvrPXxmzbMJL0nMbh3", "ti0zz4"};

    public static int A00(InterfaceC2715lN interfaceC2715lN, byte[] bArr, int i7, int i9) throws IOException {
        int i10 = 0;
        while (i10 < i9) {
            int totalBytesPeeked = i9 - i10;
            int iAG8 = interfaceC2715lN.AG8(bArr, i7 + i10, totalBytesPeeked);
            String[] strArr = A00;
            String str = strArr[1];
            String str2 = strArr[4];
            int iCharAt = str.charAt(19);
            int totalBytesPeeked2 = str2.charAt(19);
            if (iCharAt != totalBytesPeeked2) {
                throw new RuntimeException();
            }
            A00[6] = "xnIrdLQGczxEK23FHKuSo6llrjoojLCP";
            if (iAG8 == -1) {
                break;
            }
            i10 += iAG8;
        }
        return i10;
    }

    @Pure
    public static void A01(boolean z3, String str) throws C11942i {
        if (z3) {
        } else {
            throw C11942i.A01(str, null);
        }
    }

    public static boolean A02(InterfaceC2715lN interfaceC2715lN, int i7) throws IOException {
        try {
            interfaceC2715lN.AJJ(i7);
            if (A00[0].length() != 0) {
                throw new RuntimeException();
            }
            A00[3] = "SfDhdqvr0QmEID8ZIpBFjoMfbavps9";
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean A03(InterfaceC2715lN interfaceC2715lN, byte[] bArr, int i7, int i9) throws IOException {
        try {
            interfaceC2715lN.readFully(bArr, i7, i9);
            return true;
        } catch (EOFException unused) {
            if (A00[0].length() != 0) {
                throw new RuntimeException();
            }
            A00[6] = "fFP2kzBTuIshDEJva9vOOxjFjEDNGXev";
            return false;
        }
    }

    public static boolean A04(InterfaceC2715lN interfaceC2715lN, byte[] bArr, int i7, int i9, boolean z3) throws IOException {
        try {
            return interfaceC2715lN.AGA(bArr, i7, i9, z3);
        } catch (EOFException e2) {
            if (!z3) {
                throw e2;
            }
            if (A00[3].length() == 20) {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[7] = "24rmiB";
            strArr[5] = "kHyj46IkHv9Sbvkaop";
            return false;
        }
    }
}
