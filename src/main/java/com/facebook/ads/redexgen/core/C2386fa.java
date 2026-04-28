package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2386fa implements NX {
    public static byte[] A03;
    public static String[] A04 = {"2TNZv5rtJTplZyjTIrSAFwUR6QP", "UjegX20Mk8HUIHIT", "Ti96PrkTuXG6IMzmEs5GDJe0LgUxYJn1", "WKFIsio5", "sT4eIPa9", "0D70Whi8Ioa2N41OWBvmw3gUZoSjgMHO", "iH11Sl", "erLbaj7N4o7d5mJ3hEM6"};
    public RO A00;
    public C2249dL A01;
    public final NativeAdBase.MediaCacheFlag A02;

    public static String A02(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i7, i7 + i9);
        int i11 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A04[6].length() == 1) {
                throw new RuntimeException();
            }
            A04[0] = "MdmGKNh4C3mG92xgGyorPLR3SXO";
            if (i11 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 88);
            i11++;
        }
    }

    public static void A03() {
        A03 = new byte[]{-26, -39, -20, -31, -18, -35, -28, -35, -38, -35, -34, -26, -35};
    }

    static {
        A03();
    }

    public C2386fa(RO ro, C2249dL c2249dL, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = ro;
        this.A01 = c2249dL;
        this.A02 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.core.NX
    public final void ADB(V1 v12) {
        AbstractC1927Vk.A00(new C2389fd(this, v12));
    }

    @Override // com.facebook.ads.redexgen.core.NX
    public final void AEJ(List<C2545iN> list) {
        SF manager = new SF(this.A01);
        String firstRequestId = A02(6, 7, 23);
        for (C2545iN c2545iN : list) {
            if (A02(6, 7, 23).equals(firstRequestId)) {
                firstRequestId = c2545iN.A0G();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c2545iN.A0E().A0F() != null) {
                    manager.A0c(new SD(c2545iN.A0E().A0F().getUrl(), c2545iN.A0E().A0F().getHeight(), c2545iN.A0E().A0F().getWidth(), c2545iN.A0G(), A02(0, 6, 32)));
                }
                if (c2545iN.A0E().A0E() != null) {
                    manager.A0c(new SD(c2545iN.A0E().A0E().getUrl(), c2545iN.A0E().A0E().getHeight(), c2545iN.A0E().A0E().getWidth(), c2545iN.A0G(), A02(0, 6, 32)));
                }
                if (!TextUtils.isEmpty(c2545iN.A0E().A0b())) {
                    manager.A0b(new SB(c2545iN.A0E().A0b(), c2545iN.A0G(), A02(0, 6, 32), c2545iN.A0E().A0A()));
                }
            }
        }
        manager.A0X(new C2387fb(this, list), new S8(firstRequestId, A02(0, 6, 32)));
    }
}
