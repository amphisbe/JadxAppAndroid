package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JW {
    public static byte[] A0B;
    public static String[] A0C = {"ytMqT9NHYtHO", "ayDrBXmYpST", "PlkLAMptHTEQbTP2JBx8IVhZrr1OLjmr", "bsyNsbAKTDWthILnLFbT9XBAfe1JwY0A", "7ooEejyrqYW6", "qPz9rN", "uQjyiEFGwynd0EfS97vi0PnYLnL7ypAQ", "fkOqnZo8h0umFuLkeHHFLjLqaxMuEadl"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 69);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0B = new byte[]{-72, -114, -73, -70, -75, -87, -68, -126, -79, -68, -71, -73, -66, -67, -75, -66, -60, -49, -36, -39, -47, 0, 13, 16, 2, 3, 16, 17, 18, 23, 10, 3, -4, 5, 4, 10, 9, -1, 16, -5, -49, -38, -57, -46, -49, -55, -25, -38, -26, -34, -75, -69, -70, -78, -81, -76, -85, -87, -75, -78, -75, -69, -72, -26, -24, -33, -29, -41, -24, -17, -39, -27, -30, -27, -21, -24, -23, -22, -24, -33, -31, -37, -27, -21, -22, -52, -59, -69, -68, -55, -61, -64, -59, -68};
    }

    static {
        A02();
    }

    public JW(int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.A06 = i7;
        this.A00 = i9;
        this.A08 = i10;
        this.A07 = i11;
        this.A03 = i12;
        this.A01 = i13;
        this.A04 = i14;
        this.A0A = i15;
        this.A09 = i16;
        this.A02 = i17;
        this.A05 = i18;
    }

    public static JW A00(String str) {
        int i7 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        int nameIndex = A01(1, 7, 3).length();
        String[] strArrSplit = TextUtils.split(str.substring(nameIndex), A01(0, 1, 71));
        int boldIndex = 0;
        while (true) {
            int nameIndex2 = strArrSplit.length;
            int fontSizeIndex = -1;
            if (boldIndex < nameIndex2) {
                String strA01 = AbstractC2556iY.A01(strArrSplit[boldIndex].trim());
                int nameIndex3 = strA01.hashCode();
                switch (nameIndex3) {
                    case -1178781136:
                        if (strA01.equals(A01(40, 6, 33))) {
                            fontSizeIndex = 6;
                        }
                        break;
                    case -1026963764:
                        if (strA01.equals(A01(85, 9, 18))) {
                            fontSizeIndex = 7;
                        }
                        break;
                    case -192095652:
                        if (strA01.equals(A01(76, 9, 49))) {
                            fontSizeIndex = 8;
                        }
                        break;
                    case -70925746:
                        if (strA01.equals(A01(63, 13, 49))) {
                            fontSizeIndex = 2;
                        }
                        break;
                    case 3029637:
                        if (strA01.equals(A01(17, 4, 40))) {
                            fontSizeIndex = 5;
                        }
                        break;
                    case 3373707:
                        if (strA01.equals(A01(46, 4, 52))) {
                            fontSizeIndex = 0;
                        }
                        break;
                    case 366554320:
                        String[] strArr = A0C;
                        String str2 = strArr[2];
                        String str3 = strArr[3];
                        int nameIndex4 = str2.charAt(26);
                        int alignmentIndex = str3.charAt(26);
                        if (nameIndex4 != alignmentIndex) {
                            throw new RuntimeException();
                        }
                        A0C[7] = "KkotiNXx90oMvgOaVjUCxZkwY6iD9aVw";
                        if (strA01.equals(A01(32, 8, 81))) {
                            fontSizeIndex = 4;
                        }
                        break;
                    case 767321349:
                        if (strA01.equals(A01(21, 11, 89))) {
                            fontSizeIndex = 9;
                        }
                        break;
                    case 1767875043:
                        if (strA01.equals(A01(8, 9, 11))) {
                            fontSizeIndex = 1;
                        }
                        break;
                    case 1988365454:
                        if (strA01.equals(A01(50, 13, 1))) {
                            fontSizeIndex = 3;
                        }
                        break;
                }
                switch (fontSizeIndex) {
                    case 0:
                        i7 = boldIndex;
                        break;
                    case 1:
                        i9 = boldIndex;
                        break;
                    case 2:
                        i10 = boldIndex;
                        break;
                    case 3:
                        i11 = boldIndex;
                        break;
                    case 4:
                        i12 = boldIndex;
                        break;
                    case 5:
                        i13 = boldIndex;
                        break;
                    case 6:
                        i14 = boldIndex;
                        break;
                    case 7:
                        i15 = boldIndex;
                        break;
                    case 8:
                        i16 = boldIndex;
                        break;
                    case 9:
                        i17 = boldIndex;
                        break;
                }
                boldIndex++;
            } else {
                if (i7 != -1) {
                    int nameIndex5 = strArrSplit.length;
                    return new JW(i7, i9, i10, i11, i12, i13, i14, i15, i16, i17, nameIndex5);
                }
                return null;
            }
        }
    }
}
