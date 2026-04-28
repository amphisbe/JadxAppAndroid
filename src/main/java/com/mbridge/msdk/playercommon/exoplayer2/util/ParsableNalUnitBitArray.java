package com.mbridge.msdk.playercommon.exoplayer2.util;

/* JADX INFO: loaded from: classes3.dex */
public final class ParsableNalUnitBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    private byte[] data;

    public ParsableNalUnitBitArray(byte[] bArr, int i7, int i9) {
        reset(bArr, i7, i9);
    }

    private void assertValidOffset() {
        int i7;
        int i9 = this.byteOffset;
        Assertions.checkState(i9 >= 0 && (i9 < (i7 = this.byteLimit) || (i9 == i7 && this.bitOffset == 0)));
    }

    private int readExpGolombCodeNum() {
        int i7 = 0;
        while (!readBit()) {
            i7++;
        }
        return ((1 << i7) - 1) + (i7 > 0 ? readBits(i7) : 0);
    }

    private boolean shouldSkipByte(int i7) {
        if (2 <= i7 && i7 < this.byteLimit) {
            byte[] bArr = this.data;
            if (bArr[i7] == 3 && bArr[i7 - 2] == 0 && bArr[i7 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean canReadBits(int i7) {
        int i9 = this.byteOffset;
        int i10 = i7 / 8;
        int i11 = i9 + i10;
        int i12 = (this.bitOffset + i7) - (i10 * 8);
        if (i12 > 7) {
            i11++;
            i12 -= 8;
        }
        while (true) {
            int i13 = i9 + 1;
            if (i13 > i11 || i11 >= this.byteLimit) {
                break;
            }
            if (shouldSkipByte(i13)) {
                i11++;
                i9 += 3;
            } else {
                i9 = i13;
            }
        }
        int i14 = this.byteLimit;
        return i11 < i14 || (i11 == i14 && i12 == 0);
    }

    public boolean canReadExpGolombCodedNum() {
        int i7 = this.byteOffset;
        int i9 = this.bitOffset;
        int i10 = 0;
        while (this.byteOffset < this.byteLimit && !readBit()) {
            i10++;
        }
        boolean z3 = this.byteOffset == this.byteLimit;
        this.byteOffset = i7;
        this.bitOffset = i9;
        return !z3 && canReadBits((i10 * 2) + 1);
    }

    public boolean readBit() {
        boolean z3 = (this.data[this.byteOffset] & (128 >> this.bitOffset)) != 0;
        skipBit();
        return z3;
    }

    public int readBits(int i7) {
        int i9;
        this.bitOffset += i7;
        int i10 = 0;
        while (true) {
            i9 = this.bitOffset;
            if (i9 <= 8) {
                break;
            }
            int i11 = i9 - 8;
            this.bitOffset = i11;
            byte[] bArr = this.data;
            int i12 = this.byteOffset;
            i10 |= (bArr[i12] & 255) << i11;
            if (!shouldSkipByte(i12 + 1)) {
                i = 1;
            }
            this.byteOffset = i12 + i;
        }
        byte[] bArr2 = this.data;
        int i13 = this.byteOffset;
        int i14 = ((-1) >>> (32 - i7)) & (i10 | ((bArr2[i13] & 255) >> (8 - i9)));
        if (i9 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i13 + (shouldSkipByte(i13 + 1) ? 2 : 1);
        }
        assertValidOffset();
        return i14;
    }

    public int readSignedExpGolombCodedInt() {
        int expGolombCodeNum = readExpGolombCodeNum();
        return ((expGolombCodeNum + 1) / 2) * (expGolombCodeNum % 2 == 0 ? -1 : 1);
    }

    public int readUnsignedExpGolombCodedInt() {
        return readExpGolombCodeNum();
    }

    public void reset(byte[] bArr, int i7, int i9) {
        this.data = bArr;
        this.byteOffset = i7;
        this.byteLimit = i9;
        this.bitOffset = 0;
        assertValidOffset();
    }

    public void skipBit() {
        int i7 = this.bitOffset + 1;
        this.bitOffset = i7;
        if (i7 == 8) {
            this.bitOffset = 0;
            int i9 = this.byteOffset;
            this.byteOffset = i9 + (shouldSkipByte(i9 + 1) ? 2 : 1);
        }
        assertValidOffset();
    }

    public void skipBits(int i7) {
        int i9 = this.byteOffset;
        int i10 = i7 / 8;
        int i11 = i9 + i10;
        this.byteOffset = i11;
        int i12 = (i7 - (i10 * 8)) + this.bitOffset;
        this.bitOffset = i12;
        if (i12 > 7) {
            this.byteOffset = i11 + 1;
            this.bitOffset = i12 - 8;
        }
        while (true) {
            i9++;
            if (i9 > this.byteOffset) {
                assertValidOffset();
                return;
            } else if (shouldSkipByte(i9)) {
                this.byteOffset++;
                i9 += 2;
            }
        }
    }
}
