package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KK {
    public static final byte[] A04 = {0, 0, 1};
    public int A00;
    public int A01;
    public byte[] A02;
    public boolean A03;

    public KK(int i7) {
        this.A02 = new byte[i7];
    }

    public final void A00() {
        this.A03 = false;
        this.A00 = 0;
        this.A01 = 0;
    }

    public final void A01(byte[] bArr, int i7, int i9) {
        if (!this.A03) {
            return;
        }
        int i10 = i9 - i7;
        int length = this.A02.length;
        int readLength = this.A00;
        if (length < readLength + i10) {
            byte[] bArr2 = this.A02;
            int readLength2 = this.A00;
            this.A02 = Arrays.copyOf(bArr2, (readLength2 + i10) * 2);
        }
        byte[] bArr3 = this.A02;
        int readLength3 = this.A00;
        System.arraycopy(bArr, i7, bArr3, readLength3, i10);
        int readLength4 = this.A00;
        this.A00 = readLength4 + i10;
    }

    public final boolean A02(int i7, int i9) {
        if (this.A03) {
            this.A00 -= i9;
            if (this.A01 == 0 && i7 == 181) {
                this.A01 = this.A00;
            } else {
                this.A03 = false;
                return true;
            }
        } else if (i7 == 179) {
            this.A03 = true;
        }
        A01(A04, 0, A04.length);
        return false;
    }
}
