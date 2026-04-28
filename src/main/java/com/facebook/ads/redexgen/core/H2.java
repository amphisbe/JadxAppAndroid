package com.facebook.ads.redexgen.core;

import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class H2 {
    public static byte[] A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public boolean A05;
    public final byte[] A06 = new byte[10];

    static {
        A01();
    }

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{78, 104, 111, ByteCompanionObject.MAX_VALUE, 82, 94, 58, 121, 114, 111, 116, 113, 58, 105, 123, 119, 106, 118, ByteCompanionObject.MAX_VALUE, 105, 58, 119, 111, 105, 110, 58, 120, ByteCompanionObject.MAX_VALUE, 58, 121, 117, 116, 110, 115, 125, 111, 117, 111, 105, 58, 115, 116, 58, 110, 114, ByteCompanionObject.MAX_VALUE, 58, 105, 123, 119, 106, 118, ByteCompanionObject.MAX_VALUE, 58, 107, 111, ByteCompanionObject.MAX_VALUE, 111, ByteCompanionObject.MAX_VALUE, 52};
    }

    public final void A02() {
        this.A05 = false;
        this.A02 = 0;
    }

    public final void A03(InterfaceC2715lN interfaceC2715lN) throws IOException {
        if (this.A05) {
            return;
        }
        interfaceC2715lN.AG9(this.A06, 0, 10);
        interfaceC2715lN.AI1();
        if (GF.A06(this.A06) == 0) {
            return;
        }
        this.A05 = true;
    }

    public final void A04(H1 h12, long j, int i7, int i9, int i10, C1559Gz c1559Gz) {
        C3M.A0A(this.A01 <= i9 + i10, A00(0, 60, 64));
        if (!this.A05) {
            return;
        }
        int i11 = this.A02;
        this.A02 = i11 + 1;
        if (i11 == 0) {
            this.A04 = j;
            this.A00 = i7;
            this.A03 = 0;
        }
        this.A03 += i9;
        this.A01 = i10;
        if (this.A02 >= 16) {
            A05(h12, c1559Gz);
        }
    }

    public final void A05(H1 h12, C1559Gz c1559Gz) {
        if (this.A02 > 0) {
            h12.AIA(this.A04, this.A00, this.A03, this.A01, c1559Gz);
            this.A02 = 0;
        }
    }
}
