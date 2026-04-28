package com.facebook.ads.redexgen.core;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC2891oG<K0, V0> {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A03(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 127);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{97, 116, 108, 97, 95, 112, 97, 96, 71, 97, 117, 111};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oG != com.google.common.collect.MultimapBuilder<K0, V0> */
    public AbstractC2891oG() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oG != com.google.common.collect.MultimapBuilder<K0, V0> */
    public /* synthetic */ AbstractC2891oG(C1382Ab c1382Ab) {
        this();
    }

    public static AbstractC2890oF<Object> A00(int expectedKeys) {
        AbstractC2738ll.A00(expectedKeys, A03(0, 12, 125));
        return new C1382Ab(expectedKeys);
    }

    public static <K0> AbstractC2890oF<K0> A01(Comparator<K0> comparator) {
        AbstractC2591jA.A04(comparator);
        return new AZ(comparator);
    }

    public static AbstractC2890oF<Comparable> A02() {
        return A01(AbstractC2905oV.A03());
    }
}
