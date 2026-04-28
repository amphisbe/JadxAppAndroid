package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1892Ua {
    public static byte[] A02;
    public final US A00;
    public final String A01;

    static {
        A01();
    }

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-15, -13, -32, -14, -9, -18, -29};
    }

    public C1892Ua(String str, US us) {
        this.A01 = str;
        this.A00 = us;
    }

    public static void A02(UZ uz, Map<String, String> map, String str, US us) {
        A03(uz.A03(), map, str, us);
    }

    public static void A03(String str, Map<String, String> map, String str2, US us) {
        if (!AbstractC1894Uc.A0B(str2, str)) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(A00(0, 7, 81), str);
        us.AB1(str2, map);
    }

    public final void A04(UZ uz, Map<String, String> data) {
        A05(uz.A03(), data);
    }

    public final void A05(String str, Map<String, String> data) {
        A03(str, data, this.A01, this.A00);
    }
}
