package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C13719q extends AbstractC2904oU {
    public static byte[] A01;
    public static final C1R<C13719q> A02;
    public static final String A03;
    public final float A00;

    public static String A02(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A01 = new byte[]{22, 3, 20, 5, 3, 8, 18, 70, 11, 19, 21, 18, 70, 4, 3, 70, 15, 8, 70, 18, 14, 3, 70, 20, 7, 8, 1, 3, 70, 9, 0, 70, 61, 86, 74, 70, 87, 86, 86, 59};
    }

    static {
        A03();
        A03 = AbstractC12384a.A0h(1);
        A02 = new C1R() { // from class: com.facebook.ads.redexgen.X.of
            @Override // com.facebook.ads.redexgen.core.C1R
            public final C1S A6X(Bundle bundle) {
                return C13719q.A00(bundle);
            }
        };
    }

    public C13719q() {
        this.A00 = -1.0f;
    }

    public C13719q(float f5) {
        C3M.A09(f5 >= 0.0f && f5 <= 100.0f, A02(0, 40, 45));
        this.A00 = f5;
    }

    public static C13719q A00(Bundle bundle) {
        C3M.A07(bundle.getInt(AbstractC2904oU.A02, -1) == 1);
        float f5 = bundle.getFloat(A03, -1.0f);
        return f5 == -1.0f ? new C13719q() : new C13719q(f5);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C13719q) && this.A00 == ((C13719q) obj).A00;
    }

    public final int hashCode() {
        return BX.A00(Float.valueOf(this.A00));
    }
}
