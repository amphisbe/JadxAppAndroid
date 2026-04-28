package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class H3 {
    public int A00;
    public int A01;
    public final int A02;
    public final byte[] A03;

    public H3(byte[] bArr) {
        this.A03 = bArr;
        this.A02 = bArr.length;
    }

    private void A00() {
        C3M.A08(this.A01 >= 0 && (this.A01 < this.A02 || (this.A01 == this.A02 && this.A00 == 0)));
    }

    public final int A01() {
        return (this.A01 * 8) + this.A00;
    }

    public final int A02(int i7) {
        int bitsRead = this.A01;
        int tempByteOffset = Math.min(i7, 8 - this.A00);
        int i9 = bitsRead + 1;
        int tempByteOffset2 = this.A03[bitsRead];
        int tempByteOffset3 = ((tempByteOffset2 & 255) >> this.A00) & (255 >> (8 - tempByteOffset));
        while (tempByteOffset < i7) {
            int returnValue = this.A03[i9];
            tempByteOffset3 |= (returnValue & 255) << tempByteOffset;
            tempByteOffset += 8;
            i9++;
        }
        int returnValue2 = (-1) >>> (32 - i7);
        int tempByteOffset4 = tempByteOffset3 & returnValue2;
        A03(i7);
        return tempByteOffset4;
    }

    public final void A03(int i7) {
        int i9 = i7 / 8;
        int numBytes = this.A01;
        this.A01 = numBytes + i9;
        int numBytes2 = i9 * 8;
        this.A00 += i7 - numBytes2;
        if (this.A00 > 7) {
            int numBytes3 = this.A01;
            this.A01 = numBytes3 + 1;
            int numBytes4 = this.A00;
            this.A00 = numBytes4 - 8;
        }
        A00();
    }

    public final boolean A04() {
        boolean returnValue = (((this.A03[this.A01] & 255) >> this.A00) & 1) == 1;
        A03(1);
        return returnValue;
    }
}
