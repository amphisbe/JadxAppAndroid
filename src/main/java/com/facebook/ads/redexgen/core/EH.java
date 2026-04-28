package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class EH {
    public static String[] A00 = {"94gd2lHaz6driogpt3Nl1tWsjXgriMxS", "VA5F17cuoV6wg6So0a0DluDefxsQAbFW", "BZfou2TK48MMfd1yJcRZTZ4JcnnWlmHT", "ilV1kn3efEuJyycOIV0UyN70TAMLymqY", "v19hT7CAJaCb1rntEZC2LQpyBVrX3IkZ", "rkpPVUKbY", "FKwb9S", "XsKsPoEAnPyrLBiotdeURrQ5Q46xoiIz"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C2881o6 A01(EC ec2, List<? extends EE>[] listArr) {
        C11691h c11691h = new C11691h();
        int i7 = 0;
        loop0: while (true) {
            boolean z3 = false;
            if (i7 >= ec2.A02()) {
                C2763mA c2763mAA06 = ec2.A06();
                for (int i9 = 0; i9 < c2763mAA06.A01; i9++) {
                    C2892oH c2892oHA05 = c2763mAA06.A05(i9);
                    int[] iArr = new int[c2892oHA05.A01];
                    Arrays.fill(iArr, 0);
                    c11691h.A04(new C2882o7(c2892oHA05, false, iArr, new boolean[c2892oHA05.A01]));
                }
                return new C2881o6(c11691h.A05());
            }
            C2763mA c2763mAA07 = ec2.A07(i7);
            List<? extends EE> list = listArr[i7];
            int i10 = 0;
            while (i10 < c2763mAA07.A01) {
                C2892oH c2892oHA052 = c2763mAA07.A05(i10);
                int iA05 = ec2.A05(i7, i10, z3);
                String[] strArr = A00;
                if (strArr[7].charAt(11) != strArr[0].charAt(11)) {
                    break loop0;
                }
                String[] strArr2 = A00;
                strArr2[7] = "wVGS7RX5kLdrLFKtRIe7uQsNtd1z6IxW";
                strArr2[0] = "7aERijPLyLRrdgSw5lQfoyda5cW2h3c0";
                boolean z7 = iA05 != 0;
                int[] iArr2 = new int[c2892oHA052.A01];
                boolean[] zArr = new boolean[c2892oHA052.A01];
                for (int i11 = 0; i11 < c2892oHA052.A01; i11++) {
                    iArr2[i11] = ec2.A04(i7, i10, i11);
                    boolean z10 = false;
                    if (A00[5].length() != 9) {
                        break loop0;
                    }
                    String[] strArr3 = A00;
                    strArr3[2] = "3DHxmUKuGZITV4091m9MLUNqu1ZkNm0q";
                    strArr3[3] = "2BQZhu0LL1SbQMNt9wHOkoks63NLimX3";
                    int i12 = 0;
                    while (true) {
                        if (i12 < list.size()) {
                            EE ee = list.get(i12);
                            if (ee.A9D().equals(c2892oHA052) && ee.A9y(i11) != -1) {
                                z10 = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    zArr[i11] = z10;
                }
                c11691h.A04(new C2882o7(c2892oHA052, z7, iArr2, zArr));
                i10++;
                z3 = false;
            }
            i7++;
        }
        throw new RuntimeException();
    }

    public static C2881o6 A00(EC ec2, EE[] eeArr) {
        List listA01;
        List[] listArr = new List[eeArr.length];
        for (int i7 = 0; i7 < eeArr.length; i7++) {
            EE ee = eeArr[i7];
            if (ee != null) {
                listA01 = AbstractC1393Am.A04(ee);
            } else {
                listA01 = MetaExoPlayerCustomizedCollections.A01();
            }
            listArr[i7] = listA01;
        }
        return A01(ec2, listArr);
    }
}
